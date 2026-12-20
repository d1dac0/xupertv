package c8;

import java.util.HashMap;
import java.util.Iterator;

final class v$h extends ne.l implements me.l {
   public static final v$h a = new v$h();

   v$h() {
      super(1);
   }

   public final void a(HashMap var1) {
      synchronized (v.n()) {
         ne.k.e(var1, "it");
         v.p(var1);
         be.x var5 = be.x.a;
      }

      if (!rb.a.e(v.m())) {
         Iterator var6 = v.m().iterator();

         while (var6.hasNext()) {
            ((k)var6.next()).Y0(v.o());
         }
      }
   }

   @Override
   public /* bridge */ Object f(Object var1) {
      this.a((HashMap)var1);
      return be.x.a;
   }
}
