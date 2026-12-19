package com.module.event;

public final class RefreshLockEvent {
   private boolean isLocked;

   public RefreshLockEvent(boolean var1) {
      this.isLocked = var1;
   }

   public final boolean isLocked() {
      return this.isLocked;
   }

   public final void setLocked(boolean var1) {
      this.isLocked = var1;
   }
}
