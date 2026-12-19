package com.lzy.okgo.cache.policy;

import com.lzy.okgo.model.Response;

class DefaultCachePolicy$4 implements Runnable {
   final DefaultCachePolicy this$0;
   final Response val$success;

   DefaultCachePolicy$4(DefaultCachePolicy var1, Response var2) {
      this.this$0 = var1;
      this.val$success = var2;
   }

   @Override
   public void run() {
      this.this$0.mCallback.onCacheSuccess(this.val$success);
      this.this$0.mCallback.onFinish();
   }
}
