package com.main.ui.activity;

import android.content.Intent;
import ne.k;
import ne.l;

final class HomeActivity$c$f extends l implements me.l {
   public static final HomeActivity$c$f a = new HomeActivity$c$f();

   HomeActivity$c$f() {
      super(1);
   }

   public final Intent a(Intent var1) {
      k.f(var1, "intent");
      var1 = var1.putExtra("SELECTED_POSITION", 1);
      k.e(var1, "intent.putExtra(com.mine…erCenterActivity.TYPE, 1)");
      return var1;
   }

   public Object f(Object var1) {
      return this.a((android.content.Intent)var1);
   }
}
