package com.main.ui.activity;

import android.view.View;
import android.view.ViewGroup;
import com.advertlib.bean.AdInfo;
import ha.d0;

public final class HomeActivity$y implements k.a.e {
   final HomeActivity a;
   final AdInfo b;

   HomeActivity$y(HomeActivity var1, AdInfo var2) {
      this.a = var1;
      this.b = var2;
   }

   @Override
   public void a(View var1, int var2, ViewGroup var3) {
      ne.k.f(var1, "view");
      if (!this.a.isFinishing()) {
         d0 var4 = new d0(this.a.S4(), var1);
         var4.b(this.b);
         var4.show();
      }
   }
}
