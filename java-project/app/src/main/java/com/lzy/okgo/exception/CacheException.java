package com.lzy.okgo.exception;

public class CacheException extends Exception {
   private static final long serialVersionUID = 845628123701073013L;

   public CacheException(String var1) {
      super(var1);
   }

   public static CacheException NON_AND_304(String var0) {
      StringBuilder var1 = new StringBuilder();
      var1.append("the http response code is 304, but the cache with cacheKey = ");
      var1.append(var0);
      var1.append(" is null or expired!");
      return new CacheException(var1.toString());
   }

   public static CacheException NON_OR_EXPIRE(String var0) {
      StringBuilder var1 = new StringBuilder();
      var1.append("cacheKey = ");
      var1.append(var0);
      var1.append(" ,can't find cache by cacheKey, or cache has expired!");
      return new CacheException(var1.toString());
   }
}
