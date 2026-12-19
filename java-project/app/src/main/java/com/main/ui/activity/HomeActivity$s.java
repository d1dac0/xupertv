package com.main.ui.activity;

import android.content.Intent;
import com.module.event.PlayVoiceSearchLiveEvent;
import ne.k;
import ne.l;

final class HomeActivity$s extends l implements me.l {
   final PlayVoiceSearchLiveEvent a;

   HomeActivity$s(PlayVoiceSearchLiveEvent var1) {
      super(1);
      this.a = var1;
   }

   public final Intent a(Intent var1) {
      k.f(var1, "it");
      var1 = var1.putExtra("voice_channel_code", this.a.getChannelCode());
      k.e(var1, "it.putExtra(LiveVoiceSea…_CODE, event.channelCode)");
      return var1;
   }

   public Object f(Object var1) {
      return this.a((android.content.Intent)var1);
   }
}
