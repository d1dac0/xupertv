package com.module.view;

import android.graphics.Bitmap;
import android.widget.FrameLayout.LayoutParams;
import com.adimage.view.PauseAdView;
import ne.k;
import ne.l;

final class MFInfoBar$l extends l implements me.l {
   final MFInfoBar a;

   MFInfoBar$l(MFInfoBar var1) {
      super(1);
      this.a = var1;
   }

   public final void a(Bitmap var1) {
      LayoutParams var5 = new LayoutParams(-2, -2);
      int var2 = yd.a.d().g();
      int var3 = yd.a.d().f();
      var5.gravity = 85;
      int var4 = var2 / 2;
      PauseAdView var6 = MFInfoBar.B(this.a);
      if (var6 != null) {
         var2 = var6.getMeasuredWidth();
      } else {
         var2 = zd.b.j(600);
      }

      var5.rightMargin = var4 + var2 / 2;
      var3 /= 2;
      var6 = MFInfoBar.B(this.a);
      if (var6 != null) {
         var2 = var6.getMeasuredHeight();
      } else {
         var2 = zd.b.j(700);
      }

      var5.bottomMargin = var3 - var2 / 2;
      var6 = MFInfoBar.B(this.a);
      if (var6 != null) {
         k.e(var1, "it");
         var6.g(var1, var5);
      }
   }
   @Override
   public final Object f(Object var1) {
      this.a((Bitmap) var1);
      return null;
   }
}
