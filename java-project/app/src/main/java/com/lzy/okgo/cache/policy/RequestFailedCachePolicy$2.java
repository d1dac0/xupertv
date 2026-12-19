package com.lzy.okgo.cache.policy;

import com.lzy.okgo.model.Response;

class RequestFailedCachePolicy$2 implements Runnable {
   final RequestFailedCachePolicy this$0;
   final Response val$cacheSuccess;

   RequestFailedCachePolicy$2(RequestFailedCachePolicy var1, Response var2) {
      this.this$0 = var1;
      this.val$cacheSuccess = var2;
   }

   @Override
   public void run() {
      this.this$0.mCallback.onCacheSuccess(this.val$cacheSuccess);
      this.this$0.mCallback.onFinish();
   }
}
