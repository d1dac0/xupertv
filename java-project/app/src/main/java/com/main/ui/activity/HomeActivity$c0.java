package com.main.ui.activity;

import com.module.event.LoginSuccessRequestDataEvent;
import com.request.result.LoginResult;
import ne.l;
import ye.c;

final class HomeActivity$c0 extends l implements me.l {
   final boolean a;

   HomeActivity$c0(boolean var1) {
      super(1);
      this.a = var1;
   }

   public final void a(LoginResult var1) {
      c.d().m(new LoginSuccessRequestDataEvent(this.a, true, var1));
   }

   public Object f(Object var1) {
      this.a((com.request.result.LoginResult)var1);
      return be.x.a;
   }
}
