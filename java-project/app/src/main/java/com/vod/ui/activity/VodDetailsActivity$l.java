package com.vod.ui.activity;

import android.content.Intent;
import com.request.result.AssetData;
import ne.k;
import ne.l;

final class VodDetailsActivity$l extends l implements me.l {
   final String a;
   final VodDetailsActivity b;

   VodDetailsActivity$l(String var1, VodDetailsActivity var2) {
      super(1);
      this.a = var1;
      this.b = var2;
   }

   public final Intent a(Intent var1) {
      k.f(var1, "intent");
      var1.putExtra("extra_has_detail", false);
      var1.putExtra("cast_type", this.a);
      AssetData var2 = VodDetailsActivity.y6(this.b);
      k.c(var2);
      var1.putExtra("extra_imdb", var2.getKeyWords());
      var2 = VodDetailsActivity.y6(this.b);
      k.c(var2);
      var1.putExtra("extra_content_id", var2.getContentId());
      var1 = var1.putExtra("extra_type", this.b.G);
      k.e(var1, "intent.putExtra(ActorDet…tivity.EXTRA_TYPE, mType)");
      return var1;
   }

   @Override
   public final Object f(Object var1) {
      return this.a((Intent)var1);
   }
}
