package com.main.ui.activity;

import android.text.Html;
import android.widget.TextView;
import com.advertlib.bean.AdInfo;
import com.main.R$color;
import com.main.R$id;
import com.module.event.AdLoadCompleteEvent;
import com.module.view.AdvertiseLayout;
import java.util.Arrays;
import l8.s1;
import x8.p;

/**
 * Ad handling for {@link HomeActivity}: the AdvertiseLayout column URL and
 * download-progress overlay, the ad-load refresh, and the ad callbacks.
 *
 * <p>HomeActivity keeps the original public callback methods (they are part of
 * the shipped class API) and delegates their bodies here.</p>
 */
public final class HomeAdController {
   private final HomeActivity activity;

   public HomeAdController(HomeActivity var1) {
      this.activity = var1;
   }

   public final void setColumnUrl(String var1) {
      ((AdvertiseLayout)this.activity.t6(R$id.adLayout)).setColumnUrl(xa.l.a.b(var1, this.activity.S4()));
   }

   public final void showDownloadProgress() {
      int var1 = R$id.adLayout;
      if ((AdvertiseLayout)this.activity.t6(var1) != null) {
         TextView var2 = new TextView(this.activity);
         var2.setTextColor(this.activity.getResources().getColor(R$color.color_main));
         var2.setTextSize(0, zd.b.g(30));
         com.zhy.autolayout.AutoFrameLayout.a var3 = new com.zhy.autolayout.AutoFrameLayout.a(-2, -2);
         var3.gravity = 85;
         var3.rightMargin = zd.b.j(60);
         var3.bottomMargin = zd.b.j(60);
         ((AdvertiseLayout)this.activity.t6(var1)).setTag(var2);
         ((AdvertiseLayout)this.activity.t6(var1)).addView(var2, var3);
      }
   }

   public final void onAdLoadComplete(AdLoadCompleteEvent var1) {
      ne.k.f(var1, "event");
      ((AdvertiseLayout)this.activity.t6(R$id.adLayout)).c();
      ((p)this.activity.r5()).f6();
   }

   public final void updateDownloadProgress(long var1, long var3) {
      AdvertiseLayout var6 = (AdvertiseLayout)this.activity.t6(R$id.adLayout);
      TextView var5 = null;
      Object var9;
      if (var6 != null) {
         var9 = var6.getTag();
      } else {
         var9 = null;
      }

      if (var9 instanceof TextView) {
         var5 = (TextView)var9;
      }

      var1 = 100 * var1 / var3;
      String var7 = this.activity.S4().getString(com.mobile.autoupdate.R$string.download_ing_notify);
      ne.k.e(var7, "context.getString(com.mo…ring.download_ing_notify)");
      ne.x var10 = ne.x.a;
      String var11 = String.format("%s%d%%", Arrays.copyOf(new Object[]{var7, var1}, 2));
      ne.k.e(var11, "format(format, *args)");
      if (var5 != null) {
         var5.setText(Html.fromHtml(var11));
      }
   }

   public final void showFestivalAd(AdInfo var1, boolean var2) {
      ne.k.f(var1, "adInfo");
      if (!var2 || !s1.l1.b()) {
         new k.a(this.activity.S4()).a(com.main.R$layout.dialog_ad_festival, null, new HomeActivity$y(this.activity, var1));
      }
   }

   public final void showAd(AdInfo var1, boolean var2) {
      ne.k.f(var1, "adInfo");
      if (!var2 || !s1.l1.b()) {
         ha.b var3 = new ha.b(this.activity.S4());
         var3.c(var1);
         var3.show();
      }
   }

   public final void onDownloadSuccess(boolean var1) {
      int var2 = R$id.adLayout;
      AdvertiseLayout var3 = (AdvertiseLayout)this.activity.t6(var2);
      Object var5;
      if (var3 != null) {
         var5 = var3.getTag();
      } else {
         var5 = null;
      }

      TextView var6;
      if (var5 instanceof TextView) {
         var6 = (TextView)var5;
      } else {
         var6 = null;
      }

      if (var6 != null) {
         AdvertiseLayout var4 = (AdvertiseLayout)this.activity.t6(var2);
         if (var4 != null) {
            var4.removeView(var6);
         }
      }

      AdvertiseLayout var7 = (AdvertiseLayout)this.activity.t6(var2);
      if (var7 != null) {
         var7.setTag(null);
      }

      u9.c.b(this.activity.S4(), u9.c.d(this.activity.S4(), y9.d.d.b()), var1);
   }

   public final void onDownloadError(Exception var1) {
      int var2 = R$id.adLayout;
      AdvertiseLayout var4 = (AdvertiseLayout)this.activity.t6(var2);
      Object var5;
      if (var4 != null) {
         var5 = var4.getTag();
      } else {
         var5 = null;
      }

      TextView var6;
      if (var5 instanceof TextView) {
         var6 = (TextView)var5;
      } else {
         var6 = null;
      }

      if (var6 != null) {
         AdvertiseLayout var3 = (AdvertiseLayout)this.activity.t6(var2);
         if (var3 != null) {
            var3.removeView(var6);
         }
      }

      AdvertiseLayout var7 = (AdvertiseLayout)this.activity.t6(var2);
      if (var7 != null) {
         var7.setTag(null);
      }
   }
}
