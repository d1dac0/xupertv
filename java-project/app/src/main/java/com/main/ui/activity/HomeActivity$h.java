package com.main.ui.activity;

import android.view.KeyEvent;
import ne.k;
import z0.h;

public final class HomeActivity$h implements xa.x0.a {
   final HomeActivity a;

   HomeActivity$h(HomeActivity var1) {
      this.a = var1;
   }

   @Override
   public void a(int var1, KeyEvent var2) {
      k.f(var2, "event");
   }

   @Override
   public void b(boolean var1, boolean var2, String var3) {
      k.f(var3, "errCode");
      h.q.a().t();
   }
}
