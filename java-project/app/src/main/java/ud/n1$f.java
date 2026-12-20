package ud;

import com.module.view.MFInfoBar;
import com.module.view.MFInfoBar$c;
import com.vod.R$id;

public final class n1$f implements MFInfoBar$c {
   final n1 a;

   n1$f(n1 var1) {
      this.a = var1;
   }

   @Override
   public void a() {
      n1.Ta(this.a).g();
      ((MFInfoBar)this.a.ua(R$id.mInfoBar)).setStatus(6);
   }

   @Override
   public void b() {
      n1.Ta(this.a).g();
      ((MFInfoBar)this.a.ua(R$id.mInfoBar)).setStatus(7);
   }

   @Override
   public void c(int var1) {
      ed.d var8 = n1.Ua(this.a);
      Object var9 = null;
      ed.d var7 = var8;
      if (var8 == null) {
         ne.k.r("mVideoView");
         var7 = null;
      }

      long var5 = var1;
      ed.d var10 = n1.Ua(this.a);
      var8 = var10;
      if (var10 == null) {
         ne.k.r("mVideoView");
         var8 = null;
      }

      long var3;
      if (var5 >= var8.getDuration()) {
         var3 = var5 - 3000;
      } else {
         var3 = var5;
      }

      var7.w(var3);
      var8 = n1.Ua(this.a);
      var7 = var8;
      if (var8 == null) {
         ne.k.r("mVideoView");
         var7 = null;
      }

      if (!var7.r()) {
         var8 = n1.Ua(this.a);
         var7 = var8;
         if (var8 == null) {
            ne.k.r("mVideoView");
            var7 = null;
         }

         var7.v();
         n1 var14 = this.a;
         int var2 = R$id.mInfoBar;
         ((MFInfoBar)var14.ua(var2)).setStatus(3);
         if (n1.db(this.a)) {
            ((MFInfoBar)this.a.ua(var2)).X();
            n1.zb(this.a, false);
         }
      }

      n1 var19 = this.a;
      var7 = n1.Ua(var19);
      if (var7 == null) {
         ne.k.r("mVideoView");
         var7 = (ed.d)var9;
      }

      int var11 = var1;
      if (var5 >= var7.getDuration()) {
         var11 = var1 - 3000;
      }

      n1.Gb(var19, var11);
   }
}
