package com.vod.ui.activity;

import com.vod.R$id;
import com.vod.view.VodDetailLeftPanel;
import com.vod.view.VodPlayerWindow;
import nd.n;
import ne.k;
import ne.l;

final class VodDetailsActivity$i extends l implements me.l {
   final VodDetailsActivity a;

   VodDetailsActivity$i(VodDetailsActivity var1) {
      super(1);
      this.a = var1;
   }

   public final void a(String var1) {
      k.f(var1, "it");
      VodDetailsActivity var3 = this.a;
      var3.F = var1;
      ((VodDetailLeftPanel)var3.s6(R$id.llMeun)).setContentId(var1);
      VodDetailsActivity var4 = this.a;
      int var2 = R$id.mPlayerWindow;
      VodPlayerWindow var5 = (VodPlayerWindow)var4.s6(var2);
      if (var5 != null) {
         var5.n();
      }

      VodDetailsActivity.E6(this.a);
      ((VodPlayerWindow)this.a.s6(var2)).m();
      n var6 = (n)this.a.r5();
      var3 = this.a;
      var6.m(var3.F, var3.G, "0");
   }

   @Override
   public final Object f(Object var1) {
      this.a((String)var1);
      return be.x.a;
   }
}
