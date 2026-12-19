package com.open.leanback.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import java.util.ArrayList;

public class NonOverlappingLinearLayout extends LinearLayout {
   boolean a = false;
   boolean b;
   final ArrayList c = new ArrayList();

   public NonOverlappingLinearLayout(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public NonOverlappingLinearLayout(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
   }

   public void focusableViewAvailable(View var1) {
      if (this.b) {
         int var2;
         label26: {
            for (View var3 = var1; var3 != this && var3 != null; var3 = (View)var3.getParent()) {
               if (var3.getParent() == this) {
                  var2 = this.indexOfChild(var3);
                  break label26;
               }
            }

            var2 = -1;
         }

         if (var2 != -1) {
            ((ArrayList)this.c.get(var2)).add(var1);
         }
      } else {
         super.focusableViewAvailable(var1);
      }
   }

   public boolean hasOverlappingRendering() {
      return false;
   }

   protected void onLayout(boolean param1, int param2, int param3, int param4, int param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IndexOutOfBoundsException: Index 0 out of bounds for length 0
      //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
      //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
      //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
      //   at java.base/java.util.Objects.checkIndex(Objects.java:385)
      //   at java.base/java.util.ArrayList.remove(ArrayList.java:551)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.removeExceptionInstructionsEx(FinallyProcessor.java:1058)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.insertSemaphore(FinallyProcessor.java:351)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:98)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:185)
      //
      // Bytecode:
      // 000: bipush 0
      // 001: istore 7
      // 003: bipush 0
      // 004: istore 6
      // 006: aload 0
      // 007: getfield com/open/leanback/widget/NonOverlappingLinearLayout.a Z
      // 00a: ifeq 022
      // 00d: aload 0
      // 00e: invokevirtual android/widget/LinearLayout.getOrientation ()I
      // 011: ifne 022
      // 014: aload 0
      // 015: invokevirtual android/view/View.getLayoutDirection ()I
      // 018: bipush 1
      // 019: if_icmpne 022
      // 01c: bipush 1
      // 01d: istore 8
      // 01f: goto 025
      // 022: bipush 0
      // 023: istore 8
      // 025: aload 0
      // 026: iload 8
      // 028: putfield com/open/leanback/widget/NonOverlappingLinearLayout.b Z
      // 02b: iload 8
      // 02d: ifeq 07d
      // 030: aload 0
      // 031: getfield com/open/leanback/widget/NonOverlappingLinearLayout.c Ljava/util/ArrayList;
      // 034: invokevirtual java/util/ArrayList.size ()I
      // 037: aload 0
      // 038: invokevirtual android/view/ViewGroup.getChildCount ()I
      // 03b: if_icmple 054
      // 03e: aload 0
      // 03f: getfield com/open/leanback/widget/NonOverlappingLinearLayout.c Ljava/util/ArrayList;
      // 042: astore 9
      // 044: aload 9
      // 046: aload 9
      // 048: invokevirtual java/util/ArrayList.size ()I
      // 04b: bipush 1
      // 04c: isub
      // 04d: invokevirtual java/util/ArrayList.remove (I)Ljava/lang/Object;
      // 050: pop
      // 051: goto 030
      // 054: aload 0
      // 055: getfield com/open/leanback/widget/NonOverlappingLinearLayout.c Ljava/util/ArrayList;
      // 058: invokevirtual java/util/ArrayList.size ()I
      // 05b: aload 0
      // 05c: invokevirtual android/view/ViewGroup.getChildCount ()I
      // 05f: if_icmpge 07d
      // 062: aload 0
      // 063: getfield com/open/leanback/widget/NonOverlappingLinearLayout.c Ljava/util/ArrayList;
      // 066: astore 9
      // 068: new java/util/ArrayList
      // 06b: astore 10
      // 06d: aload 10
      // 06f: invokespecial java/util/ArrayList.<init> ()V
      // 072: aload 9
      // 074: aload 10
      // 076: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
      // 079: pop
      // 07a: goto 054
      // 07d: aload 0
      // 07e: iload 1
      // 07f: iload 2
      // 080: iload 3
      // 081: iload 4
      // 083: iload 5
      // 085: invokespecial android/widget/LinearLayout.onLayout (ZIIII)V
      // 088: aload 0
      // 089: getfield com/open/leanback/widget/NonOverlappingLinearLayout.b Z
      // 08c: ifeq 0d2
      // 08f: bipush 0
      // 090: istore 2
      // 091: iload 2
      // 092: aload 0
      // 093: getfield com/open/leanback/widget/NonOverlappingLinearLayout.c Ljava/util/ArrayList;
      // 096: invokevirtual java/util/ArrayList.size ()I
      // 099: if_icmpge 0d2
      // 09c: bipush 0
      // 09d: istore 3
      // 09e: iload 3
      // 09f: aload 0
      // 0a0: getfield com/open/leanback/widget/NonOverlappingLinearLayout.c Ljava/util/ArrayList;
      // 0a3: iload 2
      // 0a4: invokevirtual java/util/ArrayList.get (I)Ljava/lang/Object;
      // 0a7: checkcast java/util/ArrayList
      // 0aa: invokevirtual java/util/ArrayList.size ()I
      // 0ad: if_icmpge 0cc
      // 0b0: aload 0
      // 0b1: aload 0
      // 0b2: getfield com/open/leanback/widget/NonOverlappingLinearLayout.c Ljava/util/ArrayList;
      // 0b5: iload 2
      // 0b6: invokevirtual java/util/ArrayList.get (I)Ljava/lang/Object;
      // 0b9: checkcast java/util/ArrayList
      // 0bc: iload 3
      // 0bd: invokevirtual java/util/ArrayList.get (I)Ljava/lang/Object;
      // 0c0: checkcast android/view/View
      // 0c3: invokespecial android/widget/LinearLayout.focusableViewAvailable (Landroid/view/View;)V
      // 0c6: iinc 3 1
      // 0c9: goto 09e
      // 0cc: iinc 2 1
      // 0cf: goto 091
      // 0d2: aload 0
      // 0d3: getfield com/open/leanback/widget/NonOverlappingLinearLayout.b Z
      // 0d6: ifeq 100
      // 0d9: aload 0
      // 0da: bipush 0
      // 0db: putfield com/open/leanback/widget/NonOverlappingLinearLayout.b Z
      // 0de: iload 6
      // 0e0: istore 2
      // 0e1: iload 2
      // 0e2: aload 0
      // 0e3: getfield com/open/leanback/widget/NonOverlappingLinearLayout.c Ljava/util/ArrayList;
      // 0e6: invokevirtual java/util/ArrayList.size ()I
      // 0e9: if_icmpge 100
      // 0ec: aload 0
      // 0ed: getfield com/open/leanback/widget/NonOverlappingLinearLayout.c Ljava/util/ArrayList;
      // 0f0: iload 2
      // 0f1: invokevirtual java/util/ArrayList.get (I)Ljava/lang/Object;
      // 0f4: checkcast java/util/ArrayList
      // 0f7: invokevirtual java/util/ArrayList.clear ()V
      // 0fa: iinc 2 1
      // 0fd: goto 0e1
      // 100: return
      // 101: astore 9
      // 103: aload 0
      // 104: getfield com/open/leanback/widget/NonOverlappingLinearLayout.b Z
      // 107: ifeq 131
      // 10a: aload 0
      // 10b: bipush 0
      // 10c: putfield com/open/leanback/widget/NonOverlappingLinearLayout.b Z
      // 10f: iload 7
      // 111: istore 2
      // 112: iload 2
      // 113: aload 0
      // 114: getfield com/open/leanback/widget/NonOverlappingLinearLayout.c Ljava/util/ArrayList;
      // 117: invokevirtual java/util/ArrayList.size ()I
      // 11a: if_icmpge 131
      // 11d: aload 0
      // 11e: getfield com/open/leanback/widget/NonOverlappingLinearLayout.c Ljava/util/ArrayList;
      // 121: iload 2
      // 122: invokevirtual java/util/ArrayList.get (I)Ljava/lang/Object;
      // 125: checkcast java/util/ArrayList
      // 128: invokevirtual java/util/ArrayList.clear ()V
      // 12b: iinc 2 1
      // 12e: goto 112
      // 131: goto 137
      // 134: aload 9
      // 136: athrow
      // 137: goto 134
      // try (4 -> 14): 122 null
      // try (19 -> 22): 122 null
      // try (24 -> 40): 122 null
      // try (41 -> 58): 122 null
      // try (59 -> 69): 122 null
      // try (71 -> 76): 122 null
      // try (78 -> 96): 122 null
   }

   public void setFocusableViewAvailableFixEnabled(boolean var1) {
      this.a = var1;
   }
}
