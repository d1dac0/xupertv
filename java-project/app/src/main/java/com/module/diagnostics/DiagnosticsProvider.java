package com.module.diagnostics;

import android.app.Activity;
import android.app.Application;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Date;
import java.util.Locale;

/**
 * On-device diagnostics that do not depend on any crash reporting SDK.
 *
 * <p>As a {@link ContentProvider} it is created early in every app process, so
 * it can install a chained uncaught exception handler and activity lifecycle
 * logging before the first screen appears. Nothing here replaces an existing
 * crash handler: the previous default handler is always invoked afterwards.</p>
 */
public class DiagnosticsProvider extends ContentProvider {

    private static final String TAG = "DiagnosticsProvider";
    private static final String CRASH_DIR = "diagnostics";
    private static final String CRASH_PREFIX = "crash-";
    private static final String CRASH_SUFFIX = ".txt";
    private static final int MAX_CRASH_FILES = 10;

    private volatile boolean installed;
    private AnrWatchdog anrWatchdog;

    @Override
    public boolean onCreate() {
        Context context = getContext();
        if (context == null) {
            return true;
        }
        Context appContext = context.getApplicationContext();
        if (appContext == null) {
            appContext = context;
        }
        DiagnosticsLog.append(TAG, "provider created, pid=" + android.os.Process.myPid());
        PlaybackErrorReporter.initialize(appContext);
        installCrashHandler(appContext);
        installLifecycleLogging(appContext);
        if (isMainProcess(appContext)) {
            anrWatchdog = new AnrWatchdog(appContext);
            anrWatchdog.start();
            // Bundle yesterday's crash/ANR reports for USB export, off the main thread.
            DiagnosticsExporter.exportOnStartup(appContext);
        } else {
            DiagnosticsLog.append(TAG, "not the main process, ANR watchdog off");
        }
        return true;
    }

    /**
     * The watchdog belongs to the UI process only. The provider is declared
     * without {@code android:process}, but the check keeps it correct if that
     * ever changes.
     */
    private static boolean isMainProcess(Context context) {
        String processName = null;
        if (Build.VERSION.SDK_INT >= 28) {
            processName = Application.getProcessName();
        }
        if (processName == null) {
            processName = readProcessName();
        }
        if (processName == null) {
            // Cannot tell: the provider is declared in the main process only.
            return true;
        }
        return context.getPackageName().equals(processName);
    }

    private static String readProcessName() {
        BufferedReader reader = null;
        try {
            reader = new BufferedReader(new FileReader("/proc/self/cmdline"));
            String line = reader.readLine();
            if (line == null) {
                return null;
            }
            int nul = line.indexOf('\0');
            return nul >= 0 ? line.substring(0, nul) : line.trim();
        } catch (Throwable ignored) {
            // /proc may be unreadable on some devices; isMainProcess falls back to true.
            return null;
        } finally {
            if (reader != null) {
                try {
                    reader.close();
                } catch (Throwable ignored) {
                    // Read-only file, nothing to flush.
                }
            }
        }
    }

