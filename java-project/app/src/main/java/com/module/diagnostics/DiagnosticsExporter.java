package com.module.diagnostics;

import android.content.Context;
import android.util.Log;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/**
 * Bundles the diagnostics files written by {@link DiagnosticsProvider} and
 * {@link AnrWatchdog} into a single zip a user can copy over USB.
 *
 * <p>The source directory is {@code files/diagnostics} (crash and ANR reports,
 * all {@code *.txt}); the archive is written to
 * {@code getExternalFilesDir(null)/diagnostics/xupertv-diag-<timestamp>.zip},
 * which is visible to {@code adb} and to any file manager without root. Only the
 * newest {@link #MAX_ZIPS} archives are kept so the export survives repeated
 * app starts without filling the device.</p>
 *
 * <p>Zipping touches the disk, so it always runs on a background thread when
 * triggered through {@link #exportAsync(Context)}. {@link #export(Context)} is
 * the synchronous worker and must not be called from the main thread.</p>
 */
public final class DiagnosticsExporter {

    private static final String TAG = "DiagnosticsExporter";
    private static final String DIAGNOSTICS_DIR = "diagnostics";
    private static final String ZIP_PREFIX = "xupertv-diag-";
    private static final String ZIP_SUFFIX = ".zip";
    private static final String TXT_SUFFIX = ".txt";

    /** Number of exported archives kept on disk. */
    static final int MAX_ZIPS = 3;

    private static final Object LOCK = new Object();
    private static final AtomicBoolean STARTUP_EXPORT = new AtomicBoolean();

    private static final ExecutorService EXECUTOR =
            Executors.newSingleThreadExecutor(new ThreadFactory() {
                @Override
                public Thread newThread(Runnable runnable) {
                    Thread thread = new Thread(runnable, "diagnostics-export");
                    thread.setDaemon(true);
                    return thread;
                }
            });

    private DiagnosticsExporter() {
    }

    /**
     * Zips every {@code files/diagnostics/*.txt} file into the external files
     * directory and prunes old archives.
     *
     * <p>This blocks on file I/O: call it from a worker thread. Use
     * {@link #exportAsync(Context)} from UI code.</p>
     *
     * @return the zip that was written, or {@code null} when there is nothing to
     *         export or the external directory is not available
     */
    public static File export(Context context) {
        if (context == null) {
            return null;
        }
        Context appContext = context.getApplicationContext();
        if (appContext == null) {
            appContext = context;
        }
        synchronized (LOCK) {
            File[] sources = txtFiles(new File(appContext.getFilesDir(), DIAGNOSTICS_DIR));
            if (sources.length == 0) {
                return null;
            }
            File external = appContext.getExternalFilesDir(null);
            if (external == null) {
                Log.w(TAG, "external files directory unavailable, nothing exported");
                return null;
            }
            File targetDir = new File(external, DIAGNOSTICS_DIR);
            if (!targetDir.isDirectory() && !targetDir.mkdirs()) {
                Log.e(TAG, "could not create " + targetDir);
                return null;
            }
            File zip = newZipFile(targetDir);
            try {
                writeZip(zip, sources);
            } catch (IOException writeError) {
                Log.e(TAG, "could not write " + zip, writeError);
                DiagnosticsLog.append(TAG, "could not write " + zip + ": " + Log.getStackTraceString(writeError));
                if (!zip.delete()) {
                    Log.w(TAG, "could not delete partial " + zip);
                }
                return null;
            }
            pruneOldZips(targetDir);
            DiagnosticsLog.append(TAG, "exported " + sources.length + " files to " + zip);
            return zip;
        }
    }

