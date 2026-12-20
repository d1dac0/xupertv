package com.vod.ui.activity;

import com.vod.R$id;
import com.vod.view.VodPlayerWindow;
import ne.l;

final class VodDetailsActivity$d extends l implements me.l {
   final VodDetailsActivity a;

   VodDetailsActivity$d(VodDetailsActivity var1) {
      super(1);
      this.a = var1;
   }

   public final void a(String var1) {
      if (!this.a.isFinishing()) {
         VodPlayerWindow var10 = (VodPlayerWindow)this.a.s6(R$id.mPlayerWindow);
         VodDetailsActivity var13 = this.a;
         String var8 = var13.F;
         int var2 = var13.H;
         String var7 = var13.G;
         String var9 = var13.I;
         int var3 = VodDetailsActivity.A6(var13);
         VodDetailsActivity var11 = this.a;
         boolean var5 = var11.K;
         boolean var4 = var11.L;
         String var12 = var11.M;
         String var6 = var11.N;
         var1 = var6;
         if (var6 == null) {
            var1 = "";
         }

         var10.g(var8, var2, var7, var9, var3, var5, var4, var12, var1, var11.m0, VodDetailsActivity.D6(var11), VodDetailsActivity.C6(this.a));
      }
   }

   @Override
   public final Object f(Object var1) {
      this.a((String)var1);
      return be.x.a;
   }
}
