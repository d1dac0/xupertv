package com.lzy.okgo.cache.policy;

import com.lzy.okgo.cache.CacheEntity;
import com.lzy.okgo.callback.Callback;
import com.lzy.okgo.exception.CacheException;
import com.lzy.okgo.request.base.Request;
import okhttp3.Call;
import okhttp3.Response;

public class DefaultCachePolicy<T> extends BaseCachePolicy<T> {
   public DefaultCachePolicy(Request<T, ? extends Request> var1) {
      super(var1);
   }

   @Override
   public boolean onAnalysisResponse(Call var1, Response var2) {
      if (var2.code() != 304) {
         return false;
      }

      CacheEntity var3 = super.cacheEntity;
      if (var3 == null) {
         this.runOnUiThread(
            new DefaultCachePolicy$3(this, com.lzy.okgo.model.Response.error(true, var1, var2, CacheException.NON_AND_304(super.request.getCacheKey())))
         );
      } else {
         this.runOnUiThread(new DefaultCachePolicy$4(this, com.lzy.okgo.model.Response.success(true, var3.getData(), var1, var2)));
      }

      return true;
   }

   @Override
   public void onError(com.lzy.okgo.model.Response<T> var1) {
      this.runOnUiThread(new DefaultCachePolicy$2(this, var1));
   }

   @Override
   public void onSuccess(com.lzy.okgo.model.Response<T> var1) {
      this.runOnUiThread(new DefaultCachePolicy$1(this, var1));
   }

   @Override
   public void requestAsync(CacheEntity<T> var1, Callback<T> var2) {
      super.mCallback = var2;
      this.runOnUiThread(new DefaultCachePolicy$5(this));
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public com.lzy.okgo.model.Response<T> requestSync(CacheEntity<T> var1) {
      try {
         this.prepareRawCall();
      } catch (Throwable var5) {
         return com.lzy.okgo.model.Response.error(false, super.rawCall, null, var5);
      }

      com.lzy.okgo.model.Response var3 = this.requestNetworkSync();
      com.lzy.okgo.model.Response var2 = var3;
      if (var3.isSuccessful()) {
         var2 = var3;
         if (var3.code() == 304) {
            if (var1 == null) {
               var2 = com.lzy.okgo.model.Response.error(true, super.rawCall, var3.getRawResponse(), CacheException.NON_AND_304(super.request.getCacheKey()));
            } else {
               var2 = com.lzy.okgo.model.Response.success(true, var1.getData(), super.rawCall, var3.getRawResponse());
            }
         }
      }

      return var2;
   }
}
