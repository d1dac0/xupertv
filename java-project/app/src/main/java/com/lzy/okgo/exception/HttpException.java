package com.lzy.okgo.exception;

import com.lzy.okgo.model.Response;
import com.lzy.okgo.utils.HttpUtils;

public class HttpException extends RuntimeException {
   private static final long serialVersionUID = 8773734741709178425L;
   private int code;
   private String message;
   private transient Response<?> response;

   public HttpException(Response<?> var1) {
      super(getMessage(var1));
      this.code = var1.code();
      this.message = var1.message();
      this.response = var1;
   }

   public HttpException(String var1) {
      super(var1);
   }

   public static HttpException COMMON(String var0) {
      return new HttpException(var0);
   }

   public static HttpException NET_ERROR() {
      return new HttpException("network error! http response code is 404 or 5xx!");
   }

   private static String getMessage(Response<?> var0) {
      HttpUtils.checkNotNull(var0, "response == null");
      StringBuilder var1 = new StringBuilder();
      var1.append("HTTP ");
      var1.append(var0.code());
      var1.append(" ");
      var1.append(var0.message());
      return var1.toString();
   }

   public int code() {
      return this.code;
   }

   public String message() {
      return this.message;
   }

   public Response<?> response() {
      return this.response;
   }
}
