package com.module.event;

public final class PlayVoiceSearchLiveEvent {
   private String channelCode;

   public PlayVoiceSearchLiveEvent(String var1) {
      this.channelCode = var1;
   }

   public final String getChannelCode() {
      return this.channelCode;
   }

   public final void setChannelCode(String var1) {
      this.channelCode = var1;
   }
}
