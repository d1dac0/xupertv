package com.vod.ui.activity;

import com.request.result.ActiveResult;
import com.request.result.LoginResult;
import com.vod.R$id;
import com.vod.view.VodDetailBottomScrollView;
import com.vod.view.VodPlayerWindow;
import nd.n;
import ne.k;
import za.f;

public final class VodDetailsActivity$b implements f.a {
   final VodDetailsActivity a;

   VodDetailsActivity$b(VodDetailsActivity var1) {
      this.a = var1;
   }

   @Override
   public void a(boolean var1, String var2, ActiveResult var3, LoginResult var4, String var5, String var6) {
      k.f(var2, "errorCode");
      k.f(var5, "uri");
      k.f(var6, "accountType");
      if (var1) {
         if (rb.a.g(this.a.F) && rb.a.g(this.a.G)) {
            if (k.a(this.a.G, "1")) {
               VodPlayerWindow var25 = (VodPlayerWindow)this.a.s6(R$id.mPlayerWindow);
               k.e(var25, "mPlayerWindow");
               VodDetailsActivity var14 = this.a;
               String var23 = var14.F;
               int var7 = var14.H;
               var5 = var14.G;
               String var10 = var14.I;
               int var8 = ((VodDetailBottomScrollView)var14.s6(R$id.mScrollView)).getPlayIndex();
               VodDetailsActivity var12 = this.a;
               var1 = var12.K;
               boolean var9 = var12.L;
               String var11 = var12.M;
               String var19 = var12.N;
               var2 = var19;
               if (var19 == null) {
                  var2 = "";
               }

               var25.g(var23, var7, var5, var10, var8, var1, var9, var11, var2, var12.m0, 0, 0);
            } else {
               VodDetailsActivity.E6(this.a);
            }

            n var20 = (n)this.a.r5();
            VodDetailsActivity var16 = this.a;
            var20.m(var16.F, var16.G, "0");
            VodDetailsActivity var17 = this.a;
            if (var17.K) {
               ((n)var17.r5()).Z2(this.a.F, "10");
            } else {
               n var21 = (n)var17.r5();
               VodDetailsActivity var18 = this.a;
               var21.P1(var18.G, var18.F, 0, 10);
            }
         }
      } else {
         VodDetailsActivity var22 = this.a;
         if (var22.Z) {
            var22.U5(var2, false, var5, "", "", "", "");
         }
      }
   }
}
