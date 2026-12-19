package com.main.ui.activity;

import cc.m0;
import com.mine.ui.activity.UserCenterActivity;
import com.vod.ui.activity.FilterActivity;
import com.vod.ui.activity.VodSearchActivity;
import ne.k;
import ne.l;
import xa.m1;
import xa.y;

final class HomeActivity$c extends l implements me.l {
   final HomeActivity a;

   HomeActivity$c(HomeActivity var1) {
      super(1);
      this.a = var1;
   }

   public static void a(me.l var0, Object var1) {
      e(var0, var1);
   }

   private static final void e(me.l var0, Object var1) {
      k.f(var0, "$tmp0");
      var0.f(var1);
   }

   public final void d(int var1) {
      switch (var1) {
         case 0:
            m1 var4 = m1.a;
            var4.o(6);
            var4.p();
            var4.E();
            y.a.c(this.a.S4(), VodSearchActivity.class, Boolean.TRUE, HomeActivity$c$a.a);
            break;
         case 1:
            m1.a.o(1);
            y.a.b(this.a.S4(), UserCenterActivity.class);
            break;
         case 2:
            m1.a.o(4);
            m0 var3 = m0.a;
            if (var3.L()) {
               if (var3.K()) {
                  y.a.c(this.a.S4(), UserCenterActivity.class, Boolean.TRUE, HomeActivity$c$b.a);
               } else {
                  y.a.c(this.a.S4(), UserCenterActivity.class, Boolean.TRUE, HomeActivity$c$c.a);
               }
            } else if (var3.K()) {
               y.a.c(this.a.S4(), UserCenterActivity.class, Boolean.TRUE, HomeActivity$c$d.a);
            } else {
               y.a.c(this.a.S4(), UserCenterActivity.class, Boolean.TRUE, HomeActivity$c$e.a);
            }
            break;
         case 3:
            m1.a.o(5);
            HomeActivity.I6(this.a);
            break;
         case 4:
            m1.a.o(0);
            y.a.c(this.a.S4(), UserCenterActivity.class, Boolean.TRUE, HomeActivity$c$f.a);
            break;
         case 5:
            this.a.h0(
               new lc.b(this.a)
                  .n("android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE")
                  .subscribe(new a(new HomeActivity$c$g(this.a))));
            break;
         case 6:
            m1 var2 = m1.a;
            var2.o(8);
            var2.j();
            var2.D();
            y.a.b(this.a.S4(), FilterActivity.class);
      }
   }

   public Object f(Object var1) {
      this.d(((Number)var1).intValue());
      return be.x.a;
   }
}
