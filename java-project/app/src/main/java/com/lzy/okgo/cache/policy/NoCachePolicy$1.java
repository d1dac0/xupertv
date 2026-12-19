package com.lzy.okgo.cache.policy;

import com.lzy.okgo.model.Response;

class NoCachePolicy$1 implements Runnable {
   final NoCachePolicy this$0;
   final Response val$success;

   NoCachePolicy$1(NoCachePolicy var1, Response var2) {
      this.this$0 = var1;
      this.val$success = var2;
   }

   @Override
   public void run() {
      this.this$0.mCallback.onSuccess(this.val$success);
      this.this$0.mCallback.onFinish();
   }
}
