package com.open.leanback.widget;

public class m$a {
   private int a;
   private int b;
   private int c;
   private int d;
   private int e = 2;
   private int f = 3;
   private int g = 0;
   private float h = 50.0F;
   private int i;
   private int j;
   private int k;
   private boolean l;
   private String m;

   public m$a(String var1) {
      this.s();
      this.m = var1;
   }

   public final void A(float var1) {
      if ((var1 < 0.0F || var1 > 100.0F) && var1 != -1.0F) {
         throw new IllegalArgumentException();
      }

      this.h = var1;
   }

   public final void B(int var1, int var2, int var3, int var4) {
      this.b = var1;
      this.a = var2;
      var2 = this.c();
      var1 = this.a();
      boolean var5 = this.p();
      boolean var6 = this.o();
      if (!var5) {
         if (!this.l ? (this.f & 1) == 0 : (this.f & 2) == 0) {
            this.d = this.b(var3, var1);
         } else {
            this.d = this.b - this.j;
         }
      }

      if (!var6) {
         if (!this.l ? (this.f & 2) == 0 : (this.f & 1) == 0) {
            this.c = this.b(var4, var1);
         } else {
            this.c = this.a - this.j - var2;
         }
      }

      if (!var6 && !var5) {
         if (!this.l) {
            var2 = this.f;
            if ((var2 & 1) != 0) {
               if (this.r()) {
                  this.d = Math.min(this.d, this.b(var4, var1));
               } else {
                  this.c = Math.max(this.d, this.c);
               }
            } else if ((var2 & 2) != 0) {
               if (this.q()) {
                  this.c = Math.max(this.c, this.b(var3, var1));
               } else {
                  this.d = Math.min(this.d, this.c);
               }
            }
         } else {
            var2 = this.f;
            if ((var2 & 1) != 0) {
               if (this.r()) {
                  this.c = Math.max(this.c, this.b(var3, var1));
               } else {
                  this.d = Math.min(this.d, this.c);
               }
            } else if ((var2 & 2) != 0) {
               if (this.q()) {
                  this.d = Math.min(this.d, this.b(var4, var1));
               } else {
                  this.c = Math.max(this.d, this.c);
               }
            }
         }
      }
   }

   final int a() {
      int var2;
      if (!this.l) {
         int var3 = this.g;
         if (var3 < 0) {
            var3 += this.i;
         }

         float var1 = this.h;
         var2 = var3;
         if (var1 != -1.0F) {
            var2 = var3 + (int)(this.i * var1 / 100.0F);
         }
      } else {
         var2 = this.g;
         int var6;
         if (var2 >= 0) {
            var6 = this.i - var2;
         } else {
            var6 = -var2;
         }

         float var4 = this.h;
         var2 = var6;
         if (var4 != -1.0F) {
            var2 = var6 - (int)(this.i * var4 / 100.0F);
         }
      }

      return var2;
   }

   final int b(int var1, int var2) {
      return var1 - var2;
   }

   public final int c() {
      return this.i - this.j - this.k;
   }

   public final int d() {
      return this.c;
   }

   public final int e() {
      return this.d;
   }

   public final int f() {
      return this.k;
   }

   public final int g() {
      return this.j;
   }

   public final int h(int var1) {
      int var2 = this.i();
      int var3 = this.a();
      boolean var6 = this.p();
      boolean var7 = this.o();
      if (!var6) {
         int var5 = this.j;
         if (!this.l ? (this.f & 1) != 0 : (this.f & 2) != 0) {
            int var4 = this.b;
            if (var1 - var4 <= var3 - var5) {
               var2 = var4 - var5;
               var1 = var2;
               if (!var7) {
                  var3 = this.c;
                  var1 = var2;
                  if (var2 > var3) {
                     var1 = var3;
                  }
               }

               return var1;
            }
         }
      }

      if (!var7) {
         int var14 = this.k;
         if (!this.l ? (this.f & 2) != 0 : (this.f & 1) != 0) {
            int var15 = this.a;
            if (var15 - var1 <= var2 - var3 - var14) {
               var3 = var15 - (var2 - var14);
               var1 = var3;
               if (!var6) {
                  var2 = this.d;
                  var1 = var3;
                  if (var3 < var2) {
                     var1 = var2;
                  }
               }

               return var1;
            }
         }
      }

      return this.b(var1, var3);
   }

   public final int i() {
      return this.i;
   }

   public final int j() {
      return this.f;
   }

   public final int k() {
      return this.g;
   }

   public final float l() {
      return this.h;
   }

   public final void m() {
      this.a = Integer.MAX_VALUE;
      this.c = Integer.MAX_VALUE;
   }

   public final void n() {
      this.b = Integer.MIN_VALUE;
      this.d = Integer.MIN_VALUE;
   }

   public final boolean o() {
      boolean var1;
      if (this.a == Integer.MAX_VALUE) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public final boolean p() {
      boolean var1;
      if (this.b == Integer.MIN_VALUE) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   final boolean q() {
      boolean var1;
      if ((this.e & 2) != 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   final boolean r() {
      int var1 = this.e;
      boolean var2 = true;
      if ((var1 & 1) == 0) {
         var2 = false;
      }

      return var2;
   }

   void s() {
      this.b = Integer.MIN_VALUE;
      this.a = Integer.MAX_VALUE;
   }

   public final void t(int var1, int var2) {
      this.j = var1;
      this.k = var2;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(" min:");
      var1.append(this.b);
      var1.append(" ");
      var1.append(this.d);
      var1.append(" max:");
      var1.append(this.a);
      var1.append(" ");
      var1.append(this.c);
      return var1.toString();
   }

   final void u(boolean var1) {
      int var2;
      if (var1) {
         var2 = this.e | 2;
      } else {
         var2 = this.e & -3;
      }

      this.e = var2;
   }

   final void v(boolean var1) {
      int var2;
      if (var1) {
         var2 = this.e | 1;
      } else {
         var2 = this.e & -2;
      }

      this.e = var2;
   }

   public final void w(boolean var1) {
      this.l = var1;
   }

   public final void x(int var1) {
      this.i = var1;
   }

   public final void y(int var1) {
      this.f = var1;
   }

   public final void z(int var1) {
      this.g = var1;
   }
}
