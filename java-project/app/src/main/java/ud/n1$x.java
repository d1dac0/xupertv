package ud;

import com.module.view.MFInfoBar;
import com.titan.ranger.bean.Program;
import com.vod.R$id;
import com.zhy.autolayout.AutoFrameLayout;

public final class n1$x implements eb.a {
   final n1 a;
   final Program b;

   n1$x(n1 var1, Program var2) {
      this.a = var1;
      this.b = var2;
   }

   @Override
   public void a() {
      ed.d var3 = n1.Ua(this.a);
      ed.d var2 = var3;
      if (var3 == null) {
         ne.k.r("mVideoView");
         var2 = null;
      }

      var2.setVisibility(0);
      eb.g var4 = n1.za(this.a);
      if (var4 != null) {
         AutoFrameLayout var7 = (AutoFrameLayout)this.a.ua(R$id.mFlRoot);
         if (var7 != null) {
            var7.removeView(var4);
         }
      }

      n1.jb(this.a, null);
      if (n1.Ia(this.a)) {
         n1 var5 = this.a;
         int var1 = R$id.mInfoBar;
         if (!((MFInfoBar)var5.ua(var1)).m0()) {
            ((MFInfoBar)this.a.ua(var1)).A0();
         }
      }

      if (n1.bb(this.a) && n1.Wa(this.a) != null) {
         n1.wb(this.a, false);
         n1 var6 = this.a;
         Program var8 = n1.Wa(var6);
         ne.k.c(var8);
         n1.Fd(var6, var8, false, false, 6, null);
      } else {
         n1.Fd(this.a, this.b, false, false, 6, null);
      }
   }
}
