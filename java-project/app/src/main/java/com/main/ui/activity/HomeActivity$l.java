package com.main.ui.activity;

import com.main.R$id;
import com.open.leanback.widget.VerticalGridView;
import ne.l;
import x9.x;

final class HomeActivity$l extends l implements me.a {
   final HomeActivity a;

   HomeActivity$l(HomeActivity var1) {
      super(0);
      this.a = var1;
   }

   public final void a() {
      x var2 = HomeActivity.C6(this.a);
      if (var2 != null) {
         var2.m(false);
      }

      HomeActivity.w6(this.a, false);
      HomeActivity var3 = this.a;
      int var1 = R$id.mGridTab;
      ((VerticalGridView)var3.t6(var1)).requestFocus();
      ((VerticalGridView)this.a.t6(var1)).setSelectedPositionSmooth(HomeActivity.B6(this.a));
   }

   public Object invoke() {
      this.a();
      return be.x.a;
   }
}
