package ud;

import com.module.view.MFInfoBar;
import com.vod.R$id;

final class n1$a0 extends ne.l implements me.l {
   final kd.h1 a;
   final n1 b;

   n1$a0(kd.h1 var1, n1 var2) {
      super(1);
      this.a = var1;
      this.b = var2;
   }

   public final void a(int var1) {
      if (this.a.s() != var1) {
         td.d var2 = n1.Ma(this.b);
         if (var2 != null) {
            var2.o9();
         }

         ((MFInfoBar)this.b.ua(R$id.mInfoBar)).setStatus(0);
         n1 var3 = this.b;
         n1.Hb(var3, n1.Na(var3), var1);
      }
   }

   public Object f(Object var1) {
      a(((Integer)var1).intValue());
      return null;
   }
}
