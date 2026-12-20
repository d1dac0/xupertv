package ud;

import android.content.Context;
import java.util.List;

final class n1$l extends ne.l implements me.l {
   final n1 a;
   final ne.u b;

   n1$l(n1 var1, ne.u var2) {
      super(1);
      this.a = var1;
      this.b = var2;
   }

   public final Boolean a(List var1) {
      ne.k.f(var1, "it");
      if (var1.isEmpty()) {
         Context var2 = this.a.J6();
         if (var2 != null) {
            bf.a.a(var2, new n1$l$a(this.b, this.a));
         }

         n1.ob(this.a, false);
         n1.qb(this.a, true);
         n1.pb(this.a, true);
      }

      return var1.isEmpty() ^ true;
   }

   public Object f(Object var1) {
      return a((List)var1);
   }
}