    private synchronized void installCrashHandler(final Context appContext) {
        if (installed) {
            return;
        }
        installed = true;
        final Thread.UncaughtExceptionHandler previous =
                Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() {
            @Override
            public void uncaughtException(Thread thread, Throwable throwable) {
                try {
                    writeCrashReport(appContext, thread, throwable);
                } catch (Throwable writeError) {
                    Log.e(TAG, "could not write crash report", writeError);
                    DiagnosticsLog.append(TAG, "could not write crash report: " + Log.getStackTraceString(writeError));
                }
                if (previous != null) {
                    previous.uncaughtException(thread, throwable);
                }
            }
        });
    }

    private void installLifecycleLogging(Context appContext) {
        if (!(appContext instanceof Application)) {
            DiagnosticsLog.append(TAG, "application context unavailable, lifecycle logging off");
            return;
        }
        ((Application) appContext).registerActivityLifecycleCallbacks(
                new Application.ActivityLifecycleCallbacks() {
                    @Override
                    public void onActivityCreated(Activity activity, Bundle savedInstanceState) {
                        log("created", activity);
                    }

                    @Override
                    public void onActivityStarted(Activity activity) {
                        log("started", activity);
                    }

                    @Override
                    public void onActivityResumed(Activity activity) {
                        log("resumed", activity);
                    }

                    @Override
                    public void onActivityPaused(Activity activity) {
                        log("paused", activity);
                    }

                    @Override
                    public void onActivityStopped(Activity activity) {
                        log("stopped", activity);
                    }

                    @Override
                    public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                        log("saveInstanceState", activity);
                    }

                    @Override
                    public void onActivityDestroyed(Activity activity) {
                        log("destroyed", activity);
                    }

                    private void log(String event, Activity activity) {
                        DiagnosticsLog.append("Lifecycle",
                                event + " " + activity.getClass().getName());
                    }
                });
    }

    private void writeCrashReport(Context appContext, Thread thread, Throwable throwable) {
        File directory = new File(appContext.getFilesDir(), CRASH_DIR);
        if (!directory.exists() && !directory.mkdirs()) {
            Log.e(TAG, "could not create " + directory);
            return;
        }

        String timestamp = new SimpleDateFormat("yyyyMMdd-HHmmss-SSS", Locale.US)
                .format(new Date());
        File report = new File(directory, CRASH_PREFIX + timestamp + CRASH_SUFFIX);

        Writer writer = null;
        try {
            FileOutputStream stream = new FileOutputStream(report);
            writer = new OutputStreamWriter(stream, "UTF-8");
            writeHeader(writer, appContext, thread, throwable);
            writer.flush();
        } catch (Exception writeError) {
            Log.e(TAG, "could not write crash report", writeError);
            DiagnosticsLog.append(TAG, "could not write crash report: " + Log.getStackTraceString(writeError));
        } finally {
            if (writer != null) {
                try {
                    writer.close();
                } catch (Exception ignored) {
                    // Nothing useful left to do while the process is crashing.
                }
            }
        }
        pruneOldReports(directory);
    }

    private void writeHeader(Writer writer, Context appContext, Thread thread,
                             Throwable throwable) throws java.io.IOException {
        writer.write("XuperTV diagnostics crash report\n");
        writer.write("time: " + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.US)
                .format(new Date()) + "\n");
        writer.write("package: " + appContext.getPackageName() + "\n");
        try {
            PackageInfo info = appContext.getPackageManager()
                    .getPackageInfo(appContext.getPackageName(), 0);
            writer.write("version: " + info.versionName + " (" + info.versionCode + ")\n");
        } catch (Throwable ignored) {
            // Version metadata is optional; the report still records the crash.
            writer.write("version: unknown\n");
        }
        writer.write("device: " + Build.MANUFACTURER + " " + Build.MODEL
                + " (" + Build.DEVICE + ", " + Build.PRODUCT + ")\n");
        writer.write("android: " + Build.VERSION.RELEASE + " (API " + Build.VERSION.SDK_INT
                + "), abi=" + (Build.SUPPORTED_ABIS.length > 0 ? Build.SUPPORTED_ABIS[0] : "?")
                + "\n");
        writer.write("thread: " + thread.getName() + " (id=" + thread.getId() + ")\n\n");

        writer.write("--- uncaught exception ---\n");
        StringWriter stack = new StringWriter();
        PrintWriter print = new PrintWriter(stack);
        throwable.printStackTrace(print);
        print.flush();
        writer.write(stack.toString());
        writer.write("\n");

        writer.write("--- recent log (" + DiagnosticsLog.size() + " entries) ---\n");
        writer.write(DiagnosticsLog.dump());
    }

    private void pruneOldReports(File directory) {
        File[] files = directory.listFiles();
        if (files == null) {
            return;
        }
        java.util.ArrayList<File> reports = new java.util.ArrayList<File>();
        for (File file : files) {
            String name = file.getName();
            if (file.isFile() && name.startsWith(CRASH_PREFIX) && name.endsWith(CRASH_SUFFIX)) {
                reports.add(file);
            }
        }
        if (reports.size() <= MAX_CRASH_FILES) {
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
        int toDelete = sorted.length - MAX_CRASH_FILES;
        for (int i = 0; i < toDelete; i++) {
            if (!sorted[i].delete()) {
                Log.w(TAG, "could not delete " + sorted[i]);
            }
        }
    }

    @Override
    public Cursor query(Uri uri, String[] projection, String selection,
                        String[] selectionArgs, String sortOrder) {
        return null;
    }

    @Override
    public String getType(Uri uri) {
        return null;
    }

    @Override
    public Uri insert(Uri uri, ContentValues values) {
        return null;
    }

    @Override
    public int delete(Uri uri, String selection, String[] selectionArgs) {
        return 0;
    }

    @Override
    public int update(Uri uri, ContentValues values, String selection,
                      String[] selectionArgs) {
        return 0;
    }
}
