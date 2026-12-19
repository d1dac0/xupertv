package com.uyumao;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

public class h extends BroadcastReceiver {
   public long a = 0L;

   public void onReceive(Context param1, Intent param2) {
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
      // 000: ldc "android.net.conn.CONNECTIVITY_CHANGE"
      // 002: aload 2
      // 003: invokevirtual android/content/Intent.getAction ()Ljava/lang/String;
      // 006: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 009: ifeq 1fe
      // 00c: aload 1
      // 00d: ldc "android.permission.ACCESS_NETWORK_STATE"
      // 00f: invokestatic com/uyumao/e.a (Landroid/content/Context;Ljava/lang/String;)Z
      // 012: ifne 016
      // 015: return
      // 016: aload 1
      // 017: ldc "connectivity"
      // 019: invokevirtual android/content/Context.getSystemService (Ljava/lang/String;)Ljava/lang/Object;
      // 01c: checkcast android/net/ConnectivityManager
      // 01f: astore 5
      // 021: bipush 1
      // 022: istore 3
      // 023: aload 5
      // 025: bipush 1
      // 026: invokevirtual android/net/ConnectivityManager.getNetworkInfo (I)Landroid/net/NetworkInfo;
      // 029: astore 2
      // 02a: aload 5
      // 02c: bipush 0
      // 02d: invokevirtual android/net/ConnectivityManager.getNetworkInfo (I)Landroid/net/NetworkInfo;
      // 030: astore 6
      // 032: aload 2
      // 033: invokevirtual android/net/NetworkInfo.isConnected ()Z
      // 036: istore 4
      // 038: aconst_null
      // 039: astore 9
      // 03b: iload 4
      // 03d: ifeq 0a6
      // 040: aload 6
      // 042: invokevirtual android/net/NetworkInfo.isConnected ()Z
      // 045: ifeq 0a6
      // 048: aload 0
      // 049: getfield com/uyumao/h.a J
      // 04c: lconst_0
      // 04d: lcmp
      // 04e: iflt 061
      // 051: invokestatic java/lang/System.currentTimeMillis ()J
      // 054: aload 0
      // 055: getfield com/uyumao/h.a J
      // 058: lsub
      // 059: ldc2_w 500
      // 05c: lcmp
      // 05d: ifgt 061
      // 060: return
      // 061: aload 0
      // 062: invokestatic java/lang/System.currentTimeMillis ()J
      // 065: putfield com/uyumao/h.a J
      // 068: ldc "NetChangeReceiver"
      // 06a: ldc "WIFI已连接,移动数据已连接"
      // 06c: invokestatic android/util/Log.i (Ljava/lang/String;Ljava/lang/String;)I
      // 06f: pop
      // 070: getstatic com/uyumao/d.c Z
      // 073: ifeq 087
      // 076: aload 1
      // 077: invokestatic com/uyumao/e.g (Landroid/content/Context;)[Ljava/lang/String;
      // 07a: astore 2
      // 07b: aload 2
      // 07c: bipush 0
      // 07d: aaload
      // 07e: astore 5
      // 080: aload 2
      // 081: bipush 1
      // 082: aaload
      // 083: astore 2
      // 084: goto 08c
      // 087: aconst_null
      // 088: astore 2
      // 089: aconst_null
      // 08a: astore 5
      // 08c: aload 6
      // 08e: invokestatic com/uyumao/e.a (Landroid/net/NetworkInfo;)Ljava/lang/String;
      // 091: astore 7
      // 093: aload 1
      // 094: invokestatic com/uyumao/e.d (Landroid/content/Context;)Ljava/lang/String;
      // 097: astore 8
      // 099: aload 5
      // 09b: astore 6
      // 09d: aload 8
      // 09f: astore 5
      // 0a1: bipush 3
      // 0a2: istore 3
      // 0a3: goto 14d
      // 0a6: aload 2
      // 0a7: invokevirtual android/net/NetworkInfo.isConnected ()Z
      // 0aa: ifne 0d4
      // 0ad: aload 6
      // 0af: invokevirtual android/net/NetworkInfo.isConnected ()Z
      // 0b2: ifeq 0d4
      // 0b5: ldc "NetChangeReceiver"
      // 0b7: ldc "WIFI已断开,移动数据已连接"
      // 0b9: invokestatic android/util/Log.i (Ljava/lang/String;Ljava/lang/String;)I
      // 0bc: pop
      // 0bd: aload 6
      // 0bf: invokestatic com/uyumao/e.a (Landroid/net/NetworkInfo;)Ljava/lang/String;
      // 0c2: astore 7
      // 0c4: aload 1
      // 0c5: invokestatic com/uyumao/e.d (Landroid/content/Context;)Ljava/lang/String;
      // 0c8: astore 5
      // 0ca: bipush 2
      // 0cb: istore 3
      // 0cc: aconst_null
      // 0cd: astore 2
      // 0ce: aconst_null
      // 0cf: astore 6
      // 0d1: goto 14d
      // 0d4: aload 2
      // 0d5: invokevirtual android/net/NetworkInfo.isConnected ()Z
      // 0d8: ifeq 137
      // 0db: aload 6
      // 0dd: invokevirtual android/net/NetworkInfo.isConnected ()Z
      // 0e0: ifne 137
      // 0e3: aload 0
      // 0e4: getfield com/uyumao/h.a J
      // 0e7: lconst_0
      // 0e8: lcmp
      // 0e9: iflt 0fc
      // 0ec: invokestatic java/lang/System.currentTimeMillis ()J
      // 0ef: aload 0
      // 0f0: getfield com/uyumao/h.a J
      // 0f3: lsub
      // 0f4: ldc2_w 500
      // 0f7: lcmp
      // 0f8: ifgt 0fc
      // 0fb: return
      // 0fc: aload 0
      // 0fd: invokestatic java/lang/System.currentTimeMillis ()J
      // 100: putfield com/uyumao/h.a J
      // 103: ldc "NetChangeReceiver"
      // 105: ldc "WIFI已连接,移动数据已断开"
      // 107: invokestatic android/util/Log.i (Ljava/lang/String;Ljava/lang/String;)I
      // 10a: pop
      // 10b: getstatic com/uyumao/d.c Z
      // 10e: ifeq 128
      // 111: aload 1
      // 112: invokestatic com/uyumao/e.g (Landroid/content/Context;)[Ljava/lang/String;
      // 115: astore 2
      // 116: aload 2
      // 117: bipush 0
      // 118: aaload
      // 119: astore 6
      // 11b: aload 2
      // 11c: bipush 1
      // 11d: aaload
      // 11e: astore 2
      // 11f: aconst_null
      // 120: astore 7
      // 122: aconst_null
      // 123: astore 5
      // 125: goto 14d
      // 128: aconst_null
      // 129: astore 7
      // 12b: aconst_null
      // 12c: astore 2
      // 12d: aload 2
      // 12e: astore 5
      // 130: aload 5
      // 132: astore 6
      // 134: goto 14d
      // 137: ldc "NetChangeReceiver"
      // 139: ldc "WIFI已断开,移动数据已断开"
      // 13b: invokestatic android/util/Log.i (Ljava/lang/String;Ljava/lang/String;)I
      // 13e: pop
      // 13f: aconst_null
      // 140: astore 7
      // 142: aconst_null
      // 143: astore 2
      // 144: aload 2
      // 145: astore 5
      // 147: aload 5
      // 149: astore 6
      // 14b: bipush 0
      // 14c: istore 3
      // 14d: new org/json/JSONObject
      // 150: astore 8
      // 152: aload 8
      // 154: invokespecial org/json/JSONObject.<init> ()V
      // 157: aload 8
      // 159: ldc "type"
      // 15b: iload 3
      // 15c: invokevirtual org/json/JSONObject.put (Ljava/lang/String;I)Lorg/json/JSONObject;
      // 15f: pop
      // 160: aload 6
      // 162: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 165: ifne 182
      // 168: aload 2
      // 169: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 16c: ifne 182
      // 16f: aload 8
      // 171: ldc "wifi_ssid"
      // 173: aload 6
      // 175: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 178: pop
      // 179: aload 8
      // 17b: ldc "wifi_bssid"
      // 17d: aload 2
      // 17e: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 181: pop
      // 182: aload 7
      // 184: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 187: ifne 1a6
      // 18a: aload 5
      // 18c: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 18f: ifne 1a6
      // 192: aload 8
      // 194: ldc "mobile_type"
      // 196: aload 7
      // 198: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 19b: pop
      // 19c: aload 8
      // 19e: ldc "mobile_carrier"
      // 1a0: aload 5
      // 1a2: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 1a5: pop
      // 1a6: aload 8
      // 1a8: ldc "systemtime"
      // 1aa: invokestatic java/lang/System.currentTimeMillis ()J
      // 1ad: invokevirtual org/json/JSONObject.put (Ljava/lang/String;J)Lorg/json/JSONObject;
      // 1b0: pop
      // 1b1: goto 1c9
      // 1b4: astore 5
      // 1b6: aload 8
      // 1b8: astore 2
      // 1b9: goto 1c1
      // 1bc: astore 5
      // 1be: aload 9
      // 1c0: astore 2
      // 1c1: aload 5
      // 1c3: invokevirtual java/lang/Throwable.printStackTrace ()V
      // 1c6: aload 2
      // 1c7: astore 8
      // 1c9: aload 8
      // 1cb: ifnull 1fe
      // 1ce: ldc "NetChangeReceiver"
      // 1d0: aload 8
      // 1d2: invokevirtual org/json/JSONObject.toString ()Ljava/lang/String;
      // 1d5: invokestatic android/util/Log.d (Ljava/lang/String;Ljava/lang/String;)I
      // 1d8: pop
      // 1d9: invokestatic com/uyumao/l.a ()Lcom/uyumao/l;
      // 1dc: invokevirtual com/uyumao/l.b ()Ljava/util/concurrent/ExecutorService;
      // 1df: astore 2
      // 1e0: new com/uyumao/h$a
      // 1e3: astore 5
      // 1e5: aload 5
      // 1e7: aload 0
      // 1e8: aload 1
      // 1e9: aload 8
      // 1eb: invokespecial com/uyumao/h$a.<init> (Lcom/uyumao/h;Landroid/content/Context;Lorg/json/JSONObject;)V
      // 1ee: aload 2
      // 1ef: aload 5
      // 1f1: invokeinterface java/util/concurrent/Executor.execute (Ljava/lang/Runnable;)V 2
      // 1f6: goto 1fe
      // 1f9: astore 1
      // 1fa: aload 1
      // 1fb: invokevirtual java/lang/Throwable.printStackTrace ()V
      // 1fe: return
      // 1ff: astore 1
      // 200: goto 1fe
      // try (0 -> 9): 259 null
      // try (10 -> 15): 259 null
      // try (17 -> 28): 259 null
      // try (32 -> 47): 259 null
      // try (48 -> 60): 259 null
      // try (73 -> 79): 259 null
      // try (86 -> 102): 259 null
      // try (109 -> 127): 259 null
      // try (128 -> 140): 259 null
      // try (162 -> 166): 259 null
      // try (176 -> 180): 227 null
      // try (180 -> 201): 223 null
      // try (201 -> 217): 223 null
      // try (217 -> 222): 223 null
      // try (230 -> 232): 259 null
      // try (236 -> 241): 259 null
      // try (241 -> 254): 255 null
      // try (256 -> 258): 259 null
   }
}
