package com.main.ui.activity;

import com.module.event.ShowErrorMsgEvent;
import ne.k;
import ne.l;

final class HomeActivity$r extends l implements me.l {
   final HomeActivity a;
   final ShowErrorMsgEvent b;

   HomeActivity$r(HomeActivity var1, ShowErrorMsgEvent var2) {
      super(1);
      this.a = var1;
      this.b = var2;
   }

   public final void a(String var1) {
      k.f(var1, "it");
      if (!this.a.isFinishing()) {
         HomeActivity.G6(this.a, this.b);
      }
   }

   public Object f(Object var1) {
      this.a((String)var1);
      return be.x.a;
   }
}
