package com.module.previewseekbar;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroup.MarginLayoutParams;
import android.widget.FrameLayout;

abstract class a {
   View a;
   View b;
   FrameLayout c;
   e d;
   ViewGroup e;

   public a(ViewGroup var1, e var2, View var3, FrameLayout var4, View var5) {
      this.e = var1;
      this.d = var2;
      this.a = var3;
      this.c = var4;
      this.b = var5;
   }

   float a() {
      MarginLayoutParams var5 = (MarginLayoutParams)this.c.getLayoutParams();
      float var4 = this.d(this.d.getProgress());
      float var2 = this.c.getLeft();
      float var1 = this.e.getWidth() - var5.rightMargin - this.c.getWidth();
      float var3 = this.c() + this.d.getThumbOffset();
      var3 = (this.b() - this.d.getThumbOffset() - var3) * var4 + var3 - this.c.getWidth() / 2.0F;
      if (var3 < var2) {
         return var2;
      } else {
         return var3 > var1 ? var1 : var3;
      }
   }

   float b() {
      return this.c() + ((View)this.d).getWidth();
   }

   float c() {
      return ((View)this.d).getX();
   }

   float d(int var1) {
      return (float)var1 / this.d.getMax();
   }

   public abstract void e();

   public abstract void f();

   public abstract void g();
}
