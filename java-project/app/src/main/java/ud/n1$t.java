package ud;

import android.widget.TextView;
import com.vod.R$color;
import com.vod.R$id;

final class n1$t extends ne.l implements me.l {
   final n1 a;

   n1$t(n1 var1) {
      super(1);
      this.a = var1;
   }

   public final void a(Integer var1) {
      n1 var3 = this.a;
      int var2 = R$id.mTvSubtitle;
      TextView var10 = (TextView)var3.ua(var2);
      if (var10 != null) {
         var10.setShadowLayer(1.0F, 2.0F, 2.0F, -16777216);
      }

      if (var1 != null && var1 == 1) {
         TextView var8 = (TextView)this.a.ua(var2);
         if (var8 != null) {
            var8.setBackgroundColor(this.a.M8().getResources().getColor(R$color.color_00ffffff));
         }

         TextView var9 = (TextView)this.a.ua(var2);
         if (var9 != null) {
            var9.setTextColor(this.a.M8().getResources().getColor(R$color.color_ffaa00));
         }
      } else if (var1 != null && var1 == 3) {
         TextView var6 = (TextView)this.a.ua(var2);
         if (var6 != null) {
            var6.setBackgroundColor(this.a.M8().getResources().getColor(R$color.black));
         }

         TextView var7 = (TextView)this.a.ua(var2);
         if (var7 != null) {
            var7.setTextColor(this.a.M8().getResources().getColor(R$color.color_ffffff));
         }
      } else if (var1 != null && var1 == 2) {
         TextView var4 = (TextView)this.a.ua(var2);
         if (var4 != null) {
            var4.setBackgroundColor(this.a.M8().getResources().getColor(R$color.color_00ffffff));
         }

         TextView var5 = (TextView)this.a.ua(var2);
         if (var5 != null) {
            var5.setTextColor(this.a.M8().getResources().getColor(R$color.color_ffffff));
         }
      }
   }

   public Object f(Object var1) {
      a((Integer)var1);
      return null;
   }
}
