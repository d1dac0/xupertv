package com.lzy.okgo.cache.policy;

import com.lzy.okgo.cache.CacheEntity;
import com.lzy.okgo.callback.Callback;
import okhttp3.Call;
import okhttp3.Response;

public interface CachePolicy<T> {
   void cancel();

   boolean isCanceled();

   boolean isExecuted();

   boolean onAnalysisResponse(Call var1, Response var2);

   void onError(com.lzy.okgo.model.Response<T> var1);

   void onSuccess(com.lzy.okgo.model.Response<T> var1);

   CacheEntity<T> prepareCache();

   Call prepareRawCall();

   void requestAsync(CacheEntity<T> var1, Callback<T> var2);

   com.lzy.okgo.model.Response<T> requestSync(CacheEntity<T> var1);
}
