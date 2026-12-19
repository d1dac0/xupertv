package com.lzy.okgo.cache.policy;

import com.lzy.okgo.model.Response;

class DefaultCachePolicy$3 implements Runnable {
   final DefaultCachePolicy this$0;
   final Response val$error;

   DefaultCachePolicy$3(DefaultCachePolicy var1, Response var2) {
      this.this$0 = var1;
      this.val$error = var2;
   }

   @Override
   public void run() {
      this.this$0.mCallback.onError(this.val$error);
      this.this$0.mCallback.onFinish();
   }
}
