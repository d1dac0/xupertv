package com.vod.ui.activity;

import com.vod.R$id;
import com.vod.view.VodPlayerWindow;
import me.p;
import ne.l;

final class VodDetailsActivity$k extends l implements p {
   final VodDetailsActivity a;

   VodDetailsActivity$k(VodDetailsActivity var1) {
      super(2);
      this.a = var1;
   }

   public final void a(int var1, boolean var2) {
      if (var2) {
         ((VodPlayerWindow)this.a.s6(R$id.mPlayerWindow)).l(var1);
      } else {
         ((VodPlayerWindow)this.a.s6(R$id.mPlayerWindow)).o();
      }
   }

   @Override
   public final Object h(Object var1, Object var2) {
      this.a(((Number)var1).intValue(), (Boolean)var2);
      return be.x.a;
   }
}
