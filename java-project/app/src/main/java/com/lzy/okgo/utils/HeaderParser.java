package com.lzy.okgo.utils;

import android.text.TextUtils;
import android.util.Log;
import com.lzy.okgo.cache.CacheEntity;
import com.lzy.okgo.cache.CacheMode;
import com.lzy.okgo.model.HttpHeaders;
import com.lzy.okgo.request.base.Request;
import com.module.diagnostics.DiagnosticsLog;
import java.util.Locale;
import java.util.StringTokenizer;
import okhttp3.Headers;

public class HeaderParser {
   public static <T> void addCacheHeaders(Request var0, CacheEntity<T> var1, CacheMode var2) {
      if (var1 != null && var2 == CacheMode.DEFAULT) {
         HttpHeaders var5 = var1.getResponseHeaders();
         if (var5 != null) {
            String var6 = var5.get("ETag");
            if (var6 != null) {
               var0.headers("If-None-Match", var6);
            }

            long var3 = HttpHeaders.getLastModified(var5.get("Last-Modified"));
            if (var3 > 0L) {
               var0.headers("If-Modified-Since", HttpHeaders.formatMillisToGMT(var3));
            }
         }
      }
   }

   public static <T> CacheEntity<T> createCacheEntity(Headers var0, T var1, CacheMode var2, String var3) {
      long var4;
      if (var2 == CacheMode.DEFAULT) {
         long var10 = HttpHeaders.getDate(var0.get("Date"));
         long var8 = HttpHeaders.getExpiration(var0.get("Expires"));
         String var18 = HttpHeaders.getCacheControl(var0.get("Cache-Control"), var0.get("Pragma"));
         if (TextUtils.isEmpty(var18) && var8 <= 0L) {
            return null;
         }

         if (!TextUtils.isEmpty(var18)) {
            StringTokenizer var19 = new StringTokenizer(var18, ",");
            var4 = 0L;

            while (true) {
               long var6 = var4;
               var4 = var6;
               if (!var19.hasMoreTokens()) {
                  break;
               }

               String var14 = var19.nextToken().trim().toLowerCase(Locale.getDefault());
               if (var14.equals("no-cache") || var14.equals("no-store")) {
                  return null;
               }

               var4 = var6;
               if (var14.startsWith("max-age=")) {
                  long var12;
                  try {
                     var12 = Long.parseLong(var14.substring(8));
                  } catch (Exception var16) {
                     OkLogger.printStackTrace(var16);
                     DiagnosticsLog.append("HttpCache", "Failed to parse max-age from '" + var14 + "': " + Log.getStackTraceString(var16));
                     var4 = var6;
                     continue;
                  }

                  var4 = var12;
                  if (var12 <= 0L) {
                     return null;
                  }
               }
            }
         } else {
            var4 = 0L;
         }

         long var23 = System.currentTimeMillis();
         if (var10 > 0L) {
            var23 = var10;
         }

         if (var4 > 0L) {
            var4 = var23 + var4 * 1000L;
         } else if (var8 >= 0L) {
            var4 = var8;
         } else {
            var4 = 0L;
         }
      } else {
         var4 = System.currentTimeMillis();
      }

      HttpHeaders var20 = new HttpHeaders();

      for (String var24 : var0.names()) {
         var20.put(var24, var0.get(var24));
      }

      CacheEntity var17 = new CacheEntity();
      var17.setKey(var3);
      var17.setData(var1);
      var17.setLocalExpire(var4);
      var17.setResponseHeaders(var20);
      return var17;
   }
}
