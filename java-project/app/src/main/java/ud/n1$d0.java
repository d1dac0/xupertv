package ud;

import com.module.view.MFInfoBar;
import com.titan.ranger.bean.Program;
import com.vod.R$id;

final class n1$d0 extends ne.l implements me.l {
   final n1 a;
   final boolean b;
   final boolean c;
   final Program d;

   n1$d0(n1 var1, boolean var2, boolean var3, Program var4) {
      super(1);
      this.a = var1;
      this.b = var2;
      this.c = var3;
      this.d = var4;
   }

   public final void a(Boolean var1) {
      ne.k.e(var1, "hasCache");
      if (var1) {
         if (n1.Aa(this.a) != null) {
            n1.yb(this.a, true);
         }
      } else {
         n1.yb(this.a, false);
         n1.Cb(this.a, false);
         if (!this.b && !this.c) {
            ((MFInfoBar)this.a.ua(R$id.mInfoBar)).J0();
         }

         if (this.c) {
            ((MFInfoBar)this.a.ua(R$id.mInfoBar)).setStatus(0);
         }

         ed.d var2 = n1.Ua(this.a);
         ed.d var3 = var2;
         if (var2 == null) {
            ne.k.r("mVideoView");
            var3 = null;
         }

         Program var4 = this.d;
         var3.A(var4, var4.getName(), this.d.getBuss());
      }
   }

   public Object f(Object var1) {
      a((Boolean)var1);
      return null;
   }
}
