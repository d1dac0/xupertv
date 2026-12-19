package com.uyumao;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import java.util.HashMap;

public class g {
   public static HandlerThread a;
   public static Handler b;
   public static HashMap<Integer, g$a> c;

   public static void a(Context param0, int param1, int param2, g$a param3, Object param4, long param5) {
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
      // 00: aload 0
      // 01: ifnull 9f
      // 04: aload 3
      // 05: ifnonnull 0b
      // 08: goto 9f
      // 0b: getstatic com/uyumao/g.c Ljava/util/HashMap;
      // 0e: ifnonnull 1b
      // 11: new java/util/HashMap
      // 14: dup
      // 15: invokespecial java/util/HashMap.<init> ()V
      // 18: putstatic com/uyumao/g.c Ljava/util/HashMap;
      // 1b: iload 2
      // 1c: bipush 100
      // 1e: idiv
      // 1f: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 22: astore 0
      // 23: getstatic com/uyumao/g.c Ljava/util/HashMap;
      // 26: aload 0
      // 27: invokevirtual java/util/HashMap.containsKey (Ljava/lang/Object;)Z
      // 2a: ifne 36
      // 2d: getstatic com/uyumao/g.c Ljava/util/HashMap;
      // 30: aload 0
      // 31: aload 3
      // 32: invokevirtual java/util/HashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 35: pop
      // 36: getstatic com/uyumao/g.a Landroid/os/HandlerThread;
      // 39: ifnull 42
      // 3c: getstatic com/uyumao/g.b Landroid/os/Handler;
      // 3f: ifnonnull 78
      // 42: ldc com/uyumao/g
      // 44: monitorenter
      // 45: getstatic com/uyumao/g.a Landroid/os/HandlerThread;
      // 48: ifnonnull 75
      // 4b: new android/os/HandlerThread
      // 4e: astore 0
      // 4f: aload 0
      // 50: ldc "yumao_ccg"
      // 52: invokespecial android/os/HandlerThread.<init> (Ljava/lang/String;)V
      // 55: aload 0
      // 56: putstatic com/uyumao/g.a Landroid/os/HandlerThread;
      // 59: aload 0
      // 5a: invokevirtual java/lang/Thread.start ()V
      // 5d: getstatic com/uyumao/g.b Landroid/os/Handler;
      // 60: ifnonnull 75
      // 63: new com/uyumao/f
      // 66: astore 0
      // 67: aload 0
      // 68: getstatic com/uyumao/g.a Landroid/os/HandlerThread;
      // 6b: invokevirtual android/os/HandlerThread.getLooper ()Landroid/os/Looper;
      // 6e: invokespecial com/uyumao/f.<init> (Landroid/os/Looper;)V
      // 71: aload 0
      // 72: putstatic com/uyumao/g.b Landroid/os/Handler;
      // 75: ldc com/uyumao/g
      // 77: monitorexit
      // 78: getstatic com/uyumao/g.b Landroid/os/Handler;
      // 7b: astore 0
      // 7c: aload 0
      // 7d: ifnull 9f
      // 80: aload 0
      // 81: invokevirtual android/os/Handler.obtainMessage ()Landroid/os/Message;
      // 84: astore 0
      // 85: aload 0
      // 86: iload 1
      // 87: putfield android/os/Message.what I
      // 8a: aload 0
      // 8b: iload 2
      // 8c: putfield android/os/Message.arg1 I
      // 8f: aload 0
      // 90: aload 4
      // 92: putfield android/os/Message.obj Ljava/lang/Object;
      // 95: getstatic com/uyumao/g.b Landroid/os/Handler;
      // 98: aload 0
      // 99: lload 5
      // 9b: invokevirtual android/os/Handler.sendMessageDelayed (Landroid/os/Message;J)Z
      // 9e: pop
      // 9f: return
      // a0: astore 0
      // a1: goto 75
      // a4: astore 0
      // a5: goto 9f
      // try (31 -> 52): 76 null
      // try (54 -> 56): 78 null
      // try (58 -> 75): 78 null
   }

   public static void a(Context var0, int var1, g$a var2, Object var3) {
      a(var0, 256, var1, var2, var3, 0L);
   }
}
