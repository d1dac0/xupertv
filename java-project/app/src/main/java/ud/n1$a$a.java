package ud;

import com.module.bean.Link;
import com.titan.ranger.bean.Program;

final class n1$a$a extends ne.l implements me.l {
   final n1 a;
   final Link b;
   final Program c;

   n1$a$a(n1 var1, Link var2, Program var3) {
      super(1);
      this.a = var1;
      this.b = var2;
      this.c = var3;
   }

   public final void a(boolean var1) {
      n1.progressController(this.a).onResumeDecision(var1, this.b, this.c);
   }

   public Object f(Object var1) {
      a(((Boolean)var1).booleanValue());
      return null;
   }
}
