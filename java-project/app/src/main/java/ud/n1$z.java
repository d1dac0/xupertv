package ud;

import android.widget.TextView;
import com.module.view.MFInfoBar;
import com.vod.R$id;

public final class n1$z implements Runnable {
   final n1 a;
   final ne.s b;

   n1$z(n1 var1, ne.s var2) {
      this.a = var1;
      this.b = var2;
   }

   @Override
   public void run() {
      TextView var7 = (TextView)this.a.ua(R$id.mTvSubtitle);
      if ((MFInfoBar)this.a.ua(R$id.mInfoBar) != null && var7 != null && n1.Ta(this.a) != null) {
         int var1 = this.b.a;
         if (var1 == -1) {
            ed.d var6 = n1.Ua(this.a);
            ed.d var5 = var6;
            if (var6 == null) {
               ne.k.r("mVideoView");
               var5 = null;
            }

            var1 = (int)var5.getCurrentProgress();
         }

         long var3 = n1.Ta(this.a).t(var7, var1);
         this.b.a = -1;
         boolean var2 = false;
         boolean var8 = var2;
         if (0L <= var3) {
            var8 = var2;
            if (var3 < 20L) {
               var8 = true;
            }
         }

         if (var8) {
            var3 = 20L;
         }

         if (var3 >= 0L) {
            n1.Ta(this.a).o(var3, this);
         }
      }
   }
}
