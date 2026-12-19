package com.module.previewseekbar;

import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroup.LayoutParams;
import android.widget.FrameLayout;
import com.module.R$dimen;
import com.module.R$drawable;
import q.k;

public class d implements e$a {
   private FrameLayout a;
   private View b;
   private View c;
   private ViewGroup d;
   private a e;
   private e f;
   private sa.b g;
   private int h;
   private boolean i;
   private boolean j;
   private boolean k;
   private boolean l;
   private boolean m;

   public d(e var1, int var2) {
      this.f = var1;
      var1.b(this);
      this.h = var2;
   }

   private FrameLayout f(ViewGroup var1, int var2) {
      if (var2 != -1 && var1 != null) {
         for (int var3 = 0; var3 < var1.getChildCount(); var3++) {
            View var4 = var1.getChildAt(var3);
            if (var4.getId() == var2 && var4 instanceof FrameLayout) {
               return (FrameLayout)var4;
            }
         }
      }

      return null;
   }

   private void h(FrameLayout var1) {
      View var3 = new View(var1.getContext());
      this.b = var3;
      var3.setBackgroundResource(R$drawable.previewseekbar_morph);
      LayoutParams var4 = new LayoutParams(0, 0);
      int var2 = var1.getResources().getDimensionPixelSize(R$dimen.previewseekbar_indicator_width);
      var4.width = var2;
      var4.height = var2;
      this.d.addView(this.b, var4);
      this.c = new View(var1.getContext());
      android.widget.FrameLayout.LayoutParams var5 = new android.widget.FrameLayout.LayoutParams(-1, -1);
      var1.addView(this.c, var5);
      this.n(this.h);
      var1.requestLayout();
   }

   @Override
   public void a(e var1, int var2) {
      this.j = false;
   }

   @Override
   public void b(e var1, int var2, int var3) {
      this.j = true;
   }

   @Override
   public void c(e var1, int var2) {
      this.j = false;
   }

   @Override
   public void d(e var1, int var2, boolean var3) {
      if (this.k && this.l) {
         this.e.f();
         if (!this.i && var3) {
            this.p();
         }

         sa.b var4 = this.g;
         if (var4 != null) {
            if (this.m) {
               var4.c(var2);
            } else {
               var4.a(var2);
            }
         }
      }

      this.j = false;
   }

   public void e(FrameLayout var1) {
      if (!this.k) {
         this.d = (ViewGroup)var1.getParent();
         this.a = var1;
         this.h(var1);
         this.b.setVisibility(4);
         this.a.setVisibility(4);
         this.c.setVisibility(4);
         if (VERSION.SDK_INT >= 21) {
            this.e = new c(this.d, this.f, this.b, this.a, this.c);
         } else {
            this.e = new b(this.d, this.f, this.b, this.a, this.c);
         }

         this.k = true;
      }
   }

   public void g() {
      if (this.i) {
         this.e.e();
         this.i = false;
      }
   }

   public boolean i() {
      return this.k;
   }

   public boolean j() {
      return this.i;
   }

   public void k(ViewGroup var1, int var2) {
      if (!this.k) {
         this.d = var1;
         FrameLayout var3 = this.f(var1, var2);
         if (var3 != null) {
            this.e(var3);
         }
      }
   }

   public void l(boolean var1) {
      this.l = var1;
   }

   public void m(boolean var1) {
      this.m = var1;
   }

   public void n(int var1) {
      Drawable var2 = q.k.r(this.b.getBackground());
      q.k.n(var2, var1);
      this.b.setBackground(var2);
      this.c.setBackgroundColor(var1);
   }

   public void o(sa.b var1) {
      this.g = var1;
   }

   public void p() {
      if (!this.i && this.k) {
         this.e.g();
         this.i = true;
      }
   }
}
