package com.lzy.okgo.adapter;

import com.lzy.okgo.callback.Callback;
import com.lzy.okgo.model.Response;
import com.lzy.okgo.request.base.Request;

public interface Call<T> {
   void cancel();

   Call<T> clone();

   Response<T> execute();

   void execute(Callback<T> var1);

   Request getRequest();

   boolean isCanceled();

   boolean isExecuted();
}
