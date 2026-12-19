package com.lzy.okgo.cache.policy;

import com.lzy.okgo.cache.CacheEntity;
import com.lzy.okgo.callback.Callback;
import com.lzy.okgo.model.Response;
import com.lzy.okgo.request.base.Request;

public class NoCachePolicy<T> extends BaseCachePolicy<T> {
   public NoCachePolicy(Request<T, ? extends Request> var1) {
      super(var1);
   }

   @Override
   public void onError(Response<T> var1) {
      this.runOnUiThread(new NoCachePolicy$2(this, var1));
   }

   @Override
   public void onSuccess(Response<T> var1) {
      this.runOnUiThread(new NoCachePolicy$1(this, var1));
   }

   @Override
   public void requestAsync(CacheEntity<T> var1, Callback<T> var2) {
      super.mCallback = var2;
      this.runOnUiThread(new NoCachePolicy$3(this));
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public Response<T> requestSync(CacheEntity<T> var1) {
      try {
         this.prepareRawCall();
      } catch (Throwable var3) {
         return Response.error(false, super.rawCall, null, var3);
      }

      return this.requestNetworkSync();
   }
}
