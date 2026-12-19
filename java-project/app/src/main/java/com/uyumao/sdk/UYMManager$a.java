package com.uyumao.sdk;

import android.content.Context;
import com.umeng.ccg.ActionInfo;
import com.uyumao.d;

public class UYMManager$a implements ActionInfo {
   public UYMManager$a(UYMManager var1) {
   }

   @Override
   public String getModule(Context var1) {
      return "anti";
   }

   @Override
   public String[] getSupportAction(Context var1) {
      return new String[]{"col_apl", "col_lbs", "col_bs", "col_wifi"};
   }

   @Override
   public boolean getSwitchState(Context var1, String var2) {
      boolean var3;
      if ("col_apl".equals(var2)) {
         var3 = d.f;
      } else {
         var3 = false;
      }

      boolean var4;
      boolean var5;
      boolean var6 = "col_lbs".equals(var2);
      var5 = true;
      var4 = var3;
      label33:
      if (var6) {
         var4 = d.a;
         var6 = d.b;
         if (!var4) {
            var4 = var3;
            if (!var6) {
               break label33;
            }
         }

         var4 = true;
      }

      var3 = var4;
      if ("col_bs".equals(var2)) {
         var3 = d.e;
      }

      if ("col_wifi".equals(var2)) {
         var6 = d.c;
         boolean var7 = d.d;
         var4 = var5;
         if (var6) {
            return var4;
         }

         if (var7) {
            var4 = var5;
            return var4;
         }
      }

      return var3;
   }

   @Override
   public void onCommand(Context param1, String param2, Object param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IndexOutOfBoundsException: Index 0 out of bounds for length 0
      //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
      //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
      //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
      //   at java.base/java.util.Objects.checkIndex(Objects.java:385)
      //   at java.base/java.util.ArrayList.remove(ArrayList.java:551)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.removeExceptionInstructionsEx(FinallyProcessor.java:1058)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.verifyFinallyEx(FinallyProcessor.java:573)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:90)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:185)
      //
      // Bytecode:
      // 00: aload 3
      // 01: checkcast org/json/JSONObject
      // 04: astore 2
      // 05: getstatic com/uyumao/d.a Z
      // 08: istore 4
      // 0a: aload 1
      // 0b: invokevirtual android/content/Context.getApplicationContext ()Landroid/content/Context;
      // 0e: putstatic com/uyumao/d.g Landroid/content/Context;
      // 11: aload 2
      // 12: ifnonnull 18
      // 15: goto 45
      // 18: aload 2
      // 19: ldc "actionName"
      // 1b: invokevirtual org/json/JSONObject.has (Ljava/lang/String;)Z
      // 1e: ifeq 45
      // 21: aload 2
      // 22: ldc "actionName"
      // 24: invokevirtual org/json/JSONObject.optString (Ljava/lang/String;)Ljava/lang/String;
      // 27: astore 3
      // 28: getstatic com/uyumao/d.m Ljava/util/Map;
      // 2b: aload 3
      // 2c: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 31: checkcast java/lang/Integer
      // 34: astore 3
      // 35: aload 3
      // 36: ifnull 45
      // 39: aload 1
      // 3a: aload 3
      // 3b: invokevirtual java/lang/Integer.intValue ()I
      // 3e: getstatic com/uyumao/d$e.a Lcom/uyumao/d;
      // 41: aload 2
      // 42: invokestatic com/uyumao/g.a (Landroid/content/Context;ILcom/uyumao/g$a;Ljava/lang/Object;)V
      // 45: return
      // 46: astore 1
      // 47: goto 45
      // try (11 -> 24): 33 null
      // try (26 -> 32): 33 null
   }
}
