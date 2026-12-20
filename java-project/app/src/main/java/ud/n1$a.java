package ud;

import com.module.bean.Link;
import com.titan.ranger.bean.Program;

final class n1$a extends ne.l implements me.l {
   final n1 a;
   final Program b;

   n1$a(n1 var1, Program var2) {
      super(1);
      this.a = var1;
      this.b = var2;
   }

   public final void a(Link var1) {
      if (this.a.J6() != null && !this.a.t7()) {
         if (var1 != null && var1.getRecordTime() > 0) {
            xa.b1 var2 = xa.b1.a;
            androidx.fragment.app.o var3 = this.a.N8();
            ne.k.e(var3, "requireFragmentManager()");
            var2.f(var3, var1.getRecordTime(), new n1$a$a(this.a, var1, this.b));
         } else {
            n1.sb(this.a, 0);
            this.b.setStart(n1.Oa(this.a));
            n1.eb(this.a, this.b);
         }
      }
   }

   public Object f(Object var1) {
      a((Link)var1);
      return null;
   }
}
