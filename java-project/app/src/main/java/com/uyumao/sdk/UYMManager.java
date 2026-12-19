package com.uyumao.sdk;

import android.content.Context;
import com.uyumao.d;

public class UYMManager {
   public static UYMManager a;

   public static void enableYm1(Context var0, boolean var1) {
      d.a = var1;
   }

   public static void enableYm2(Context var0, boolean var1) {
      d.b = var1;
   }

   public static void enableYm3(Context var0, boolean var1) {
      d.c = var1;
   }

   public static void enableYm4(Context var0, boolean var1) {
      d.d = var1;
   }

   public static void enableYm5(Context var0, boolean var1) {
      d.e = var1;
   }

   public static void enableYm6(Context param0, boolean param1) {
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
      // 00: iload 1
      // 01: putstatic com/uyumao/d.f Z
      // 04: ldc "com.umeng.commonsdk.UMConfigure"
      // 06: ldc "enableAplCollection"
      // 08: bipush 1
      // 09: anewarray 46
      // 0c: dup
      // 0d: bipush 0
      // 0e: getstatic java/lang/Boolean.TYPE Ljava/lang/Class;
      // 11: aastore
      // 12: invokestatic com/uyumao/t.a (Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;
      // 15: astore 0
      // 16: aload 0
      // 17: ifnull 2b
      // 1a: aload 0
      // 1b: aconst_null
      // 1c: bipush 1
      // 1d: anewarray 4
      // 20: dup
      // 21: bipush 0
      // 22: iload 1
      // 23: invokestatic java/lang/Boolean.valueOf (Z)Ljava/lang/Boolean;
      // 26: aastore
      // 27: invokestatic com/uyumao/t.a (Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
      // 2a: pop
      // 2b: return
      // 2c: astore 0
      // 2d: goto 2b
      // try (2 -> 12): 26 null
      // try (14 -> 25): 26 null
   }

   public static UYMManager getInstance() {
      synchronized (UYMManager.class) {
         if (a == null) {
            UYMManager var0 = new UYMManager();
            a = var0;
         }

         return a;
      }
   }

   public static String getSdkVersion() {
      return "1.1.4";
   }

   public static void processEvent(Context param0, String param1) {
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
      // 00: getstatic com/uyumao/d.a Z
      // 03: istore 2
      // 04: aload 0
      // 05: invokevirtual android/content/Context.getApplicationContext ()Landroid/content/Context;
      // 08: putstatic com/uyumao/d.g Landroid/content/Context;
      // 0b: aload 1
      // 0c: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 0f: ifeq 15
      // 12: goto 4b
      // 15: new org/json/JSONObject
      // 18: astore 3
      // 19: aload 3
      // 1a: aload 1
      // 1b: invokespecial org/json/JSONObject.<init> (Ljava/lang/String;)V
      // 1e: aload 3
      // 1f: ldc "actionName"
      // 21: invokevirtual org/json/JSONObject.has (Ljava/lang/String;)Z
      // 24: ifeq 4b
      // 27: aload 3
      // 28: ldc "actionName"
      // 2a: invokevirtual org/json/JSONObject.optString (Ljava/lang/String;)Ljava/lang/String;
      // 2d: astore 1
      // 2e: getstatic com/uyumao/d.m Ljava/util/Map;
      // 31: aload 1
      // 32: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 37: checkcast java/lang/Integer
      // 3a: astore 1
      // 3b: aload 1
      // 3c: ifnull 4b
      // 3f: aload 0
      // 40: aload 1
      // 41: invokevirtual java/lang/Integer.intValue ()I
      // 44: getstatic com/uyumao/d$e.a Lcom/uyumao/d;
      // 47: aload 3
      // 48: invokestatic com/uyumao/g.a (Landroid/content/Context;ILcom/uyumao/g$a;Ljava/lang/Object;)V
      // 4b: return
      // 4c: astore 0
      // 4d: goto 4b
      // try (9 -> 27): 36 null
      // try (29 -> 35): 36 null
   }

