package com.module.diagnostics;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Detects a blocked main thread and writes the evidence to disk.
 *
 * <p>A daemon thread posts a tick to the main {@link Looper} every
 * {@link #CHECK_INTERVAL_MS} and remembers when the main thread last answered.
 * When no answer arrives within {@link #STALL_THRESHOLD_MS} the main thread is
 * considered stalled (the same 5 s window Android uses before it raises an
 * ANR): the watchdog dumps {@link DiagnosticsLog} and every thread stack to
 * {@code files/diagnostics/anr-<timestamp>.txt}, keeps at most
 * {@link #MAX_ANR_FILES} reports and waits for the main thread to recover. It
 * never kills the process and short jank below the threshold is ignored.</p>
 */
public final class AnrWatchdog {

    private static final String TAG = "AnrWatchdog";
    private static final String DIAGNOSTICS_DIR = "diagnostics";
    private static final String ANR_PREFIX = "anr-";
    private static final String ANR_SUFFIX = ".txt";
    private static final int MAX_ANR_FILES = 10;

    /** How often the main thread is pinged. */
    static final long CHECK_INTERVAL_MS = 5000L;
    /** How long the main thread may stay silent before a report is written. */
    static final long STALL_THRESHOLD_MS = 5000L;

    private final Context appContext;
    private final Handler mainHandler = new Handler(Looper.getMainLooper());
    private final AtomicLong lastMainThreadResponse = new AtomicLong();

    private volatile boolean running;
    private Thread thread;

    public AnrWatchdog(Context context) {
        Context app = context.getApplicationContext();
        this.appContext = app == null ? context : app;
    }

    /** Starts the watchdog thread; calling it twice is a no-op. */
    public synchronized void start() {
        if (thread != null) {
            return;
        }
        running = true;
        lastMainThreadResponse.set(SystemClock.uptimeMillis());
        thread = new Thread(new Runnable() {
            @Override
            public void run() {
                loop();
            }
        }, "anr-watchdog");
        thread.setDaemon(true);
        thread.start();
        DiagnosticsLog.append(TAG, "watchdog started");
    }

    /** Stops the watchdog thread; the process keeps running. */
    public synchronized void stop() {
        running = false;
        if (thread != null) {
            thread.interrupt();
            thread = null;
            DiagnosticsLog.append(TAG, "watchdog stopped");
        }
    }

    private void loop() {
        while (running) {
            long tick = SystemClock.uptimeMillis();
            pingMainThread();
            // Poll in small steps so the stacks are captured while the main
            // thread is still blocked, not after it recovers.
            long deadline = tick + STALL_THRESHOLD_MS;
            while (running && SystemClock.uptimeMillis() < deadline
                    && lastMainThreadResponse.get() < tick) {
                sleepQuietly(250L);
            }
            if (running && lastMainThreadResponse.get() < tick) {
                long stalledMs = SystemClock.uptimeMillis() - lastMainThreadResponse.get();
                DiagnosticsLog.append(TAG, "main thread stalled for " + stalledMs + " ms");
                writeReport(stalledMs);
                waitForRecovery();
            }
            // Ping at most once per interval, whatever the previous wait cost.
            long remaining = tick + CHECK_INTERVAL_MS - SystemClock.uptimeMillis();
            if (remaining > 0) {
                sleepQuietly(remaining);
            }
        }
    }

    private void pingMainThread() {
        mainHandler.post(new Runnable() {
            @Override
            public void run() {
                lastMainThreadResponse.set(SystemClock.uptimeMillis());
            }
        });
    }

    /**
     * Blocks the watchdog until the main thread answers again, so one stall
     * produces one report instead of a new file every interval.
     */
    private void waitForRecovery() {
        while (running) {
            long tick = SystemClock.uptimeMillis();
            pingMainThread();
            sleepQuietly(1000L);
            if (lastMainThreadResponse.get() >= tick) {
                return;
            }
        }
    }

    private void sleepQuietly(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException interrupted) {
            // The running flag decides whether the loop continues.
            Thread.currentThread().interrupt();
        }
    }

    private void writeReport(long stalledMs) {
        File directory = new File(appContext.getFilesDir(), DIAGNOSTICS_DIR);
        if (!directory.exists() && !directory.mkdirs()) {
            Log.e(TAG, "could not create " + directory);
            return;
        }

        String timestamp = new SimpleDateFormat("yyyyMMdd-HHmmss-SSS", Locale.US)
                .format(new Date());
        File report = new File(directory, ANR_PREFIX + timestamp + ANR_SUFFIX);

        Writer writer = null;
        try {
            writer = new OutputStreamWriter(new FileOutputStream(report), "UTF-8");
            writeHeader(writer, stalledMs);
            writer.write("--- recent log (" + DiagnosticsLog.size() + " entries) ---\n");
            writer.write(DiagnosticsLog.dump());
            writeThreadStacks(writer);
            writer.flush();
            DiagnosticsLog.append(TAG, "wrote " + report.getName());
        } catch (Throwable writeError) {
            Log.e(TAG, "could not write ANR report", writeError);
            DiagnosticsLog.append(TAG, "could not write ANR report: " + Log.getStackTraceString(writeError));
        } finally {
            if (writer != null) {
                try {
                    writer.close();
                } catch (Throwable ignored) {
                    // Nothing useful to do; the process keeps running.
                }
            }
        }
        pruneOldReports(directory);
    }

    private void writeHeader(Writer writer, long stalledMs) throws java.io.IOException {
        writer.write("XuperTV diagnostics ANR report\n");
        writer.write("time: " + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.US)
                .format(new Date()) + "\n");
        writer.write("package: " + appContext.getPackageName() + "\n");
        try {
            PackageInfo info = appContext.getPackageManager()
                    .getPackageInfo(appContext.getPackageName(), 0);
            writer.write("version: " + info.versionName + " (" + info.versionCode + ")\n");
        } catch (Throwable ignored) {
            // Version metadata is optional; the report still records the ANR.
            writer.write("version: unknown\n");
        }
        writer.write("device: " + Build.MANUFACTURER + " " + Build.MODEL
                + " (" + Build.DEVICE + ", " + Build.PRODUCT + ")\n");
        writer.write("android: " + Build.VERSION.RELEASE + " (API " + Build.VERSION.SDK_INT
                + "), abi=" + (Build.SUPPORTED_ABIS.length > 0 ? Build.SUPPORTED_ABIS[0] : "?")
                + "\n");
        writer.write("pid: " + android.os.Process.myPid() + "\n");
        writer.write("main thread unresponsive for at least " + stalledMs + " ms\n\n");
    }

    private void writeThreadStacks(Writer writer) throws java.io.IOException {
        Map<Thread, StackTraceElement[]> stacks = Thread.getAllStackTraces();
        List<Thread> threads = new ArrayList<Thread>(stacks.keySet());
        final Thread mainThread = Looper.getMainLooper().getThread();
        Collections.sort(threads, new Comparator<Thread>() {
            @Override
            public int compare(Thread left, Thread right) {
                // Main thread first: it is the one that is stalled.
                if (left == mainThread) {
                    return -1;
                }
                if (right == mainThread) {
                    return 1;
                }
                return left.getName().compareTo(right.getName());
            }
        });

        writer.write("--- thread stacks (" + threads.size() + ") ---\n");
        for (Thread thread : threads) {
            StackTraceElement[] stack = stacks.get(thread);
            writer.write("\n\"" + thread.getName() + "\" id=" + thread.getId()
                    + " state=" + thread.getState()
                    + " priority=" + thread.getPriority()
                    + (thread.isDaemon() ? " daemon" : "")
                    + (thread == mainThread ? " MAIN" : "")
                    + "\n");
            if (stack == null) {
                writer.write("    <no stack>\n");
                continue;
            }
            for (StackTraceElement element : stack) {
                writer.write("    at " + element + "\n");
            }
        }
        writer.write("\n");
    }

    private void pruneOldReports(File directory) {
        File[] files = directory.listFiles();
        if (files == null) {
            return;
        }
        List<File> reports = new ArrayList<File>();
        for (File file : files) {
            String name = file.getName();
            if (file.isFile() && name.startsWith(ANR_PREFIX) && name.endsWith(ANR_SUFFIX)) {
                reports.add(file);
            }
        }
        if (reports.size() <= MAX_ANR_FILES) {
            return;
        }
        File[] sorted = reports.toArray(new File[reports.size()]);
        Arrays.sort(sorted, new Comparator<File>() {
            @Override
            public int compare(File left, File right) {
                // Timestamped names sort chronologically; oldest first.
                return left.getName().compareTo(right.getName());
            }
        });
        int toDelete = sorted.length - MAX_ANR_FILES;
        for (int i = 0; i < toDelete; i++) {
            if (!sorted[i].delete()) {
                Log.w(TAG, "could not delete " + sorted[i]);
            }
        }
    }
}
