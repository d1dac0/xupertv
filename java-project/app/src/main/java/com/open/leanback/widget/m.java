package com.open.leanback.widget;

class m {
   private int a = 0;
   public final m$a b;
   public final m$a c;
   private m$a d;
   private m$a e;

   m() {
      m$a var2 = new m$a("vertical");
      this.b = var2;
      m$a var1 = new m$a("horizontal");
      this.c = var1;
      this.d = var1;
      this.e = var2;
   }

   public final m$a a() {
      return this.d;
   }

   public final void b() {
      this.a().s();
   }

   public final m$a c() {
      return this.e;
   }

   public final void d(int var1) {
      this.a = var1;
      if (var1 == 0) {
         this.d = this.c;
         this.e = this.b;
      } else {
         this.d = this.b;
         this.e = this.c;
      }
   }

   @Override
   public String toString() {
      StringBuffer var1 = new StringBuffer();
      var1.append("horizontal=");
      var1.append(this.c.toString());
      var1.append("; vertical=");
      var1.append(this.b.toString());
      return var1.toString();
   }
}
