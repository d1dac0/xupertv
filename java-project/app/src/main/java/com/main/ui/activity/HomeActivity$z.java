package com.main.ui.activity;

import androidx.fragment.app.o;
import mc.i;
import ne.k;
import ne.l;

final class HomeActivity$z extends l implements me.a {
   final HomeActivity a;

   HomeActivity$z(HomeActivity var1) {
      super(0);
      this.a = var1;
   }

   public final void a() {
      va.a var1 = (va.a)i.e(va.a.class);
      if (var1 != null) {
         o var2 = this.a.d4();
         k.e(var2, "supportFragmentManager");
         var1.b(var2, true, "", HomeActivity$z$a.a);
      }
   }

   public Object invoke() {
      this.a();
      return be.x.a;
   }
}
