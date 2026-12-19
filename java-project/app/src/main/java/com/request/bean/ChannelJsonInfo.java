package com.request.bean;

public final class ChannelJsonInfo {
   private int endIndex;
   private int startIndex;

   public ChannelJsonInfo(int var1, int var2) {
      this.startIndex = var1;
      this.endIndex = var2;
   }

   public final int getEndIndex() {
      return this.endIndex;
   }

   public final int getStartIndex() {
      return this.startIndex;
   }

   public final void setEndIndex(int var1) {
      this.endIndex = var1;
   }

   public final void setStartIndex(int var1) {
      this.startIndex = var1;
   }
}
