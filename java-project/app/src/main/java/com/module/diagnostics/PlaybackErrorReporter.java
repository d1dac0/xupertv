package com.module.diagnostics;

import android.content.Context;
import android.util.Log;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/**
 * Records playback failures so they can be read back from an exported
 * diagnostics report.
 *
 * <p>Every entry goes to the in-memory {@link DiagnosticsLog} ring buffer and,
 * once {@link #initialize(Context)} has run, is appended to
 * {@code files/diagnostics/playback-errors.txt}. The file is capped and rotated
 * so a broken stream cannot fill the device storage.</p>
 *
 * <p>URLs are never stored verbatim: user-info credentials, query parameter
 * values and fragments are stripped first.</p>
 */
public final class PlaybackErrorReporter {

    /** Tag used for entries in {@link DiagnosticsLog}. */
    public static final String LOG_TAG = "Playback";

    /** File name under {@code files/diagnostics/}. */
    public static final String FILE_NAME = "playback-errors.txt";

    /** Rotate once the active file would grow past this many bytes. */
    static final long MAX_BYTES = 256 * 1024;

    /** Number of rotated files kept besides the active one. */
    static final int MAX_ROTATED_FILES = 2;

    private static final String DIRECTORY = "diagnostics";
    private static final int MAX_URL_CHARS = 400;
    private static final int MAX_REASON_CHARS = 400;

    private static final Object LOCK = new Object();

    private static volatile Context applicationContext;

    private PlaybackErrorReporter() {
    }

    /**
     * Gives the reporter a context so it can persist entries. Safe to call more
     * than once; only the application context is kept.
     */
    public static void initialize(Context context) {
        if (context == null) {
            return;
        }
        Context application = context.getApplicationContext();
        applicationContext = application != null ? application : context;
    }

    /**
     * Records one playback error. Never throws and never changes playback
     * behaviour.
     *
     * @param stage  short name of the code path, such as {@code "vod-player"}
     * @param what   player error code when the caller has one, otherwise -1
     * @param extra  player extra code when the caller has one, otherwise -1
     * @param reason error code or message supplied by the player
     * @param url    media URL if known; credentials and query values are redacted
     */
    public static void record(String stage, int what, int extra, String reason, String url) {
        String safeStage = clean(stage, "unknown", 60);
        String safeReason = clean(reason, "", MAX_REASON_CHARS);
        String safeUrl = redact(url);
        String message = "stage=" + safeStage
                + " what=" + what
                + " extra=" + extra
                + " reason=\"" + safeReason + "\""
                + " url=\"" + safeUrl + "\"";

        DiagnosticsLog.append(LOG_TAG, message);
        persist(message);
    }

    /**
     * Removes credentials and query values from a URL. Package-visible so the
     * redaction rules stay testable without a device.
     */
    public static String redact(String url) {
        if (url == null) {
            return "";
        }
        String value = url.trim();
        if (value.isEmpty()) {
            return "";
        }

        StringBuilder result = new StringBuilder(value.length());
        int authorityStart;
        int scheme = value.indexOf("://");
        if (scheme >= 0) {
            authorityStart = scheme + 3;
            result.append(value, 0, authorityStart);
        } else {
            authorityStart = 0;
        }

        int authorityEnd = value.length();
        for (int i = authorityStart; i < value.length(); i++) {
            char c = value.charAt(i);
            if (c == '/' || c == '?' || c == '#') {
                authorityEnd = i;
                break;
            }
        }

        String authority = value.substring(authorityStart, authorityEnd);
        int userInfo = authority.lastIndexOf('@');
        if (userInfo >= 0) {
            authority = authority.substring(userInfo + 1);
        }
        result.append(authority);

        int pathEnd = value.length();
        for (int i = authorityEnd; i < value.length(); i++) {
            char c = value.charAt(i);
            if (c == '?' || c == '#') {
                pathEnd = i;
                break;
            }
        }
        result.append(value, authorityEnd, pathEnd);

        if (pathEnd < value.length() && value.charAt(pathEnd) == '?') {
            int fragment = value.indexOf('#', pathEnd);
            int queryEnd = fragment >= 0 ? fragment : value.length();
            String query = value.substring(pathEnd + 1, queryEnd);
            result.append('?');
            String[] pairs = query.split("&", -1);
            for (int i = 0; i < pairs.length; i++) {
                if (i > 0) {
                    result.append('&');
                }
                String pair = pairs[i];
                if (pair.isEmpty()) {
                    continue;
                }
                int equals = pair.indexOf('=');
                if (equals >= 0) {
                    result.append(pair, 0, equals).append("=***");
                } else {
                    result.append(pair).append("=***");
                }
            }
        }
        // Fragments are dropped entirely: they often carry tokens as well.

        if (result.length() > MAX_URL_CHARS) {
            return result.substring(0, MAX_URL_CHARS) + "...";
        }
        return result.toString();
    }

    private static String clean(String value, String fallback, int maxChars) {
        if (value == null) {
            return fallback;
        }
        String cleaned = value.replace('\r', ' ').replace('\n', ' ').trim();
        if (cleaned.isEmpty()) {
            return fallback;
        }
        if (cleaned.length() > maxChars) {
            cleaned = cleaned.substring(0, maxChars) + "...";
        }
        return cleaned;
    }

    private static void persist(String message) {
        Context context = applicationContext;
        if (context == null) {
            return;
        }

        String line = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.US)
                .format(new Date()) + " " + message + "\n";
        byte[] bytes;
        try {
            bytes = line.getBytes("UTF-8");
        } catch (IOException impossible) {
            // UTF-8 always exists; keep the compiler happy.
            return;
        }

        synchronized (LOCK) {
            File directory = new File(context.getFilesDir(), DIRECTORY);
            if (!directory.exists() && !directory.mkdirs()) {
                Log.w(LOG_TAG, "could not create " + directory);
                return;
            }

            File file = new File(directory, FILE_NAME);
            if (file.length() + bytes.length > MAX_BYTES) {
                rotate(directory, file);
            }

            FileOutputStream stream = null;
            try {
                stream = new FileOutputStream(file, true);
                stream.write(bytes);
                stream.flush();
            } catch (IOException writeError) {
                Log.w(LOG_TAG, "could not write " + file, writeError);
                DiagnosticsLog.append(LOG_TAG, "could not write " + file + ": " + Log.getStackTraceString(writeError));
            } finally {
                if (stream != null) {
                    try {
                        stream.close();
                    } catch (IOException ignored) {
                        // Nothing useful left to do.
                    }
                }
            }
        }
    }

    private static void rotate(File directory, File file) {
        File oldest = new File(directory, file.getName() + "." + MAX_ROTATED_FILES);
        if (oldest.exists() && !oldest.delete()) {
            Log.w(LOG_TAG, "could not delete " + oldest);
        }
        for (int index = MAX_ROTATED_FILES - 1; index >= 1; index--) {
            File from = new File(directory, file.getName() + "." + index);
            File to = new File(directory, file.getName() + "." + (index + 1));
            if (from.exists() && !from.renameTo(to)) {
                Log.w(LOG_TAG, "could not rotate " + from + " to " + to);
            }
        }
        if (file.exists() && !file.renameTo(new File(directory, file.getName() + ".1"))) {
            Log.w(LOG_TAG, "could not rotate " + file);
        }
    }
}
