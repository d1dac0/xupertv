package ud;

import android.content.Context;
import com.module.view.MFInfoBar;
import com.request.result.TotalMovieListItem;
import com.vod.R$id;
import com.vod.R$string;
import xa.p1;

final class n1$n$a extends ne.l implements me.l {
   final ne.u a;
   final n1 b;

   n1$n$a(ne.u var1, n1 var2) {
      super(1);
      this.a = var1;
      this.b = var2;
   }

   public final void a(Context var1) {
      ne.k.f(var1, "$this$runOnUiThread");
      Object var2 = this.a.a;
      if (var2 != null) {
         ne.k.c(var2);
         if (((TotalMovieListItem)var2).getMovieList() == null) {
            n1.ib(this.b, false);
            ((MFInfoBar)this.b.ua(R$id.mInfoBar)).setStatus(9);
            n1.Fb(this.b);
            return;
         }
      }

      n1.ib(this.b, true);
      p1.h(this.b.J6(), var1.getString(R$string.vod_play_no_source_available, new Object[]{xa.w.a.G()}));
      ((MFInfoBar)this.b.ua(R$id.mInfoBar)).setStatus(-2);
   }

   public Object f(Object var1) {
      a((Context)var1);
      return null;
   }
}
