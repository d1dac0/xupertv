package com.main.ui.activity;

import com.download.activity.DownloadActivity;
import ne.k;
import ne.l;
import xa.m1;
import xa.y;

final class HomeActivity$c$g extends l implements me.l {
   final HomeActivity a;

   HomeActivity$c$g(HomeActivity var1) {
      super(1);
      this.a = var1;
   }

   public final void a(Boolean var1) {
      k.e(var1, "it");
      if (var1) {
         m1.a.o(3);
         y.a.b(this.a.S4(), DownloadActivity.class);
      }
   }

   public Object f(Object var1) {
      this.a((Boolean)var1);
      return be.x.a;
   }
}
