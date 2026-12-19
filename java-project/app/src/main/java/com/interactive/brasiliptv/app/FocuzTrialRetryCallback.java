package com.interactive.brasiliptv.app;

import ac.a;
import cc.m0;
import com.request.result.SnTokenResult;
import fd.b;
import qb.d;
import qb.l1;
import x8.p;
import xa.m1;

public final class FocuzTrialRetryCallback implements l1 {
   private final a activePresenter;
   private final p homePresenter;
   private final d view;

   public FocuzTrialRetryCallback(d var1, a var2, p var3) {
      this.view = var1;
      this.activePresenter = var2;
      this.homePresenter = var3;
   }

   @Override
   public b N3() {
      return this.view.N3();
   }

   @Override
   public void Q5(String var1) {
      a var2 = this.activePresenter;
      if (var2 != null) {
         var2.restartActiveAfterRotation();
      } else {
         p var3 = this.homePresenter;
         if (var3 != null) {
            var3.forceBindFallbackAfterRotation();
         }
      }
   }

   @Override
   public void Z3(SnTokenResult var1) {
      m1.a.M(m0.a.t());
      a var2 = this.activePresenter;
      if (var2 != null) {
         var2.restartActiveAfterRotation();
      } else {
         p var3 = this.homePresenter;
         if (var3 != null) {
            var3.w4();
         }
      }
   }
}
