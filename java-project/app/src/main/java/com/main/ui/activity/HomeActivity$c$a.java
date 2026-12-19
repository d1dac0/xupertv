package com.main.ui.activity;

import android.content.Intent;
import ne.k;
import ne.l;

final class HomeActivity$c$a extends l implements me.l {
   public static final HomeActivity$c$a a = new HomeActivity$c$a();

   HomeActivity$c$a() {
      super(1);
   }

   public final Intent a(Intent var1) {
      k.f(var1, "intent");
      var1 = var1.putExtra("vod_type", "");
      k.e(var1, "intent.putExtra(VodSearc…ctivity.KEY_VOD_TYPE, \"\")");
      return var1;
   }

   public Object f(Object var1) {
      return this.a((android.content.Intent)var1);
   }
}
