package com.vod.ui.activity;

import android.widget.TextView;
import com.vod.R$color;
import com.vod.R$drawable;
import com.vod.R$id;
import com.vod.view.VodDetailBottomScrollView;
import com.vod.view.VodDetailLeftPanel;
import com.vod.view.VodPlayerWindow;
import ne.l;

final class VodDetailsActivity$g extends l implements me.l {
   final VodDetailsActivity a;

   VodDetailsActivity$g(VodDetailsActivity var1) {
      super(1);
      this.a = var1;
   }

   public final void a(boolean var1) {
      VodDetailLeftPanel var5 = null;
      VodDetailLeftPanel var4 = null;
      if (var1) {
         VodDetailsActivity var3 = this.a;
         int var2 = R$id.llMeun;
         VodDetailLeftPanel var8 = (VodDetailLeftPanel)var3.s6(var2);
         TextView var9;
         if (var8 != null) {
            var9 = (TextView)var8.i(R$id.tvMore);
         } else {
            var9 = null;
         }

         if (var9 != null) {
            var9.setEnabled(false);
         }

         var5 = (VodDetailLeftPanel)this.a.s6(var2);
         TextView var10 = null;
         if (var5 != null) {
            var10 = (TextView)var5.i(R$id.tvMore);
         }

         if (var10 != null) {
            var10.setFocusable(false);
         }

         ((VodPlayerWindow)this.a.s6(R$id.mPlayerWindow)).setBackgroundColor(this.a.getResources().getColor(R$color.color_000000));
      } else {
         VodDetailsActivity var11 = this.a;
         int var6 = R$id.llMeun;
         VodDetailLeftPanel var12 = (VodDetailLeftPanel)var11.s6(var6);
         TextView var13;
         if (var12 != null) {
            var13 = (TextView)var12.i(R$id.tvMore);
         } else {
            var13 = null;
         }

         if (var13 != null) {
            var13.setEnabled(true);
         }

         var4 = (VodDetailLeftPanel)this.a.s6(var6);
         TextView var14 = null;
         if (var4 != null) {
            var14 = (TextView)var4.i(R$id.tvMore);
         }

         if (var14 != null) {
            var14.setFocusable(true);
         }

         ((VodDetailBottomScrollView)this.a.s6(R$id.mScrollView)).scrollTo(0, 0);
         var11 = this.a;
         var6 = R$id.mPlayerWindow;
         ((VodPlayerWindow)var11.s6(var6)).requestFocus();
         ((VodPlayerWindow)this.a.s6(var6)).setBackgroundResource(R$drawable.sel_player_window);
         VodDetailsActivity.I6(this.a);
      }

      VodDetailsActivity.F6(this.a, var1 ^ true);
   }

   @Override
   public final Object f(Object var1) {
      this.a((Boolean)var1);
      return be.x.a;
   }
}