    /**
     * Runs {@link #export(Context)} on a background thread.
     *
     * <p>Safe to call from the main thread. This is the entry point a UI should
     * use; the returned future resolves to the written zip, or {@code null}
     * when there was nothing to export.</p>
     */
    public static Future<File> exportAsync(final Context context) {
        final Context appContext = context == null ? null
                : (context.getApplicationContext() != null
                        ? context.getApplicationContext() : context);
        return EXECUTOR.submit(new java.util.concurrent.Callable<File>() {
            @Override
            public File call() {
                return export(appContext);
            }
        });
    }

    /**
     * Exports at most once per process, for the app-start trigger. Later calls
     * are ignored so a single launch never writes several archives.
     */
    static void exportOnStartup(Context context) {
        if (!STARTUP_EXPORT.compareAndSet(false, true)) {
            return;
        }
        if (context != null) {
            Context appContext = context.getApplicationContext();
            DiagnosticsLog.append(TAG, "startup export scheduled for "
                    + (appContext == null ? context : appContext).getPackageName());
        }
        exportAsync(context);
    }

    private static File[] txtFiles(File directory) {
        File[] files = directory.listFiles();
        if (files == null) {
            return new File[0];
        }
        List<File> reports = new ArrayList<File>();
        for (File file : files) {
            if (file.isFile() && file.getName().endsWith(TXT_SUFFIX)) {
                reports.add(file);
            }
        }
        File[] sorted = reports.toArray(new File[reports.size()]);
        Arrays.sort(sorted, new Comparator<File>() {
            @Override
            public int compare(File left, File right) {
                return left.getName().compareTo(right.getName());
            }
        });
        return sorted;
    }

    private static File newZipFile(File targetDir) {
        String stamp = new SimpleDateFormat("yyyyMMdd-HHmmss", Locale.US).format(new Date());
        File zip = new File(targetDir, ZIP_PREFIX + stamp + ZIP_SUFFIX);
        int suffix = 1;
        while (zip.exists()) {
            zip = new File(targetDir, ZIP_PREFIX + stamp + "-" + suffix + ZIP_SUFFIX);
            suffix++;
        }
        return zip;
    }

    private static void writeZip(File zip, File[] sources) throws IOException {
        ZipOutputStream out = null;
        try {
            out = new ZipOutputStream(new FileOutputStream(zip));
            byte[] buffer = new byte[8192];
            for (File source : sources) {
                InputStream in = null;
                try {
                    in = new FileInputStream(source);
                    ZipEntry entry = new ZipEntry(source.getName());
                    entry.setTime(source.lastModified());
                    out.putNextEntry(entry);
                    int read;
                    while ((read = in.read(buffer)) != -1) {
                        out.write(buffer, 0, read);
                    }
                    out.closeEntry();
                } finally {
                    if (in != null) {
                        try {
                            in.close();
                        } catch (IOException ignored) {
                            // Read-only stream, nothing to flush.
                        }
                    }
                }
            }
            out.finish();
        } finally {
            if (out != null) {
                try {
                    out.close();
                } catch (IOException ignored) {
                    // The archive is complete after finish(); nothing else to do.
                }
            }
        }
    }

    private static void pruneOldZips(File targetDir) {
        File[] files = targetDir.listFiles();
        if (files == null) {
            return;
        }
        List<File> archives = new ArrayList<File>();
        for (File file : files) {
            String name = file.getName();
            if (file.isFile() && name.startsWith(ZIP_PREFIX) && name.endsWith(ZIP_SUFFIX)) {
                archives.add(file);
            }
        }
        if (archives.size() <= MAX_ZIPS) {
            return;
        }
        File[] sorted = archives.toArray(new File[archives.size()]);
        Arrays.sort(sorted, new Comparator<File>() {
            @Override
            public int compare(File left, File right) {
                // Timestamped names sort chronologically; oldest first.
                return left.getName().compareTo(right.getName());
            }
        });
        int toDelete = sorted.length - MAX_ZIPS;
        for (int i = 0; i < toDelete; i++) {
            if (!sorted[i].delete()) {
                Log.w(TAG, "could not delete " + sorted[i]);
            }
        }
    }
}
