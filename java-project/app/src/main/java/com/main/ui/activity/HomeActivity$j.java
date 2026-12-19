package com.main.ui.activity;

import android.view.View;
import ne.k;
import ne.l;

final class HomeActivity$j extends l implements me.l {
   final HomeActivity a;

   HomeActivity$j(HomeActivity var1) {
      super(1);
      this.a = var1;
   }

   public static void a(HomeActivity var0, View var1) {
      e(var0, var1);
   }

   private static final void e(HomeActivity var0, View var1) {
      k.f(var0, "this$0");
      k.f(var1, "$targetView");
      HomeActivity.x6(var0, var1);
   }

   public final void d(View var1) {
      k.f(var1, "targetView");
      var1.post(new b(this.a, var1));
   }

   public Object f(Object var1) {
      this.d((android.view.View)var1);
      return be.x.a;
   }
}
