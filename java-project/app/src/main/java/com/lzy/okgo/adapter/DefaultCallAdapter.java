package com.lzy.okgo.adapter;

public class DefaultCallAdapter<T> implements CallAdapter<T, Call<T>> {
   public Call<T> adapt(Call<T> var1, AdapterParam var2) {
      return var1;
   }
}
