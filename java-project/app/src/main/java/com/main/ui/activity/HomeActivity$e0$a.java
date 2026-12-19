package com.main.ui.activity;

import com.module.event.LoginSuccessRequestDataEvent;
import com.request.result.LoginResult;
import ne.l;
import ye.c;

final class HomeActivity$e0$a extends l implements me.l {
   public static final HomeActivity$e0$a a = new HomeActivity$e0$a();

   HomeActivity$e0$a() {
      super(1);
   }

   public final void a(LoginResult var1) {
      c.d().m(new LoginSuccessRequestDataEvent(true, false, null));
   }

   public Object f(Object var1) {
      this.a((com.request.result.LoginResult)var1);
      return be.x.a;
   }
}
