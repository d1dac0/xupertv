package ud;

import android.content.Context;
import com.module.view.MFInfoBar;
import com.vod.R$id;
import com.vod.R$string;
import xa.p1;

final class n1$k extends ne.l implements me.l {
   final n1 a;

   n1$k(n1 var1) {
      super(1);
      this.a = var1;
   }

   public final void a(Context var1) {
      ne.k.f(var1, "$this$runOnUiThread");
      n1.ib(this.a, true);
      p1.h(this.a.J6(), var1.getString(R$string.vod_play_no_source_available, new Object[]{xa.w.a.G()}));
      ((MFInfoBar)this.a.ua(R$id.mInfoBar)).setStatus(-2);
   }

   public Object f(Object var1) {
      a((Context)var1);
      return null;
   }
}
