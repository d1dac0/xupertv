package com.main.ui.activity;

import com.main.R$id;
import com.vod.view.NotificationBar;
import ne.k;
import ne.l;

final class HomeActivity$f extends l implements me.l {
   final HomeActivity a;

   HomeActivity$f(HomeActivity var1) {
      super(1);
      this.a = var1;
   }

   public final void a(Integer var1) {
      NotificationBar var2 = (NotificationBar)this.a.t6(R$id.mNotificationBar);
      k.e(var1, "it");
      var2.setMsgNumber(var1);
   }

   public Object f(Object var1) {
      this.a((Integer)var1);
      return be.x.a;
   }
}
