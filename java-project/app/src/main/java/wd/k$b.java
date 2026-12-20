package wd;

final class k$b extends ne.l implements me.l {
   final k a;

   k$b(k var1) {
      super(1);
      this.a = var1;
   }

   private static final void e(k$a var0, k var1) {
      ne.k.f(var1, "this$0");
      if (var0.a().size() > 0) {
         var1.p().requestFocus();
         var1.p().setSelection(0);
      }
   }

   public final void d(k$a var1) {
      k.j(this.a, var1.b());
      this.a.q().f(var1.a());
      if (this.a.focusRunnable != null) {
         this.a.p().removeCallbacks(this.a.focusRunnable);
      }

      this.a.focusRunnable = () -> e(var1, this.a);
      this.a.p().postDelayed(this.a.focusRunnable, 200L);
   }

   public Object f(Object var1) {
      this.d((k$a)var1);
      return be.x.a;
   }
}
