package com.vod.ui.activity;

import com.request.result.ChildColumn;
import ne.l;

final class VodCategoryActivity$j extends l implements me.l {
   final VodCategoryActivity a;

   VodCategoryActivity$j(VodCategoryActivity var1) {
      super(1);
      this.a = var1;
   }

   public final void a(ChildColumn var1) {
      VodCategoryActivity.L6(this.a, var1.getId());
   }

   @Override
   public /* bridge */ Object f(Object var1) {
      this.a((ChildColumn)var1);
      return be.x.a;
   }
}
