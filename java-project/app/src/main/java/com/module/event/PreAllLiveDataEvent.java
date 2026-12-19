package com.module.event;

public final class PreAllLiveDataEvent {
   private int columnId;

   public PreAllLiveDataEvent(int var1) {
      this.columnId = var1;
   }

   public final int getColumnId() {
      return this.columnId;
   }

   public final void setColumnId(int var1) {
      this.columnId = var1;
   }
}
