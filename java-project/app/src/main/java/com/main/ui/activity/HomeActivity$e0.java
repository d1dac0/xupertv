package com.main.ui.activity;

import androidx.fragment.app.o;
import ha.t0;
import mc.i;
import ne.k;

public final class HomeActivity$e0 implements ha.t0.a {
   final HomeActivity a;

   HomeActivity$e0(HomeActivity var1) {
      this.a = var1;
   }

   @Override
   public void a(t0 var1) {
      k.f(var1, "dialog");
      va.a var3 = (va.a)i.e(va.a.class);
      if (var3 != null) {
         o var2 = this.a.d4();
         k.e(var2, "supportFragmentManager");
         var3.b(var2, false, "", HomeActivity$e0$a.a);
      }
   }

   @Override
   public void b(t0 var1) {
      k.f(var1, "dialog");
   }
}
