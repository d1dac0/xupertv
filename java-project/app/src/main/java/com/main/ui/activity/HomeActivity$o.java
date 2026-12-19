package com.main.ui.activity;

import android.view.View;
import androidx.viewpager2.widget.ViewPager2;
import com.main.R$id;
import com.module.bean.TabBean;
import com.module.view.AdvertiseLayout;
import com.open.leanback.widget.VerticalGridView;
import ne.k;
import u2.e;
import u8.h;
import xa.l;

public final class HomeActivity$o extends androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback {
   final HomeActivity a;

   HomeActivity$o(HomeActivity var1) {
      this.a = var1;
   }

   @Override
   public void onPageSelected(int var1) {
      StringBuilder var3 = new StringBuilder();
      var3.append("b");
      var3.append(var1);
      e.e(1, var3.toString());
      HomeActivity var6 = this.a;
      int var2 = R$id.mGridTab;
      View var7 = ((VerticalGridView)var6.t6(var2)).getFocusedChild();
      Object var4 = null;
      if (var7 == null) {
         ((VerticalGridView)this.a.t6(var2)).smoothScrollToPosition(var1);
         androidx.recyclerview.widget.RecyclerView.p var8 = ((VerticalGridView)this.a.t6(var2)).getLayoutManager();
         View var9;
         if (var8 != null) {
            var9 = var8.findViewByPosition(HomeActivity.B6(this.a));
         } else {
            var9 = null;
         }

         if (var9 != null) {
            var9.setSelected(false);
         }

         androidx.recyclerview.widget.RecyclerView.p var10 = ((VerticalGridView)this.a.t6(var2)).getLayoutManager();
         View var11;
         if (var10 != null) {
            var11 = var10.findViewByPosition(var1);
         } else {
            var11 = null;
         }

         if (var11 != null) {
            var11.setSelected(true);
         }
      }

      h var5 = HomeActivity.A6(this.a);
      aa.b var12 = (aa.b)var4;
      if (var5 != null) {
         var12 = var5.d(((ViewPager2)this.a.t6(R$id.mViewPager)).getCurrentItem());
      }

      if (!k.a(var12, HomeActivity.z6(this.a))) {
         HomeActivity.z6(this.a).ua();
      }

      HomeActivity.F6(this.a, var1);
      ((AdvertiseLayout)this.a.t6(R$id.adLayout)).setColumnUrl(l.a.b(((TabBean)HomeActivity.D6(this.a).get(var1)).getTitleStr(), this.a.S4()));
   }
}
