package com.lzy.okgo.cache.policy;

import com.lzy.okgo.cache.CacheEntity;
import com.lzy.okgo.callback.Callback;
import com.lzy.okgo.model.Response;
import com.lzy.okgo.request.base.Request;

public class RequestFailedCachePolicy<T> extends BaseCachePolicy<T> {
   public RequestFailedCachePolicy(Request<T, ? extends Request> var1) {
      super(var1);
   }

   @Override
   public void onError(Response<T> var1) {
      CacheEntity var2 = super.cacheEntity;
      if (var2 != null) {
         this.runOnUiThread(new RequestFailedCachePolicy$2(this, Response.success(true, var2.getData(), var1.getRawCall(), var1.getRawResponse())));
      } else {
         this.runOnUiThread(new RequestFailedCachePolicy$3(this, var1));
      }
   }

   @Override
   public void onSuccess(Response<T> var1) {
      this.runOnUiThread(new RequestFailedCachePolicy$1(this, var1));
   }

   @Override
   public void requestAsync(CacheEntity<T> var1, Callback<T> var2) {
      super.mCallback = var2;
      this.runOnUiThread(new RequestFailedCachePolicy$4(this));
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public Response<T> requestSync(CacheEntity<T> var1) {
      try {
         this.prepareRawCall();
      } catch (Throwable var5) {
         return Response.error(false, super.rawCall, null, var5);
      }

      Response var3 = this.requestNetworkSync();
      Response var2 = var3;
      if (!var3.isSuccessful()) {
         var2 = var3;
         if (var1 != null) {
            var2 = Response.success(true, var1.getData(), super.rawCall, var3.getRawResponse());
         }
      }

      return var2;
   }
}
