package com.vod.ui.activity;

import android.view.View;
import me.p;
import ne.k;
import ne.l;

final class VodDetailsActivity$e extends l implements p {
   final VodDetailsActivity a;

   VodDetailsActivity$e(VodDetailsActivity var1) {
      super(2);
      this.a = var1;
   }

   public final void a(View var1, int var2) {
      k.f(var1, "view");
      if (var2 != 1) {
         if (var2 == 2) {
            VodDetailsActivity.H6(this.a, "cast_type_actor");
         }
      } else {
         VodDetailsActivity.H6(this.a, "cast_type_director");
      }
   }

   @Override
   public final Object h(Object var1, Object var2) {
      this.a((View)var1, ((Number)var2).intValue());
      return be.x.a;
   }
}