   public void init(Context param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
      //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
      //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
      //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
      //   at java.base/java.util.Objects.checkIndex(Objects.java:385)
      //   at java.base/java.util.ArrayList.remove(ArrayList.java:551)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.removeExceptionInstructionsEx(FinallyProcessor.java:1065)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.verifyFinallyEx(FinallyProcessor.java:566)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:90)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:185)
      //
      // Bytecode:
      // 000: aload 0
      // 001: monitorenter
      // 002: aload 1
      // 003: ifnonnull 009
      // 006: aload 0
      // 007: monitorexit
      // 008: return
      // 009: aload 1
      // 00a: invokevirtual android/content/Context.getApplicationContext ()Landroid/content/Context;
      // 00d: astore 4
      // 00f: getstatic com/uyumao/c.a Z
      // 012: istore 3
      // 013: bipush 1
      // 014: istore 2
      // 015: iload 3
      // 016: ifeq 01c
      // 019: goto 0ca
      // 01c: bipush 1
      // 01d: putstatic com/uyumao/c.a Z
      // 020: aload 4
      // 022: ldc "uyumao_info"
      // 024: bipush 0
      // 025: invokevirtual android/content/Context.getSharedPreferences (Ljava/lang/String;I)Landroid/content/SharedPreferences;
      // 028: astore 7
      // 02a: new java/text/SimpleDateFormat
      // 02d: astore 5
      // 02f: aload 5
      // 031: ldc "yyyyMMdd"
      // 033: invokestatic java/util/Locale.getDefault ()Ljava/util/Locale;
      // 036: invokespecial java/text/SimpleDateFormat.<init> (Ljava/lang/String;Ljava/util/Locale;)V
      // 039: new java/util/Date
      // 03c: astore 6
      // 03e: aload 6
      // 040: invokespecial java/util/Date.<init> ()V
      // 043: aload 7
      // 045: aload 5
      // 047: aload 6
      // 049: invokevirtual java/text/DateFormat.format (Ljava/util/Date;)Ljava/lang/String;
      // 04c: bipush 0
      // 04d: invokeinterface android/content/SharedPreferences.getBoolean (Ljava/lang/String;Z)Z 3
      // 052: ifeq 075
      // 055: new java/lang/Thread
      // 058: astore 6
      // 05a: new com/uyumao/a
      // 05d: astore 5
      // 05f: aload 5
      // 061: aload 4
      // 063: invokespecial com/uyumao/a.<init> (Landroid/content/Context;)V
      // 066: aload 6
      // 068: aload 5
      // 06a: invokespecial java/lang/Thread.<init> (Ljava/lang/Runnable;)V
      // 06d: aload 6
      // 06f: invokevirtual java/lang/Thread.start ()V
      // 072: goto 08e
      // 075: new com/uyumao/b
      // 078: astore 5
      // 07a: aload 5
      // 07c: aload 4
      // 07e: invokespecial com/uyumao/b.<init> (Landroid/content/Context;)V
      // 081: invokestatic com/uyumao/l.a ()Lcom/uyumao/l;
      // 084: invokevirtual com/uyumao/l.b ()Ljava/util/concurrent/ExecutorService;
      // 087: aload 5
      // 089: invokeinterface java/util/concurrent/Executor.execute (Ljava/lang/Runnable;)V 2
      // 08e: getstatic com/uyumao/c.b Lcom/uyumao/h;
      // 091: astore 5
      // 093: aload 5
      // 095: ifnull 09f
      // 098: aload 4
      // 09a: aload 5
      // 09c: invokevirtual android/content/Context.unregisterReceiver (Landroid/content/BroadcastReceiver;)V
      // 09f: new com/uyumao/h
      // 0a2: astore 5
      // 0a4: aload 5
      // 0a6: invokespecial com/uyumao/h.<init> ()V
      // 0a9: aload 5
      // 0ab: putstatic com/uyumao/c.b Lcom/uyumao/h;
      // 0ae: new android/content/IntentFilter
      // 0b1: astore 5
      // 0b3: aload 5
      // 0b5: invokespecial android/content/IntentFilter.<init> ()V
      // 0b8: aload 5
      // 0ba: ldc "android.net.conn.CONNECTIVITY_CHANGE"
      // 0bc: invokevirtual android/content/IntentFilter.addAction (Ljava/lang/String;)V
      // 0bf: aload 4
      // 0c1: getstatic com/uyumao/c.b Lcom/uyumao/h;
      // 0c4: aload 5
      // 0c6: invokevirtual android/content/Context.registerReceiver (Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;
      // 0c9: pop
      // 0ca: aload 1
      // 0cb: putstatic com/uyumao/e.a Landroid/content/Context;
      // 0ce: getstatic com/umeng/commonsdk/UMConfigure.umDebugLog Lcom/umeng/commonsdk/debug/UMLog;
      // 0d1: astore 1
      // 0d2: ldc com/umeng/commonsdk/UMConfigure
      // 0d4: ldc "registerActionInfo"
      // 0d6: bipush 1
      // 0d7: anewarray 46
      // 0da: dup
      // 0db: bipush 0
      // 0dc: ldc com/umeng/ccg/ActionInfo
      // 0de: aastore
      // 0df: invokevirtual java/lang/Class.getDeclaredMethod (Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;
      // 0e2: ifnull 0e8
      // 0e5: goto 0ea
      // 0e8: bipush 0
      // 0e9: istore 2
      // 0ea: iload 2
      // 0eb: ifeq 0fb
      // 0ee: new com/uyumao/sdk/UYMManager$a
      // 0f1: astore 1
      // 0f2: aload 1
      // 0f3: aload 0
      // 0f4: invokespecial com/uyumao/sdk/UYMManager$a.<init> (Lcom/uyumao/sdk/UYMManager;)V
      // 0f7: aload 1
      // 0f8: invokestatic com/umeng/commonsdk/UMConfigure.registerActionInfo (Lcom/umeng/ccg/ActionInfo;)V
      // 0fb: getstatic com/uyumao/d.f Z
      // 0fe: istore 3
      // 0ff: iload 3
      // 100: ifne 106
      // 103: aload 0
      // 104: monitorexit
      // 105: return
      // 106: getstatic com/uyumao/e.b Ljava/lang/ref/WeakReference;
      // 109: astore 1
      // 10a: aload 1
      // 10b: ifnull 12f
      // 10e: aload 1
      // 10f: invokevirtual java/lang/ref/Reference.get ()Ljava/lang/Object;
      // 112: checkcast java/util/concurrent/Future
      // 115: astore 1
      // 116: aload 1
      // 117: ifnull 12f
      // 11a: aload 1
      // 11b: invokeinterface java/util/concurrent/Future.isDone ()Z 1
      // 120: ifne 12f
      // 123: aload 1
      // 124: invokeinterface java/util/concurrent/Future.isCancelled ()Z 1
      // 129: ifne 12f
      // 12c: goto 154
      // 12f: new com/uyumao/q
      // 132: astore 1
      // 133: aload 1
      // 134: invokespecial com/uyumao/q.<init> ()V
      // 137: aload 1
      // 138: invokestatic com/uyumao/s.a (Ljava/lang/Runnable;)Ljava/util/concurrent/Future;
      // 13b: astore 1
      // 13c: new java/lang/ref/WeakReference
      // 13f: astore 4
      // 141: aload 4
      // 143: aload 1
      // 144: invokespecial java/lang/ref/WeakReference.<init> (Ljava/lang/Object;)V
      // 147: aload 4
      // 149: putstatic com/uyumao/e.b Ljava/lang/ref/WeakReference;
      // 14c: goto 154
      // 14f: astore 1
      // 150: aload 1
      // 151: invokevirtual java/lang/Throwable.printStackTrace ()V
      // 154: aload 0
      // 155: monitorexit
      // 156: return
      // 157: astore 1
      // 158: aload 0
      // 159: monitorexit
      // 15a: aload 1
      // 15b: athrow
      // 15c: astore 4
      // 15e: goto 0ca
      // 161: astore 1
      // 162: goto 0fb
      // try (7 -> 12): 159 null
      // try (17 -> 53): 159 null
      // try (54 -> 63): 159 null
      // try (63 -> 65): 164 null
      // try (67 -> 70): 164 null
      // try (70 -> 88): 164 null
      // try (88 -> 90): 159 null
      // try (90 -> 92): 166 null
      // try (92 -> 102): 166 null
      // try (107 -> 114): 166 null
      // try (114 -> 116): 159 null
      // try (121 -> 123): 153 null
      // try (125 -> 129): 153 null
      // try (131 -> 137): 153 null
      // try (138 -> 152): 153 null
      // try (154 -> 156): 159 null
   }
}
