package ud;

import com.module.bean.DefinitionBean;
import com.module.bean.SourceBean;

final class n1$c extends ne.l implements me.l {
   final n1 a;
   final SourceBean b;
   final DefinitionBean c;

   n1$c(n1 var1, SourceBean var2, DefinitionBean var3) {
      super(1);
      this.a = var1;
      this.b = var2;
      this.c = var3;
   }

   public final void a(String var1) {
      this.a.cc(this.b.getAudioTag(), this.c);
   }

   public Object f(Object var1) {
      a((String)var1);
      return null;
   }
}
