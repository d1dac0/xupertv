package com.lzy.okgo.cache.policy;

import com.lzy.okgo.cache.CacheEntity;
import com.lzy.okgo.callback.Callback;
import com.lzy.okgo.model.Response;
import com.lzy.okgo.request.base.Request;

public class NoneCacheRequestPolicy<T> extends BaseCachePolicy<T> {
   public NoneCacheRequestPolicy(Request<T, ? extends Request> var1) {
      super(var1);
   }

   @Override
   public void onError(Response<T> var1) {
      this.runOnUiThread(new NoneCacheRequestPolicy$2(this, var1));
   }

   @Override
   public void onSuccess(Response<T> var1) {
      this.runOnUiThread(new NoneCacheRequestPolicy$1(this, var1));
   }

   @Override
   public void requestAsync(CacheEntity<T> var1, Callback<T> var2) {
      super.mCallback = var2;
      this.runOnUiThread(new NoneCacheRequestPolicy$3(this, var1));
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public Response<T> requestSync(CacheEntity<T> var1) {
      Response var2 = null;

      try {
         this.prepareRawCall();
      } catch (Throwable var4) {
         return Response.error(false, super.rawCall, null, var4);
      }

      if (var1 != null) {
         var2 = Response.success(true, var1.getData(), super.rawCall, null);
      }

      Response var5 = var2;
      if (var2 == null) {
         var5 = this.requestNetworkSync();
      }

      return var5;
   }
}
