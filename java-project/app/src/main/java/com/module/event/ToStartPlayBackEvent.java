package com.module.event;

public final class ToStartPlayBackEvent {
   private final String parentType;

   public ToStartPlayBackEvent(String var1) {
      this.parentType = var1;
   }

   public final String getParentType() {
      return this.parentType;
   }
}
