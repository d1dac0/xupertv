package com.vod.ui.activity;

import android.content.Intent;
import ne.k;
import ne.l;
import ne.u;

final class VodDetailsActivity$j$a extends l implements me.l {
   final u a;
   final u b;
   final u c;
   final String d;

   VodDetailsActivity$j$a(u var1, u var2, u var3, String var4) {
      super(1);
      this.a = var1;
      this.b = var2;
      this.c = var3;
      this.d = var4;
   }

   public final Intent a(Intent var1) {
      k.f(var1, "intent");
      var1.putExtra("extra_parent_column_id", ((Number)this.a.a).intValue());
      var1.putExtra("extra_column_code", (String)this.b.a);
      var1.putExtra("extra_category_type", (String)this.c.a);
      var1.putExtra("extra_play_entrance", "detail");
      var1 = var1.putExtra("extra_category_selected_alias", this.d);
      k.e(var1, "intent.putExtra(VodCateg…RY_SELECTED_ALIAS, genre)");
      return var1;
   }

   @Override
   public final Object f(Object var1) {
      return this.a((Intent)var1);
   }
}
