package com.main.ui.activity;

import android.view.View;

// $VF: synthetic class
public final class b implements Runnable {
   public final HomeActivity a;
   public final View b;

   public b(HomeActivity var1, View var2) {
      this.a = var1;
      this.b = var2;
   }

   @Override
   public final void run() {
      HomeActivity$j.a(this.a, this.b);
   }
}
