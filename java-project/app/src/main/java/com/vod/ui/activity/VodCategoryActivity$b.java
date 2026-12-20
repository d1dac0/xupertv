package com.vod.ui.activity;

import be.x;
import kd.v1;
import ne.k;
import ne.l;

final class VodCategoryActivity$b extends l implements me.l {
   final VodCategoryActivity a;

   VodCategoryActivity$b(VodCategoryActivity var1) {
      super(1);
      this.a = var1;
   }

   public final void a(x var1) {
      v1 var2 = VodCategoryActivity.D6(this.a);
      v1 var3 = var2;
      if (var2 == null) {
         k.r("mCategoryAdapter");
         var3 = null;
      }

      var3.u(VodCategoryActivity.E6(this.a));
   }

   @Override
   public /* bridge */ Object f(Object var1) {
      this.a((x)var1);
      return be.x.a;
   }
}
