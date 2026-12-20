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
      if (var1 != null && var1.getRecordTime() > 0) {
         n1.progressController(this.a).showResumeDialog(var1.getRecordTime(), new n1$a$a(this.a, var1, this.b));
      } else {
         n1.progressController(this.a).startFromBeginning(this.b);
      }
   }

   public Object f(Object var1) {
      a((Link)var1);
      return null;
   }
}
