package com.lzy.okgo.model;

public final class Result<T> {
   private final Throwable error;
   private final Response<T> response;

   private Result(Response<T> var1, Throwable var2) {
      this.response = var1;
      this.error = var2;
   }

   public static <T> Result<T> error(Throwable var0) {
      if (var0 != null) {
         return new Result<>(null, var0);
      } else {
         throw new NullPointerException("error == null");
      }
   }

   public static <T> Result<T> response(Response<T> var0) {
      if (var0 != null) {
         return new Result<>(var0, null);
      } else {
         throw new NullPointerException("response == null");
      }
   }

   public Throwable error() {
      return this.error;
   }

   public boolean isError() {
      boolean var1;
      if (this.error != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public Response<T> response() {
      return this.response;
   }

   @Override
   public String toString() {
      if (this.error != null) {
         StringBuilder var2 = new StringBuilder();
         var2.append("Result{isError=true, error=\"");
         var2.append(this.error);
         var2.append("\"}");
         return var2.toString();
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("Result{isError=false, response=");
         var1.append(this.response);
         var1.append('}');
         return var1.toString();
      }
   }
}
