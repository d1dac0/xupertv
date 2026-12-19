package com.open.leanback.widget;

public abstract class d$a {
   int a = -1;
   int b = -1;
   int c = 0;
   float d = 50.0F;
   boolean e = false;
   private boolean f;

   public final int a() {
      return this.c;
   }

   public final float b() {
      return this.d;
   }

   public final int c() {
      return this.a;
   }

   public boolean d() {
      return this.f;
   }

   public final void e(int var1) {
      this.c = var1;
   }

   public final void f(float var1) {
      if ((var1 < 0.0F || var1 > 100.0F) && var1 != -1.0F) {
         throw new IllegalArgumentException();
      }

      this.d = var1;
   }

   public final void g(boolean var1) {
      this.e = var1;
   }

   public final void h(int var1) {
      this.a = var1;
   }
}
