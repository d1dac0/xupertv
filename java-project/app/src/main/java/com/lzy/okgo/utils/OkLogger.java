package com.lzy.okgo.utils;

import android.util.Log;

public class OkLogger {
   private static boolean isLogEnable;
   private static String tag;

   public static void d(String var0) {
      d(tag, var0);
   }

   public static void d(String var0, String var1) {
      if (isLogEnable) {
         Log.d(var0, var1);
      }
   }

   public static void debug(String var0, boolean var1) {
      tag = var0;
      isLogEnable = var1;
   }

   public static void debug(boolean var0) {
      debug(tag, var0);
   }

   public static void e(String var0) {
      e(tag, var0);
   }

   public static void e(String var0, String var1) {
      if (isLogEnable) {
         Log.e(var0, var1);
      }
   }

   public static void i(String var0) {
      i(tag, var0);
   }

   public static void i(String var0, String var1) {
      if (isLogEnable) {
         Log.i(var0, var1);
      }
   }

   public static void printStackTrace(Throwable var0) {
      if (isLogEnable && var0 != null) {
         var0.printStackTrace();
      }
   }

   public static void v(String var0) {
      v(tag, var0);
   }

   public static void v(String var0, String var1) {
      if (isLogEnable) {
         Log.v(var0, var1);
      }
   }

   public static void w(String var0) {
      w(tag, var0);
   }

   public static void w(String var0, String var1) {
      if (isLogEnable) {
         Log.w(var0, var1);
      }
   }
}
