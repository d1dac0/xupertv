package com.titan.ranger;

import android.util.Log;
import com.module.diagnostics.DiagnosticsLog;
import org.json.JSONException;
import org.json.JSONObject;

public abstract class a {
   public static String a(String var0) {
      try {
         JSONObject var1 = new JSONObject();
         var1.put("entries", var0);
         var0 = var1.toString();
      } catch (JSONException var2) {
         var2.printStackTrace();
         DiagnosticsLog.append("Analytics", "Failed to build entries payload: " + Log.getStackTraceString(var2));
         var0 = "";
      }

      return var0;
   }

   public static String b(String var0) {
      try {
         JSONObject var1 = new JSONObject();
         var1.put("env", var0);
         var0 = var1.toString();
      } catch (JSONException var2) {
         var2.printStackTrace();
         DiagnosticsLog.append("Analytics", "Failed to build env payload: " + Log.getStackTraceString(var2));
         var0 = "";
      }

      return var0;
   }

   public static String c(int var0, String var1, String var2) {
      try {
         JSONObject var3 = new JSONObject();
         var3.put("instance", var0);
         var3.put("name", var1);
         var3.put("data", var2);
         var1 = var3.toString();
      } catch (JSONException var4) {
         var4.printStackTrace();
         DiagnosticsLog.append("Analytics", "Failed to build instance/name/data payload: " + Log.getStackTraceString(var4));
         var1 = "";
      }

      return var1;
   }

   public static String d(int var0, String var1, String var2) {
      try {
         JSONObject var3 = new JSONObject();
         var3.put("instance", var0);
         var3.put("event", var1);
         var3.put("data", var2);
         var1 = var3.toString();
      } catch (JSONException var4) {
         var4.printStackTrace();
         DiagnosticsLog.append("Analytics", "Failed to build instance/event/data payload: " + Log.getStackTraceString(var4));
         var1 = "";
      }

      return var1;
   }

   public static String e(int var0, long var1, long var3) {
      String var5;
      try {
         JSONObject var7 = new JSONObject();
         var7.put("instance", var0);
         var7.put("progress", var1);
         var7.put("buffer", var3);
         var5 = var7.toString();
      } catch (JSONException var6) {
         var6.printStackTrace();
         DiagnosticsLog.append("Analytics", "Failed to build progress/buffer payload: " + Log.getStackTraceString(var6));
         var5 = "";
      }

      return var5;
   }

   public static String f(int var0, String var1, int var2, int var3, long var4, String var6) {
      try {
         JSONObject var7 = new JSONObject();
         var7.put("instance", var0);
         var7.put("event", var1);
         var7.put("err", var2);
         var7.put("extra", var3);
         var7.put("data", var4);
         var7.put("reason", var6);
         var1 = var7.toString();
      } catch (JSONException var8) {
         var8.printStackTrace();
         DiagnosticsLog.append("Analytics", "Failed to build player error payload: " + Log.getStackTraceString(var8));
         var1 = "";
      }

      return var1;
   }

   public static String g(int var0, String var1, String var2, int var3) {
      try {
         JSONObject var4 = new JSONObject();
         var4.put("instance", var0);
         var4.put("operation", var1);
         var4.put("data", var2);
         var4.put("err", var3);
         var1 = var4.toString();
      } catch (JSONException var5) {
         var5.printStackTrace();
         DiagnosticsLog.append("Analytics", "Failed to build operation payload: " + Log.getStackTraceString(var5));
         var1 = "";
      }

      return var1;
   }

   public static String h(String var0, String var1, String var2) {
      try {
         JSONObject var3 = new JSONObject();
         var3.put("object", var0);
         var3.put("type", var1);
         var3.put("event", var2);
         var0 = var3.toString();
      } catch (JSONException var4) {
         var4.printStackTrace();
         DiagnosticsLog.append("Analytics", "Failed to build object/type/event payload: " + Log.getStackTraceString(var4));
         var0 = "";
      }

      return var0;
   }

   public static String i(int var0, String var1, int var2) {
      try {
         JSONObject var3 = new JSONObject();
         var3.put("instance", var0);
         var3.put("player", var1);
         var3.put("err", var2);
         var1 = var3.toString();
      } catch (JSONException var4) {
         var4.printStackTrace();
         DiagnosticsLog.append("Analytics", "Failed to build player error payload (i): " + Log.getStackTraceString(var4));
         var1 = "";
      }

      return var1;
   }

   public static String j(int var0, String var1) {
      try {
         JSONObject var2 = new JSONObject();
         var2.put("instance", var0);
         var2.put("name", var1);
         var1 = var2.toString();
      } catch (JSONException var3) {
         var3.printStackTrace();
         DiagnosticsLog.append("Analytics", "Failed to build instance/name payload: " + Log.getStackTraceString(var3));
         var1 = "";
      }

      return var1;
   }

   public static String k(int var0, String var1, String var2, String var3) {
      try {
         JSONObject var4 = new JSONObject();
         var4.put("instance", var0);
         var4.put("name", var1);
         var4.put("program", var2);
         var4.put("extra", var3);
         var1 = var4.toString();
      } catch (JSONException var5) {
         var5.printStackTrace();
         DiagnosticsLog.append("Analytics", "Failed to build program payload: " + Log.getStackTraceString(var5));
         var1 = "";
      }

      return var1;
   }

   public static String l(int var0, String var1, long var2, long var4) {
      try {
         JSONObject var6 = new JSONObject();
         var6.put("instance", var0);
         var6.put("name", var1);
         var6.put("moment", var2);
         var6.put("offset", var4);
         var1 = var6.toString();
      } catch (JSONException var7) {
         var7.printStackTrace();
         DiagnosticsLog.append("Analytics", "Failed to build moment/offset payload: " + Log.getStackTraceString(var7));
         var1 = "";
      }

      return var1;
   }

   public static String m(int var0, String var1, String var2) {
      try {
         JSONObject var3 = new JSONObject();
         var3.put("instance", var0);
         var3.put("name", var1);
         var3.put("media", var2);
         var1 = var3.toString();
      } catch (JSONException var4) {
         var4.printStackTrace();
         DiagnosticsLog.append("Analytics", "Failed to build media payload: " + Log.getStackTraceString(var4));
         var1 = "";
      }

      return var1;
   }
}
