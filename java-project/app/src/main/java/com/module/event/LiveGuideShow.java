package com.module.event;

public final class LiveGuideShow {
   private boolean isShowing;

   public LiveGuideShow(boolean var1) {
      this.isShowing = var1;
   }

   public final boolean isShowing() {
      return this.isShowing;
   }

   public final void setShowing(boolean var1) {
      this.isShowing = var1;
   }
}
