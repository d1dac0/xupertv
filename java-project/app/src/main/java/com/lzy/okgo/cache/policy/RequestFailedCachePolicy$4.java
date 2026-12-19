package com.lzy.okgo.cache.policy;

import com.lzy.okgo.model.Response;

class RequestFailedCachePolicy$4 implements Runnable {
   final RequestFailedCachePolicy this$0;

   RequestFailedCachePolicy$4(RequestFailedCachePolicy var1) {
      this.this$0 = var1;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void run() {
      RequestFailedCachePolicy var1 = this.this$0;
      var1.mCallback.onStart(var1.request);

      try {
         this.this$0.prepareRawCall();
      } catch (Throwable var3) {
         Response var4 = Response.error(false, this.this$0.rawCall, null, var3);
         this.this$0.mCallback.onError(var4);
         return;
      }

      this.this$0.requestNetworkAsync();
   }
}
