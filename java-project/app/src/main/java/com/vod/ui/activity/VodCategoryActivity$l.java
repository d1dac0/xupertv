package com.vod.ui.activity;

import android.content.Intent;
import ne.k;
import ne.l;

final class VodCategoryActivity$l extends l implements me.l {
   public static final VodCategoryActivity$l a = new VodCategoryActivity$l();

   VodCategoryActivity$l() {
      super(1);
   }

   public final Intent a(Intent var1) {
      k.f(var1, "it");
      var1 = var1.putExtra("vod_type", "");
      k.e(var1, "it.putExtra(VodSearchActivity.KEY_VOD_TYPE, \"\")");
      return var1;
   }

   @Override
   public /* bridge */ Object f(Object var1) {
      return this.a((Intent)var1);
   }
}
