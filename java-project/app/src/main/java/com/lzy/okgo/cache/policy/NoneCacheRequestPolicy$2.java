package com.lzy.okgo.cache.policy;

import com.lzy.okgo.model.Response;

class NoneCacheRequestPolicy$2 implements Runnable {
   final NoneCacheRequestPolicy this$0;
   final Response val$error;

   NoneCacheRequestPolicy$2(NoneCacheRequestPolicy var1, Response var2) {
      this.this$0 = var1;
      this.val$error = var2;
   }

   @Override
   public void run() {
      this.this$0.mCallback.onError(this.val$error);
      this.this$0.mCallback.onFinish();
   }
}
