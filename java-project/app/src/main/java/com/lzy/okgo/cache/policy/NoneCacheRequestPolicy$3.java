package com.lzy.okgo.cache.policy;

import com.lzy.okgo.cache.CacheEntity;
import com.lzy.okgo.model.Response;

class NoneCacheRequestPolicy$3 implements Runnable {
   final NoneCacheRequestPolicy this$0;
   final CacheEntity val$cacheEntity;

   NoneCacheRequestPolicy$3(NoneCacheRequestPolicy var1, CacheEntity var2) {
      this.this$0 = var1;
      this.val$cacheEntity = var2;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void run() {
      NoneCacheRequestPolicy var1 = this.this$0;
      var1.mCallback.onStart(var1.request);

      try {
         this.this$0.prepareRawCall();
      } catch (Throwable var3) {
         Response var4 = Response.error(false, this.this$0.rawCall, null, var3);
         this.this$0.mCallback.onError(var4);
         return;
      }

      CacheEntity var5 = this.val$cacheEntity;
      if (var5 != null) {
         Response var6 = Response.success(true, var5.getData(), this.this$0.rawCall, null);
         this.this$0.mCallback.onCacheSuccess(var6);
         this.this$0.mCallback.onFinish();
      } else {
         this.this$0.requestNetworkAsync();
      }
   }
}
