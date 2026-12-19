package com.titan.ranger.bean.report;

public class SwitchPlayer {
   String app;
   String app_ver;
   String buss;
   long err;
   String format;
   String from;
   String ip;
   String media;
   String model;
   String program;
   String sn;
   String sys_ver;
   String titan_ver;
   String title;
   String to;
   String uid;
   String vcodec;

   public String getApp() {
      return this.app;
   }

   public String getApp_ver() {
      return this.app_ver;
   }

   public String getBuss() {
      return this.buss;
   }

   public long getErr() {
      return this.err;
   }

   public String getFormat() {
      return this.format;
   }

   public String getFrom() {
      return this.from;
   }

   public String getIp() {
      return this.ip;
   }

   public String getMedia() {
      return this.media;
   }

   public String getModel() {
      return this.model;
   }

   public String getProgram() {
      return this.program;
   }

   public String getSn() {
      return this.sn;
   }

   public String getSys_ver() {
      return this.sys_ver;
   }

   public String getTitan_ver() {
      return this.titan_ver;
   }

   public String getTitle() {
      return this.title;
   }

   public String getTo() {
      return this.to;
   }

   public String getUid() {
      return this.uid;
   }

   public String getVcodec() {
      return this.vcodec;
   }

   public void setApp(String var1) {
      this.app = var1;
   }

   public void setApp_ver(String var1) {
      this.app_ver = var1;
   }

   public void setBuss(String var1) {
      this.buss = var1;
   }

   public void setErr(long var1) {
      this.err = var1;
   }

   public void setFormat(String var1) {
      this.format = var1;
   }

   public void setFrom(String var1) {
      this.from = var1;
   }

   public void setIp(String var1) {
      this.ip = var1;
   }

   public void setMedia(String var1) {
      this.media = var1;
   }

   public void setModel(String var1) {
      this.model = var1;
   }

   public void setProgram(String var1) {
      this.program = var1;
   }

   public void setSn(String var1) {
      this.sn = var1;
   }

   public void setSys_ver(String var1) {
      this.sys_ver = var1;
   }

   public void setTitan_ver(String var1) {
      this.titan_ver = var1;
   }

   public void setTitle(String var1) {
      this.title = var1;
   }

   public void setTo(String var1) {
      this.to = var1;
   }

   public void setUid(String var1) {
      this.uid = var1;
   }

   public void setVcodec(String var1) {
      this.vcodec = var1;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("SwitchPlayer{app='");
      var1.append(this.app);
      var1.append('\'');
      var1.append(", app_ver='");
      var1.append(this.app_ver);
      var1.append('\'');
      var1.append(", titan_ver='");
      var1.append(this.titan_ver);
      var1.append('\'');
      var1.append(", uid='");
      var1.append(this.uid);
      var1.append('\'');
      var1.append(", sn='");
      var1.append(this.sn);
      var1.append('\'');
      var1.append(", model='");
      var1.append(this.model);
      var1.append('\'');
      var1.append(", sys_ver='");
      var1.append(this.sys_ver);
      var1.append('\'');
      var1.append(", ip='");
      var1.append(this.ip);
      var1.append('\'');
      var1.append(", program='");
      var1.append(this.program);
      var1.append('\'');
      var1.append(", media='");
      var1.append(this.media);
      var1.append('\'');
      var1.append(", title='");
      var1.append(this.title);
      var1.append('\'');
      var1.append(", buss='");
      var1.append(this.buss);
      var1.append('\'');
      var1.append(", from='");
      var1.append(this.from);
      var1.append('\'');
      var1.append(", to='");
      var1.append(this.to);
      var1.append('\'');
      var1.append(", format='");
      var1.append(this.format);
      var1.append('\'');
      var1.append(", vcodec='");
      var1.append(this.vcodec);
      var1.append('\'');
      var1.append(", err=");
      var1.append(this.err);
      var1.append('}');
      return var1.toString();
   }
}
