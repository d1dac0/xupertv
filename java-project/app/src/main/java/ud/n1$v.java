package ud;

import android.widget.TextView;
import com.vod.R$id;

final class n1$v extends ne.l implements me.l {
   final n1 a;

   n1$v(n1 var1) {
      super(1);
      this.a = var1;
   }

   public final void a(Integer var1) {
      if (var1 != null && var1 == 2) {
         TextView var5 = (TextView)this.a.ua(R$id.mTvSubtitle);
         if (var5 != null) {
            byte var7;
            if (n1.Ia(this.a)) {
               var7 = 66;
            } else {
               var7 = 48;
            }

            var5.setTextSize(0, zd.b.g(var7));
         }
      } else if (var1 != null && var1 == 3) {
         TextView var4 = (TextView)this.a.ua(R$id.mTvSubtitle);
         if (var4 != null) {
            byte var6;
            if (n1.Ia(this.a)) {
               var6 = 40;
            } else {
               var6 = 26;
            }

            var4.setTextSize(0, zd.b.g(var6));
         }
      } else {
         TextView var3 = (TextView)this.a.ua(R$id.mTvSubtitle);
         if (var3 != null) {
            byte var2;
            if (n1.Ia(this.a)) {
               var2 = 50;
            } else {
               var2 = 34;
            }

            var3.setTextSize(0, zd.b.g(var2));
         }
      }
   }

   public Object f(Object var1) {
      a((Integer)var1);
      return null;
   }
}
