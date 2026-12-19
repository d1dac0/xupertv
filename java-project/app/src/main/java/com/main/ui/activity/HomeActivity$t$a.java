package com.main.ui.activity;

import android.content.Intent;
import ne.k;
import ne.l;

final class HomeActivity$t$a extends l implements me.l {
   public static final HomeActivity$t$a a = new HomeActivity$t$a();

   HomeActivity$t$a() {
      super(1);
   }

   public final Intent a(Intent var1) {
      k.f(var1, "it");
      var1 = var1.putExtra("SELECTED_POSITION", 0);
      k.e(var1, "it.putExtra(UserCenterActivity.TYPE,0)");
      return var1;
   }

   public Object f(Object var1) {
      return this.a((android.content.Intent)var1);
   }
}
