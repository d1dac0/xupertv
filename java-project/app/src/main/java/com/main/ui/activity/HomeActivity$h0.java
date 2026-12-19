package com.main.ui.activity;

import com.request.result.BaseResult;
import ne.k;

public final class HomeActivity$h0 extends tb.a {
   final HomeActivity b;

   HomeActivity$h0(HomeActivity var1) {
      this.b = var1;
   }

   public void c(BaseResult var1) {
      k.f(var1, "t");
   }

   @Override
   public void onError(Throwable var1) {
      k.f(var1, "e");
      super.onError(var1);
   }

   public void onNext(Object var1) {
      this.c((BaseResult)var1);
   }
}
