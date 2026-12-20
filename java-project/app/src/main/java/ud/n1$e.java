package ud;

import android.content.Context;
import android.view.KeyEvent;
import com.module.diagnostics.PlaybackErrorReporter;
import com.vod.R$string;
import xa.x0;

public final class n1$e implements x0.a {
   final n1 a;

   n1$e(n1 var1) {
      this.a = var1;
   }

   @Override
   public void a(int var1, KeyEvent var2) {
      ne.k.f(var2, "event");
   }

   @Override
   public void b(boolean var1, boolean var2, String var3) {
      ne.k.f(var3, "errCode");
      PlaybackErrorReporter.record("vod-player-stability", var1 ? 1 : 0, var2 ? 1 : 0, var3, null);
      if (!var2) {
         ed.d var5 = n1.Ua(this.a);
         ed.d var9 = var5;
         if (var5 == null) {
            ne.k.r("mVideoView");
            var9 = null;
         }

         var2 = var9.r();
         boolean var4 = true;
         if (var2 ^ true) {
            if (!var1) {
               if (dd.b.a.f() == 2) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               if (n1.Ka(this.a) == null) {
                  n1 var10 = this.a;
                  Context var14 = this.a.J6();
                  ne.k.c(var14);
                  n1.rb(var10, new db.w0(var14, var1));
               }

               db.w0 var11 = n1.Ka(this.a);
               if (var11 == null || var11.isShowing()) {
                  var4 = false;
               }

               if (var4) {
                  db.w0 var12 = n1.Ka(this.a);
                  if (var12 != null) {
                     var12.show();
                  }
               }
            } else {
               Context var6 = this.a.J6();
               if (var6 != null) {
                  xa.l1 var13 = xa.l1.a;
                  String var15 = var6.getString(R$string.nd_stable_connect);
                  ne.k.e(var15, "it.getString(R.string.nd_stable_connect)");
                  var13.e(var6, var15, 1, 17);
               }
            }
         }
      }
   }
}
