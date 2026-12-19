package com.lzy.okgo.cache;

import android.content.ContentValues;
import android.database.Cursor;
import com.lzy.okgo.model.HttpHeaders;
import com.lzy.okgo.utils.IOUtils;
import java.io.Serializable;

public class CacheEntity<T> implements Serializable {
   public static final long CACHE_NEVER_EXPIRE = -1L;
   public static final String DATA = "data";
   public static final String HEAD = "head";
   public static final String KEY = "key";
   public static final String LOCAL_EXPIRE = "localExpire";
   private static final long serialVersionUID = -4337711009801627866L;
   private T data;
   private boolean isExpire;
   private String key;
   private long localExpire;
   private HttpHeaders responseHeaders;

   public static <T> ContentValues getContentValues(CacheEntity<T> var0) {
      ContentValues var1 = new ContentValues();
      var1.put("key", var0.getKey());
      var1.put("localExpire", var0.getLocalExpire());
      var1.put("head", IOUtils.toByteArray(var0.getResponseHeaders()));
      var1.put("data", IOUtils.toByteArray(var0.getData()));
      return var1;
   }

   public static <T> CacheEntity<T> parseCursorToBean(Cursor var0) {
      CacheEntity var1 = new CacheEntity();
      var1.setKey(var0.getString(var0.getColumnIndex("key")));
      var1.setLocalExpire(var0.getLong(var0.getColumnIndex("localExpire")));
      var1.setResponseHeaders((HttpHeaders)IOUtils.toObject(var0.getBlob(var0.getColumnIndex("head"))));
      var1.setData(IOUtils.toObject(var0.getBlob(var0.getColumnIndex("data"))));
      return var1;
   }

   public boolean checkExpire(CacheMode var1, long var2, long var4) {
      CacheMode var8 = CacheMode.DEFAULT;
      boolean var6 = true;
      boolean var7 = true;
      if (var1 == var8) {
         if (this.getLocalExpire() < var4) {
            var6 = var7;
         } else {
            var6 = false;
         }

         return var6;
      } else {
         if (var2 == -1L) {
            return false;
         }

         if (this.getLocalExpire() + var2 >= var4) {
            var6 = false;
         }

         return var6;
      }
   }

   public T getData() {
      return this.data;
   }

   public String getKey() {
      return this.key;
   }

   public long getLocalExpire() {
      return this.localExpire;
   }

   public HttpHeaders getResponseHeaders() {
      return this.responseHeaders;
   }

   public boolean isExpire() {
      return this.isExpire;
   }

   public void setData(T var1) {
      this.data = (T)var1;
   }

   public void setExpire(boolean var1) {
      this.isExpire = var1;
   }

   public void setKey(String var1) {
      this.key = var1;
   }

   public void setLocalExpire(long var1) {
      this.localExpire = var1;
   }

   public void setResponseHeaders(HttpHeaders var1) {
      this.responseHeaders = var1;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("CacheEntity{key='");
      var1.append(this.key);
      var1.append('\'');
      var1.append(", responseHeaders=");
      var1.append(this.responseHeaders);
      var1.append(", data=");
      var1.append(this.data);
      var1.append(", localExpire=");
      var1.append(this.localExpire);
      var1.append('}');
      return var1.toString();
   }
}
