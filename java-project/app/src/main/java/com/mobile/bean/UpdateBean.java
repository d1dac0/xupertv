package com.mobile.bean;

import java.io.Serializable;

public class UpdateBean implements Serializable {
   public int appDownloadCount;
   public int appStar;
   public String defaultDownloadUrl;
   public int forceUpdate;
   public String icon;
   public int id;
   public String img;
   public String md5;
   public int minSdk;
   public String name;
   public String note;
   public String packageName;
   public String spareUrl;
   public String url;
   public int versionCode;
   public String versionName;

   public int getAppDownloadCount() {
      return this.appDownloadCount;
   }

   public int getAppStar() {
      return this.appStar;
   }

   public String getDefaultDownloadUrl() {
      return this.defaultDownloadUrl;
   }

   public int getForceUpdate() {
      return this.forceUpdate;
   }

   public String getIcon() {
      return this.icon;
   }

   public int getId() {
      return this.id;
   }

   public String getImg() {
      return this.img;
   }

   public String getMd5() {
      return this.md5;
   }

   public int getMinSdk() {
      return this.minSdk;
   }

   public String getName() {
      return this.name;
   }

   public String getNote() {
      return this.note;
   }

   public String getPackageName() {
      return this.packageName;
   }

   public String getSpareUrl() {
      return this.spareUrl;
   }

   public String getUrl() {
      return this.url;
   }

   public int getVersionCode() {
      return this.versionCode;
   }

   public String getVersionName() {
      return this.versionName;
   }

   public void setAppDownloadCount(int var1) {
      this.appDownloadCount = var1;
   }

   public void setAppStar(int var1) {
      this.appStar = var1;
   }

   public void setDefaultDownloadUrl(String var1) {
      this.defaultDownloadUrl = var1;
   }

   public void setForceUpdate(int var1) {
      this.forceUpdate = var1;
   }

   public void setIcon(String var1) {
      this.icon = var1;
   }

   public void setId(int var1) {
      this.id = var1;
   }

   public void setImg(String var1) {
      this.img = var1;
   }

   public void setMd5(String var1) {
      this.md5 = var1;
   }

   public void setMinSdk(int var1) {
      this.minSdk = var1;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public void setNote(String var1) {
      this.note = var1;
   }

   public void setPackageName(String var1) {
      this.packageName = var1;
   }

   public void setSpareUrl(String var1) {
      this.spareUrl = var1;
   }

   public void setUrl(String var1) {
      this.url = var1;
   }

   public void setVersionCode(int var1) {
      this.versionCode = var1;
   }

   public void setVersionName(String var1) {
      this.versionName = var1;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("UpdateBean{id=");
      var1.append(this.id);
      var1.append(", name='");
      var1.append(this.name);
      var1.append('\'');
      var1.append(", appDownloadCount=");
      var1.append(this.appDownloadCount);
      var1.append(", packageName='");
      var1.append(this.packageName);
      var1.append('\'');
      var1.append(", icon='");
      var1.append(this.icon);
      var1.append('\'');
      var1.append(", versionName='");
      var1.append(this.versionName);
      var1.append('\'');
      var1.append(", versionCode=");
      var1.append(this.versionCode);
      var1.append(", minSdk=");
      var1.append(this.minSdk);
      var1.append(", img='");
      var1.append(this.img);
      var1.append('\'');
      var1.append(", url='");
      var1.append(this.url);
      var1.append('\'');
      var1.append(", spareUrl='");
      var1.append(this.spareUrl);
      var1.append('\'');
      var1.append(", appStar=");
      var1.append(this.appStar);
      var1.append(", note='");
      var1.append(this.note);
      var1.append('\'');
      var1.append(", forceUpdate=");
      var1.append(this.forceUpdate);
      var1.append(", md5='");
      var1.append(this.md5);
      var1.append('\'');
      var1.append(", defaultDownloadUrl='");
      var1.append(this.defaultDownloadUrl);
      var1.append('\'');
      var1.append('}');
      return var1.toString();
   }
}
