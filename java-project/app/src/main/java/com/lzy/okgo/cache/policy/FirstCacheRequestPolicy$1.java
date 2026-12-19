package com.lzy.okgo.cache.policy;

import com.lzy.okgo.model.Response;

class FirstCacheRequestPolicy$1 implements Runnable {
   final FirstCacheRequestPolicy this$0;
   final Response val$success;

   FirstCacheRequestPolicy$1(FirstCacheRequestPolicy var1, Response var2) {
      this.this$0 = var1;
      this.val$success = var2;
   }

   @Override
   public void run() {
      this.this$0.mCallback.onSuccess(this.val$success);
      this.this$0.mCallback.onFinish();
   }
}
