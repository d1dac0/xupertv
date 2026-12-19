package com.lzy.okgo.callback;

import com.lzy.okgo.convert.Converter;
import com.lzy.okgo.model.Progress;
import com.lzy.okgo.model.Response;
import com.lzy.okgo.request.base.Request;

public interface Callback<T> extends Converter<T> {
   void downloadProgress(Progress var1);

   void onCacheSuccess(Response<T> var1);

   void onError(Response<T> var1);

   void onFinish();

   void onStart(Request<T, ? extends Request> var1);

   void onSuccess(Response<T> var1);

   void uploadProgress(Progress var1);
}
