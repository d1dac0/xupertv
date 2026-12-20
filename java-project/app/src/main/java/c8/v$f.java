package c8;

import java.util.ArrayList;

final class v$f extends ne.l implements me.l {
   public static final v$f a = new v$f();

   v$f() {
      super(1);
   }

   public final ArrayList a(String var1) {
      ne.k.f(var1, "it");
      StringBuilder var2 = new StringBuilder();
      String var3 = var1.substring(0, 4);
      ne.k.e(var3, "this as java.lang.String…ing(startIndex, endIndex)");
      var2.append(var3);
      var2.append('-');
      var3 = var1.substring(4, 6);
      ne.k.e(var3, "this as java.lang.String…ing(startIndex, endIndex)");
      var2.append(var3);
      var2.append('-');
      var3 = var1.substring(6, 8);
      ne.k.e(var3, "this as java.lang.String…ing(startIndex, endIndex)");
      var2.append(var3);
      String var4 = var2.toString();
      return v.l(v.a, var4, var1);
   }

   @Override
   public /* bridge */ Object f(Object var1) {
      return this.a((String)var1);
   }
}
