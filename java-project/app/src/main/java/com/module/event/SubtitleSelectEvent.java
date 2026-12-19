package com.module.event;

public final class SubtitleSelectEvent {
   private int position;

   public SubtitleSelectEvent(int var1) {
      this.position = var1;
   }

   public final int getPosition() {
      return this.position;
   }

   public final void setPosition(int var1) {
      this.position = var1;
   }
}
