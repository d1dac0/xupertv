package com.module.diagnostics;

import java.text.SimpleDateFormat;
import java.util.ArrayDeque;
import java.util.Date;
import java.util.Locale;

/**
 * Small, dependency-free in-memory log used by on-device diagnostics.
 *
 * <p>Keeps the most recent {@link #MAX_ENTRIES} lines in a bounded ring buffer.
 * Every method is safe to call from any thread: the buffer is guarded by its
 * own monitor and timestamps are formatted with a per-call formatter because
 * {@link SimpleDateFormat} is not thread-safe.</p>
 */
public final class DiagnosticsLog {

    /** Maximum number of lines kept in memory. */
    public static final int MAX_ENTRIES = 500;

    private static final ArrayDeque<String> ENTRIES = new ArrayDeque<String>(MAX_ENTRIES);

    private DiagnosticsLog() {
    }

    /**
     * Appends one line to the ring buffer, dropping the oldest line when the
     * buffer is full.
     *
     * @param tag     short category such as {@code "Lifecycle"} or {@code "Playback"}
     * @param message free-form message; a null value is stored as an empty string
     */
    public static void append(String tag, String message) {
        String safeTag = tag == null ? "App" : tag;
        String safeMessage = message == null ? "" : message;
        String timestamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.US)
                .format(new Date());
        String line = timestamp + " [" + safeTag + "] " + safeMessage;
        synchronized (ENTRIES) {
            while (ENTRIES.size() >= MAX_ENTRIES) {
                ENTRIES.removeFirst();
            }
            ENTRIES.addLast(line);
        }
    }

    /** Returns every buffered line as text, oldest first, one line per entry. */
    public static String dump() {
        StringBuilder builder = new StringBuilder();
        synchronized (ENTRIES) {
            for (String entry : ENTRIES) {
                builder.append(entry).append('\n');
            }
        }
        return builder.toString();
    }

    /** Number of buffered lines (never more than {@link #MAX_ENTRIES}). */
    public static int size() {
        synchronized (ENTRIES) {
            return ENTRIES.size();
        }
    }

    /** Clears the buffer. Intended for tests and diagnostics resets. */
    public static void clear() {
        synchronized (ENTRIES) {
            ENTRIES.clear();
        }
    }
}
