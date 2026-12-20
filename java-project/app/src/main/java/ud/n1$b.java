package ud;

import com.titan.ranger.bean.Program;

final class n1$b extends ne.l implements me.a {
   final n1 a;

   n1$b(n1 var1) {
      super(0);
      this.a = var1;
   }

   public final void a() {
      if (n1.cb(this.a)) {
         n1 var2 = this.a;
         ed.d var1 = null;
         n1.Qc(var2, false, 1, null);
         n1.yb(this.a, false);
         ed.d var4 = n1.Ua(this.a);
         if (var4 == null) {
            ne.k.r("mVideoView");
         } else {
            var1 = var4;
         }

         var1.B();
         Program var3 = n1.La(this.a);
         if (var3 != null) {
            n1.Fd(this.a, var3, false, false, 6, null);
         }
      }
   }

   public Object invoke() {
      a();
      return null;
   }
}
