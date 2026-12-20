package com.vod.ui.activity;

import com.vod.R$id;
import com.vod.view.VodPlayerWindow;
import ne.l;

final class VodDetailsActivity$h extends l implements me.a {
   final VodDetailsActivity a;

   VodDetailsActivity$h(VodDetailsActivity var1) {
      super(0);
      this.a = var1;
   }

   public final void a() {
      VodPlayerWindow var1 = (VodPlayerWindow)this.a.s6(R$id.mPlayerWindow);
      if (var1 != null) {
         var1.s();
      }
   }

   @Override
   public final Object invoke() {
      this.a();
      return be.x.a;
   }
}
