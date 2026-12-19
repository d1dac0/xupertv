package com.lzy.okgo.model;

import okhttp3.Call;
import okhttp3.Headers;

public final class Response<T> {
   private T body;
   private boolean isFromCache;
   private Call rawCall;
   private okhttp3.Response rawResponse;
   private Throwable throwable;

   public static <T> Response<T> error(boolean var0, Call var1, okhttp3.Response var2, Throwable var3) {
      Response var4 = new Response();
      var4.setFromCache(var0);
      var4.setRawCall(var1);
      var4.setRawResponse(var2);
      var4.setException(var3);
      return var4;
   }

   public static <T> Response<T> success(boolean var0, T var1, Call var2, okhttp3.Response var3) {
      Response var4 = new Response();
      var4.setFromCache(var0);
      var4.setBody(var1);
      var4.setRawCall(var2);
      var4.setRawResponse(var3);
      return var4;
   }

   public T body() {
      return this.body;
   }

   public int code() {
      okhttp3.Response var1 = this.rawResponse;
      return var1 == null ? -1 : var1.code();
   }

   public Throwable getException() {
      return this.throwable;
   }

   public Call getRawCall() {
      return this.rawCall;
   }

   public okhttp3.Response getRawResponse() {
      return this.rawResponse;
   }

   public Headers headers() {
      okhttp3.Response var1 = this.rawResponse;
      return var1 == null ? null : var1.headers();
   }

   public boolean isFromCache() {
      return this.isFromCache;
   }

   public boolean isSuccessful() {
      boolean var1;
      if (this.throwable == null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public String message() {
      okhttp3.Response var1 = this.rawResponse;
      return var1 == null ? null : var1.message();
   }

   public void setBody(T var1) {
      this.body = (T)var1;
   }

   public void setException(Throwable var1) {
      this.throwable = var1;
   }

   public void setFromCache(boolean var1) {
      this.isFromCache = var1;
   }

   public void setRawCall(Call var1) {
      this.rawCall = var1;
   }

   public void setRawResponse(okhttp3.Response var1) {
      this.rawResponse = var1;
   }
}
