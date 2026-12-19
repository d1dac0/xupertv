package com.module.event;

public final class LockMonitorEvent {
   private boolean isLock;
   private Object lockedChannel;

   public LockMonitorEvent(Object var1, boolean var2) {
      this.lockedChannel = var1;
      this.isLock = var2;
   }

   public final Object getLockedChannel() {
      return this.lockedChannel;
   }

   public final boolean isLock() {
      return this.isLock;
   }

   public final void setLock(boolean var1) {
      this.isLock = var1;
   }

   public final void setLockedChannel(Object var1) {
      this.lockedChannel = var1;
   }
}
