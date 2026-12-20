package com.vod.ui.activity;

import com.request.result.ChildColumn;
import ne.k;
import ne.l;

final class VodCategoryActivity$i extends l implements me.l {
   public static final VodCategoryActivity$i a = new VodCategoryActivity$i();

   VodCategoryActivity$i() {
      super(1);
   }

   public final Boolean a(ChildColumn var1) {
      k.f(var1, "it");
      String var4 = var1.getName();
      boolean var3 = true;
      boolean var2 = var3;
      if (!ue.k.j("Todos", var4, true)) {
         if (k.a("All", var1.getAlias())) {
            var2 = var3;
         } else {
            var2 = false;
         }
      }

      return var2;
   }

   @Override
   public /* bridge */ Object f(Object var1) {
      return this.a((ChildColumn)var1);
   }
}
