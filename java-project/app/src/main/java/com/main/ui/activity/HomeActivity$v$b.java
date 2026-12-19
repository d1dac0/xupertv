package com.main.ui.activity;

import androidx.fragment.app.o;
import ha.t0;
import ha.v;
import mc.i;
import ne.k;

public final class HomeActivity$v$b implements ha.t0.a {
   final HomeActivity a;
   final v b;

   HomeActivity$v$b(HomeActivity var1, v var2) {
      this.a = var1;
      this.b = var2;
   }

   @Override
   public void a(t0 var1) {
      k.f(var1, "dialog");
      v var3 = HomeActivity.y6(this.a);
      if (var3 != null) {
         var3.p9();
      }

      va.a var4 = (va.a)i.e(va.a.class);
      if (var4 != null) {
         o var2 = this.b.R6();
         k.c(var2);
         var4.b(var2, true, "", HomeActivity$v$b$a.a);
      }
   }

   @Override
   public void b(t0 var1) {
      k.f(var1, "dialog");
   }
}
