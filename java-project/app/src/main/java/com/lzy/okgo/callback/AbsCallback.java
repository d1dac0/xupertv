package com.lzy.okgo.callback;

import com.lzy.okgo.model.Progress;
import com.lzy.okgo.model.Response;
import com.lzy.okgo.request.base.Request;
import com.lzy.okgo.utils.OkLogger;

public abstract class AbsCallback<T> implements Callback<T> {
   @Override
   public void downloadProgress(Progress var1) {
   }

   @Override
   public void onCacheSuccess(Response<T> var1) {
   }

   @Override
   public void onError(Response<T> var1) {
      OkLogger.printStackTrace(var1.getException());
   }

   @Override
   public void onFinish() {
   }

   @Override
   public void onStart(Request<T, ? extends Request> var1) {
   }

   @Override
   public void uploadProgress(Progress var1) {
   }
}
