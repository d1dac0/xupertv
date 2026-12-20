package com.vod.ui.activity;

import com.open.leanback.widget.VerticalGridView;
import com.vod.R$id;
import ne.l;

final class VodCategoryActivity$h extends l implements me.l {
   final VodCategoryActivity a;

   VodCategoryActivity$h(VodCategoryActivity var1) {
      super(1);
      this.a = var1;
   }

   public final void a(int var1) {
      ((VerticalGridView)this.a.C6(R$id.mGridCategory)).setSelectedPosition(var1);
      VodCategoryActivity.K6(this.a, var1);
   }

   @Override
   public /* bridge */ Object f(Object var1) {
      this.a(((Integer)var1).intValue());
      return be.x.a;
   }
}
