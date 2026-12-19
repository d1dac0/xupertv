package com.main.ui.activity;

import androidx.viewpager2.widget.ViewPager2;
import com.main.R$id;
import com.open.leanback.widget.VerticalGridView;
import u8.h;
import x9.x;

public final class HomeActivity$p implements x9.x.a {
   final HomeActivity a;

   HomeActivity$p(HomeActivity var1) {
      this.a = var1;
   }

   @Override
   public void a(int var1) {
      h var3 = HomeActivity.A6(this.a);
      boolean var2;
      if (var3 != null && var3.c(var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      if (var2 && ((ViewPager2)this.a.t6(R$id.mViewPager)).getCurrentItem() == var1) {
         x var5 = HomeActivity.C6(this.a);
         if (var5 != null) {
            var5.m(true);
         }

         HomeActivity.w6(this.a, true);
         var3 = HomeActivity.A6(this.a);
         if (var3 != null) {
            var3.e(var1);
         }
      } else {
         x var4 = HomeActivity.C6(this.a);
         if (var4 != null) {
            var4.m(false);
         }

         HomeActivity.w6(this.a, false);
         ((VerticalGridView)this.a.t6(R$id.mGridTab)).requestFocus();
      }

      if (var1 == 0 && ((ViewPager2)this.a.t6(R$id.mViewPager)).getCurrentItem() == var1) {
         HomeActivity.z6(this.a).xa(true);
      } else {
         ((ViewPager2)this.a.t6(R$id.mViewPager)).setCurrentItem(var1);
      }
   }

   @Override
   public void b(int var1, boolean var2) {
      if (var2) {
         ((ViewPager2)this.a.t6(R$id.mViewPager)).setCurrentItem(var1);
      }
   }
}
