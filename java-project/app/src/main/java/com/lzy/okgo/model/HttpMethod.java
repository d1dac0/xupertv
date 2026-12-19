package com.lzy.okgo.model;

public enum HttpMethod {
   GET("GET"),
   POST("POST"),
   PUT("PUT"),
   DELETE("DELETE"),
   HEAD("HEAD"),
   PATCH("PATCH"),
   OPTIONS("OPTIONS"),
   TRACE("TRACE");
   private static final HttpMethod[] $VALUES = {GET, POST, PUT, DELETE, HEAD, PATCH, OPTIONS, TRACE};
   private final String value;
   HttpMethod(String var3) {
      this.value = var3;
   }

   public boolean hasBody() {
      int var1 = HttpMethod$1.$SwitchMap$com$lzy$okgo$model$HttpMethod[this.ordinal()];
      return var1 == 1 || var1 == 2 || var1 == 3 || var1 == 4 || var1 == 5;
   }

   @Override
   public String toString() {
      return this.value;
   }
}
