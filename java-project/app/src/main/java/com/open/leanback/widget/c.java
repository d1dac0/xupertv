package com.open.leanback.widget;

class c {
   private int a = 0;
   public final c$a b;
   public final c$a c;
   private c$a d;
   private c$a e;

   c() {
      c$a var1 = new c$a(1);
      this.b = var1;
      c$a var2 = new c$a(0);
      this.c = var2;
      this.d = var2;
      this.e = var1;
   }

   public final c$a a() {
      return this.d;
   }

   public final void b(int var1) {
      this.a = var1;
      if (var1 == 0) {
         this.d = this.c;
         this.e = this.b;
      } else {
         this.d = this.b;
         this.e = this.c;
      }
   }
}
