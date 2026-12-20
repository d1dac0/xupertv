package wd;

import java.util.List;

public final class k$a {
   private List a;
   private int b;

   public k$a(List var1, int var2) {
      super();
      ne.k.f(var1, "list");
      this.a = var1;
      this.b = var2;
   }

   public final List a() {
      return this.a;
   }

   public final int b() {
      return this.b;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      }

      if (!(var1 instanceof k$a)) {
         return false;
      }

      k$a var3 = (k$a)var1;
      return !ne.k.a(this.a, var3.a) ? false : this.b == var3.b;
   }

   @Override
   public int hashCode() {
      return this.a.hashCode() * 31 + this.b;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("PushMsgList(list=");
      var1.append(this.a);
      var1.append(", unReadSize=");
      var1.append(this.b);
      var1.append(')');
      return var1.toString();
   }
}
