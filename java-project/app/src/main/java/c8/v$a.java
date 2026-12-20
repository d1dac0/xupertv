package c8;

import com.module.event.ToStartPlayBackEvent;
import java.util.ArrayList;

final class v$a extends ne.l implements me.l {
   final String a;

   v$a(String var1) {
      super(1);
      this.a = var1;
   }

   public final void a(ArrayList var1) {
      v var2 = v.a;
      ne.k.e(var1, "it");
      var2.r0(var1);
      ye.c.d().m(new ToStartPlayBackEvent(this.a));
   }

   @Override
   public /* bridge */ Object f(Object var1) {
      this.a((ArrayList)var1);
      return be.x.a;
   }
}
