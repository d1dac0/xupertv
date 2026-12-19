package com.uyumao;

import android.content.Context;

public final class a implements Runnable {
   public final Context a;

   public a(Context var1) {
      this.a = var1;
   }

   @Override
   public void run() {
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
      // 01: getfield com/uyumao/a.a Landroid/content/Context;
      // 04: astore 1
      // 05: getstatic com/uyumao/j.a Landroid/content/Context;
      // 08: ifnonnull 16
      // 0b: aload 1
      // 0c: ifnull 16
      // 0f: aload 1
      // 10: invokevirtual android/content/Context.getApplicationContext ()Landroid/content/Context;
      // 13: putstatic com/uyumao/j.a Landroid/content/Context;
      // 16: getstatic com/uyumao/j$a.a Lcom/uyumao/j;
      // 19: invokevirtual com/uyumao/j.a ()Lcom/uyumao/i;
      // 1c: astore 1
      // 1d: aload 0
      // 1e: getfield com/uyumao/a.a Landroid/content/Context;
      // 21: aload 1
      // 22: aconst_null
      // 23: invokestatic com/uyumao/c.a (Landroid/content/Context;Lcom/uyumao/i;Lorg/json/JSONArray;)Lorg/json/JSONObject;
      // 26: astore 1
      // 27: aload 0
      // 28: getfield com/uyumao/a.a Landroid/content/Context;
      // 2b: aload 1
      // 2c: bipush 0
      // 2d: invokestatic com/uyumao/c.a (Landroid/content/Context;Lorg/json/JSONObject;Z)V
      // 30: return
      // 31: astore 1
      // 32: goto 30
      // try (0 -> 5): 25 null
      // try (7 -> 10): 25 null
      // try (10 -> 24): 25 null
   }
}
