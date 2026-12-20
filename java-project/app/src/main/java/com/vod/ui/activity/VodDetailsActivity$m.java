package com.vod.ui.activity;

import com.vod.R$id;
import com.vod.view.VodDetailMenuPanel;
import io.reactivex.disposables.Disposable;
import ne.k;
import ne.l;

final class VodDetailsActivity$m extends l implements me.l {
   final VodDetailsActivity a;

   VodDetailsActivity$m(VodDetailsActivity var1) {
      super(1);
      this.a = var1;
   }

   public final void a(Boolean var1) {
      Disposable var2 = VodDetailsActivity.B6(this.a);
      if (var2 != null) {
         var2.dispose();
      }

      VodDetailMenuPanel var3 = (VodDetailMenuPanel)this.a.s6(R$id.mLayoutButtons);
      k.e(var1, "it");
      var3.setDownloadSelectState(var1);
   }

   @Override
   public final Object f(Object var1) {
      this.a((Boolean)var1);
      return be.x.a;
   }
}
