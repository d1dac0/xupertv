package com.request.bean;

public final class VodDetailAuthChangeEvent {
   private boolean isAuth;

   public VodDetailAuthChangeEvent(boolean var1) {
      this.isAuth = var1;
   }

   public final boolean isAuth() {
      return this.isAuth;
   }

   public final void setAuth(boolean var1) {
      this.isAuth = var1;
   }
}
