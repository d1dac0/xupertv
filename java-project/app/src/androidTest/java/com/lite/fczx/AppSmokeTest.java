package com.lite.fczx;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

import android.content.Context;

import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.platform.app.InstrumentationRegistry;

import org.junit.Test;
import org.junit.runner.RunWith;

/**
 * Instrumentation smoke test: the target application starts and its context is usable.
 *
 * <p>This app is a hybrid build: part of the code is compiled by Gradle and the rest comes from
 * the original dex files appended by hybridize.py. The target Application class
 * (com.interactive.brasiliptv.app.AppWrapper) lives in the appended dex, so this test only starts
 * when the installed APK is the hybrid one.
 */
@RunWith(AndroidJUnit4.class)
public class AppSmokeTest {

    @Test
    public void appContextStarts() {
        Context context = InstrumentationRegistry.getInstrumentation().getTargetContext();
        assertNotNull(context);
        assertEquals("com.lite.fczx", context.getPackageName());
        assertNotNull(context.getApplicationContext());
        assertNotNull(context.getApplicationContext().getClassLoader());
    }
}
