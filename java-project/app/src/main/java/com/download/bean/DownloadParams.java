package com.download.bean;

import java.io.Serializable;
import ne.k;

public final class DownloadParams implements Serializable {
   private String auth;
   private String cdn_type;
   private String license;
   private String media_code;
   private int priority = 100;
   private String url;

   public DownloadParams() {
      this.cdn_type = "";
      this.url = "";
      this.media_code = "";
      this.auth = "";
      this.license = "";
   }

   public final String getAuth() {
      return this.auth;
   }

   public final String getCdn_type() {
      return this.cdn_type;
   }

   public final String getLicense() {
      return this.license;
   }

   public final String getMedia_code() {
      return this.media_code;
   }

   public final int getPriority() {
      return this.priority;
   }

   public final String getUrl() {
      return this.url;
   }

   public final void setAuth(String var1) {
      k.f(var1, "<set-?>");
      this.auth = var1;
   }

   public final void setCdn_type(String var1) {
      k.f(var1, "<set-?>");
      this.cdn_type = var1;
   }

   public final void setLicense(String var1) {
      k.f(var1, "<set-?>");
      this.license = var1;
   }

   public final void setMedia_code(String var1) {
      k.f(var1, "<set-?>");
      this.media_code = var1;
   }

   public final void setPriority(int var1) {
      this.priority = var1;
   }

   public final void setUrl(String var1) {
      k.f(var1, "<set-?>");
      this.url = var1;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("DownloadParams(priority=");
      var1.append(this.priority);
      var1.append(", cdn_type='");
      var1.append(this.cdn_type);
      var1.append("', url='");
      var1.append(this.url);
      var1.append("', media_code='");
      var1.append(this.media_code);
      var1.append("', auth='");
      var1.append(this.auth);
      var1.append("', license='");
      var1.append(this.license);
      var1.append("')");
      return var1.toString();
   }
}
