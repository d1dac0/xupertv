package com.uyumao;

public final class q implements Runnable {
   @Override
   public void run() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic com/uyumao/e.a Landroid/content/Context;
      // 003: astore 7
      // 005: getstatic com/uyumao/o.a Lcom/uyumao/o;
      // 008: ifnonnull 033
      // 00b: ldc com/uyumao/o
      // 00d: monitorenter
      // 00e: getstatic com/uyumao/o.a Lcom/uyumao/o;
      // 011: ifnonnull 025
      // 014: new com/uyumao/o
      // 017: astore 6
      // 019: aload 6
      // 01b: aload 7
      // 01d: invokespecial com/uyumao/o.<init> (Landroid/content/Context;)V
      // 020: aload 6
      // 022: putstatic com/uyumao/o.a Lcom/uyumao/o;
      // 025: ldc com/uyumao/o
      // 027: monitorexit
      // 028: goto 033
      // 02b: astore 6
      // 02d: ldc com/uyumao/o
      // 02f: monitorexit
      // 030: aload 6
      // 032: athrow
      // 033: getstatic com/uyumao/o.a Lcom/uyumao/o;
      // 036: astore 8
      // 038: aload 8
      // 03a: getfield com/uyumao/o.b Landroid/content/Context;
      // 03d: invokestatic com/uyumao/n.c (Landroid/content/Context;)Z
      // 040: ifne 046
      // 043: goto 05b
      // 046: aload 8
      // 048: invokevirtual com/uyumao/o.a ()J
      // 04b: lstore 4
      // 04d: aload 8
      // 04f: getfield com/uyumao/o.c Lcom/uyumao/o$a;
      // 052: ldc "smart_lc"
      // 054: lload 4
      // 056: lconst_1
      // 057: ladd
      // 058: invokevirtual com/uyumao/o$a.b (Ljava/lang/String;J)V
      // 05b: aload 8
      // 05d: getfield com/uyumao/o.c Lcom/uyumao/o$a;
      // 060: astore 6
      // 062: new java/lang/StringBuilder
      // 065: dup
      // 066: invokespecial java/lang/StringBuilder.<init> ()V
      // 069: astore 7
      // 06b: aload 7
      // 06d: aload 6
      // 06f: getfield com/uyumao/o$a.a Ljava/lang/String;
      // 072: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 075: pop
      // 076: aload 7
      // 078: ldc "smart_lt"
      // 07a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 07d: pop
      // 07e: aload 7
      // 080: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 083: astore 9
      // 085: bipush 0
      // 086: invokestatic java/lang/String.valueOf (I)Ljava/lang/String;
      // 089: astore 7
      // 08b: aload 7
      // 08d: astore 6
      // 08f: getstatic com/uyumao/e.a Landroid/content/Context;
      // 092: invokestatic com/uyumao/n.c (Landroid/content/Context;)Z
      // 095: ifeq 0bc
      // 098: invokestatic com/uyumao/m.a ()Lcom/uyumao/m;
      // 09b: getfield com/uyumao/m.b Landroid/content/SharedPreferences;
      // 09e: aload 9
      // 0a0: aload 7
      // 0a2: invokeinterface android/content/SharedPreferences.getString (Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; 3
      // 0a7: astore 6
      // 0a9: goto 0bc
      // 0ac: astore 6
      // 0ae: aload 6
      // 0b0: athrow
      // 0b1: astore 6
      // 0b3: aload 6
      // 0b5: invokevirtual java/lang/Throwable.printStackTrace ()V
      // 0b8: aload 7
      // 0ba: astore 6
      // 0bc: aload 6
      // 0be: invokestatic java/lang/Integer.parseInt (Ljava/lang/String;)I
      // 0c1: istore 1
      // 0c2: goto 0c9
      // 0c5: astore 6
      // 0c7: bipush 0
      // 0c8: istore 1
      // 0c9: aload 8
      // 0cb: invokevirtual com/uyumao/o.a ()J
      // 0ce: iload 1
      // 0cf: i2l
      // 0d0: lcmp
      // 0d1: ifge 0d5
      // 0d4: return
      // 0d5: aload 8
      // 0d7: ldc "smart_"
      // 0d9: invokevirtual com/uyumao/o.a (Ljava/lang/String;)Z
      // 0dc: ifne 0e0
      // 0df: return
      // 0e0: getstatic com/uyumao/e.a Landroid/content/Context;
      // 0e3: astore 10
      // 0e5: aload 10
      // 0e7: invokestatic com/umeng/commonsdk/utils/UMUtils.getAppkey (Landroid/content/Context;)Ljava/lang/String;
      // 0ea: astore 9
      // 0ec: new org/json/JSONObject
      // 0ef: astore 6
      // 0f1: aload 6
      // 0f3: invokespecial org/json/JSONObject.<init> ()V
      // 0f6: aload 6
      // 0f8: ldc "zid"
      // 0fa: aload 10
      // 0fc: invokestatic com/umeng/commonsdk/utils/UMUtils.getZid (Landroid/content/Context;)Ljava/lang/String;
      // 0ff: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 102: pop
      // 103: aload 6
      // 105: ldc "imei"
      // 107: aload 10
      // 109: invokestatic com/umeng/commonsdk/statistics/common/DeviceConfig.getImeiNew (Landroid/content/Context;)Ljava/lang/String;
      // 10c: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 10f: pop
      // 110: aload 6
      // 112: ldc "oaid"
      // 114: aload 10
      // 116: invokestatic com/umeng/commonsdk/statistics/common/DeviceConfig.getOaid (Landroid/content/Context;)Ljava/lang/String;
      // 119: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 11c: pop
      // 11d: aload 6
      // 11f: ldc "idfa"
      // 121: aload 10
      // 123: invokestatic com/umeng/commonsdk/statistics/common/DeviceConfig.getIdfa (Landroid/content/Context;)Ljava/lang/String;
      // 126: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 129: pop
      // 12a: aload 6
      // 12c: ldc "umid"
      // 12e: aload 10
      // 130: invokestatic com/umeng/commonsdk/utils/UMUtils.getUMId (Landroid/content/Context;)Ljava/lang/String;
      // 133: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 136: pop
      // 137: aload 6
      // 139: ldc "android_id"
      // 13b: aload 10
      // 13d: invokestatic com/umeng/commonsdk/statistics/common/DeviceConfig.getAndroidId (Landroid/content/Context;)Ljava/lang/String;
      // 140: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 143: pop
      // 144: aload 6
      // 146: ldc "sdk_v"
      // 148: ldc "1.1.4"
      // 14a: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 14d: pop
      // 14e: aload 6
      // 150: ldc "os_v"
      // 152: getstatic android/os/Build$VERSION.RELEASE Ljava/lang/String;
      // 155: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 158: pop
      // 159: aload 6
      // 15b: ldc "lvl"
      // 15d: getstatic android/os/Build$VERSION.SDK_INT I
      // 160: invokevirtual org/json/JSONObject.put (Ljava/lang/String;I)Lorg/json/JSONObject;
      // 163: pop
      // 164: aload 10
      // 166: invokestatic com/umeng/commonsdk/utils/UMUtils.getNetworkAccessMode (Landroid/content/Context;)[Ljava/lang/String;
      // 169: astore 7
      // 16b: aload 7
      // 16d: bipush 0
      // 16e: aaload
      // 16f: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 172: ifeq 17b
      // 175: aload 7
      // 177: bipush 0
      // 178: ldc "Unknown"
      // 17a: aastore
      // 17b: aload 6
      // 17d: ldc "net"
      // 17f: aload 7
      // 181: bipush 0
      // 182: aaload
      // 183: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 186: pop
      // 187: aload 6
      // 189: ldc "brand"
      // 18b: invokestatic com/uyumao/n.b ()Ljava/lang/String;
      // 18e: invokevirtual org/json/JSONObject.put (Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
      // 191: pop
      // 192: aload 8
      // 194: getfield com/uyumao/o.c Lcom/uyumao/o$a;
      // 197: ldc "smart_ts"
      // 199: lconst_0
      // 19a: invokevirtual com/uyumao/o$a.a (Ljava/lang/String;J)J
      // 19d: lstore 4
      // 19f: lload 4
      // 1a1: lconst_0
      // 1a2: lcmp
      // 1a3: ifle 1b0
      // 1a6: aload 6
      // 1a8: ldc "last"
      // 1aa: lload 4
      // 1ac: invokevirtual org/json/JSONObject.put (Ljava/lang/String;J)Lorg/json/JSONObject;
      // 1af: pop
      // 1b0: aload 6
      // 1b2: ldc "https://ccs.umeng.com/ra"
      // 1b4: aload 9
      // 1b6: bipush 0
      // 1b7: invokestatic com/uyumao/e.a (Lorg/json/JSONObject;Ljava/lang/String;Ljava/lang/String;Z)Lorg/json/JSONObject;
      // 1ba: astore 6
      // 1bc: goto 1c4
      // 1bf: astore 6
      // 1c1: aconst_null
      // 1c2: astore 6
      // 1c4: aload 6
      // 1c6: ifnonnull 1d2
      // 1c9: aload 8
      // 1cb: ldc2_w 7200
      // 1ce: invokevirtual com/uyumao/o.a (J)V
      // 1d1: return
      // 1d2: aload 6
      // 1d4: ldc "data"
      // 1d6: invokevirtual org/json/JSONObject.optJSONObject (Ljava/lang/String;)Lorg/json/JSONObject;
      // 1d9: astore 11
      // 1db: aload 11
      // 1dd: ifnonnull 1e9
      // 1e0: aload 8
      // 1e2: ldc2_w 7200
      // 1e5: invokevirtual com/uyumao/o.a (J)V
      // 1e8: return
      // 1e9: aload 11
      // 1eb: ldc "aa"
      // 1ed: invokevirtual org/json/JSONObject.optJSONObject (Ljava/lang/String;)Lorg/json/JSONObject;
      // 1f0: astore 7
      // 1f2: aload 7
      // 1f4: astore 6
      // 1f6: aload 7
      // 1f8: ifnonnull 205
      // 1fb: new org/json/JSONObject
      // 1fe: astore 6
      // 200: aload 6
      // 202: invokespecial org/json/JSONObject.<init> ()V
      // 205: aload 6
      // 207: ldc "launch"
      // 209: bipush 5
      // 20a: invokevirtual org/json/JSONObject.optInt (Ljava/lang/String;I)I
      // 20d: istore 1
      // 20e: aload 8
      // 210: getfield com/uyumao/o.c Lcom/uyumao/o$a;
      // 213: astore 7
      // 215: new java/lang/StringBuilder
      // 218: astore 12
      // 21a: aload 12
      // 21c: invokespecial java/lang/StringBuilder.<init> ()V
      // 21f: aload 12
      // 221: aload 7
      // 223: getfield com/uyumao/o$a.a Ljava/lang/String;
      // 226: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 229: pop
      // 22a: aload 12
      // 22c: ldc "smart_lt"
      // 22e: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 231: pop
      // 232: aload 7
      // 234: aload 12
      // 236: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 239: iload 1
      // 23a: invokestatic java/lang/String.valueOf (I)Ljava/lang/String;
      // 23d: invokevirtual com/uyumao/o$a.a (Ljava/lang/String;Ljava/lang/String;)V
      // 240: aload 8
      // 242: invokevirtual com/uyumao/o.a ()J
      // 245: iload 1
      // 246: i2l
      // 247: lcmp
      // 248: ifge 24c
      // 24b: return
      // 24c: aload 8
      // 24e: aload 11
      // 250: ldc "ttl"
      // 252: ldc2_w 86400
      // 255: invokevirtual org/json/JSONObject.optLong (Ljava/lang/String;J)J
      // 258: invokevirtual com/uyumao/o.a (J)V
      // 25b: aload 11
      // 25d: ldc "id"
      // 25f: ldc2_w -1
      // 262: invokevirtual org/json/JSONObject.optLong (Ljava/lang/String;J)J
      // 265: lstore 4
      // 267: lload 4
      // 269: lconst_0
      // 26a: lcmp
      // 26b: ifgt 26f
      // 26e: return
      // 26f: aload 6
      // 271: ldc "batch"
      // 273: sipush 300
      // 276: invokevirtual org/json/JSONObject.optInt (Ljava/lang/String;I)I
      // 279: bipush 100
      // 27b: invokestatic java/lang/Math.max (II)I
      // 27e: istore 1
      // 27f: aload 6
      // 281: ldc "action"
      // 283: bipush 1
      // 284: invokevirtual org/json/JSONObject.optInt (Ljava/lang/String;I)I
      // 287: istore 3
      // 288: aload 6
      // 28a: ldc "delay"
      // 28c: invokevirtual org/json/JSONObject.optInt (Ljava/lang/String;)I
      // 28f: istore 2
      // 290: iload 3
      // 291: bipush 1
      // 292: if_icmpeq 29b
      // 295: iload 3
      // 296: bipush 2
      // 297: if_icmpeq 29b
      // 29a: return
      // 29b: new com/uyumao/q$a
      // 29e: astore 6
      // 2a0: aload 6
      // 2a2: aload 0
      // 2a3: aload 10
      // 2a5: iload 3
      // 2a6: iload 1
      // 2a7: aload 9
      // 2a9: lload 4
      // 2ab: invokespecial com/uyumao/q$a.<init> (Lcom/uyumao/q;Landroid/content/Context;IILjava/lang/String;J)V
      // 2ae: aload 6
      // 2b0: iload 2
      // 2b1: i2l
      // 2b2: getstatic java/util/concurrent/TimeUnit.SECONDS Ljava/util/concurrent/TimeUnit;
      // 2b5: invokestatic com/uyumao/s.a (Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)V
      // 2b8: return
      // 2b9: astore 6
      // 2bb: goto 2b8
      // 2be: astore 7
      // 2c0: goto 11d
      // 2c3: astore 7
      // 2c5: goto 12a
      // try (6 -> 15): 18 null
      // try (15 -> 17): 18 null
      // try (19 -> 21): 18 null
      // try (64 -> 73): 77 java/lang/Exception
      // try (64 -> 73): 74 null
      // try (82 -> 85): 86 java/lang/Exception
      // try (101 -> 110): 327 null
      // try (110 -> 116): 327 null
      // try (116 -> 122): 329 null
      // try (122 -> 128): 329 null
      // try (128 -> 134): 331 null
      // try (134 -> 140): 327 null
      // try (140 -> 151): 327 null
      // try (151 -> 156): 327 null
      // try (156 -> 169): 327 null
      // try (173 -> 180): 327 null
      // try (180 -> 191): 327 null
      // try (195 -> 200): 327 null
      // try (200 -> 206): 207 java/lang/Exception
      // try (200 -> 206): 327 null
      // try (212 -> 215): 327 null
      // try (216 -> 220): 327 null
      // try (222 -> 225): 327 null
      // try (226 -> 230): 327 null
      // try (234 -> 238): 327 null
      // try (238 -> 246): 327 null
      // try (246 -> 271): 327 null
      // try (272 -> 283): 327 null
      // try (288 -> 304): 327 null
      // try (311 -> 326): 327 null
   }
}
