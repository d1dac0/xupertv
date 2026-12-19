package com.titan.ranger.bean.report;

public class PlayReq {
   String app;
   String app_ver;
   long bandwidth;
   long buffer;
   String cache;
   String cdn_type;
   long content_length;
   String dns;
   long duration;
   String group;
   String host;
   String host_ip;
   String idc;
   String ip;
   String link;
   String media;
   String model;
   String net_type;
   String protocol;
   String sn;
   String sys_ver;
   String titan_ver;
   String uid;

   public String getApp() {
      return this.app;
   }

   public String getApp_ver() {
      return this.app_ver;
   }

   public long getBandwidth() {
      return this.bandwidth;
   }

   public long getBuffer() {
      return this.buffer;
   }

   public String getCache() {
      return this.cache;
   }

   public String getCdn_type() {
      return this.cdn_type;
   }

   public long getContent_length() {
      return this.content_length;
   }

   public String getDns() {
      return this.dns;
   }

   public long getDuration() {
      return this.duration;
   }

   public String getGroup() {
      return this.group;
   }

   public String getHost() {
      return this.host;
   }

   public String getHost_ip() {
      return this.host_ip;
   }

   public String getIdc() {
      return this.idc;
   }

   public String getIp() {
      return this.ip;
   }

   public String getLink() {
      return this.link;
   }

   public String getMedia() {
      return this.media;
   }

   public String getModel() {
      return this.model;
   }

   public String getNet_type() {
      return this.net_type;
   }

   public String getProtocol() {
      return this.protocol;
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

   public String getUid() {
      return this.uid;
   }

   public void setApp(String var1) {
      this.app = var1;
   }

   public void setApp_ver(String var1) {
      this.app_ver = var1;
   }

   public void setBandwidth(long var1) {
      this.bandwidth = var1;
   }

   public void setBuffer(long var1) {
      this.buffer = var1;
   }

   public void setCache(String var1) {
      this.cache = var1;
   }

   public void setCdn_type(String var1) {
      this.cdn_type = var1;
   }

   public void setContent_length(long var1) {
      this.content_length = var1;
   }

   public void setDns(String var1) {
      this.dns = var1;
   }

   public void setDuration(long var1) {
      this.duration = var1;
   }

   public void setGroup(String var1) {
      this.group = var1;
   }

   public void setHost(String var1) {
      this.host = var1;
   }

   public void setHost_ip(String var1) {
      this.host_ip = var1;
   }

   public void setIdc(String var1) {
      this.idc = var1;
   }

   public void setIp(String var1) {
      this.ip = var1;
   }

   public void setLink(String var1) {
      this.link = var1;
   }

   public void setMedia(String var1) {
      this.media = var1;
   }

   public void setModel(String var1) {
      this.model = var1;
   }

   public void setNet_type(String var1) {
      this.net_type = var1;
   }

   public void setProtocol(String var1) {
      this.protocol = var1;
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

   public void setUid(String var1) {
      this.uid = var1;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("PlayReq{app='");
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
      var1.append(", media='");
      var1.append(this.media);
      var1.append('\'');
      var1.append(", link='");
      var1.append(this.link);
      var1.append('\'');
      var1.append(", cdn_type='");
      var1.append(this.cdn_type);
      var1.append('\'');
      var1.append(", group='");
      var1.append(this.group);
      var1.append('\'');
      var1.append(", host='");
      var1.append(this.host);
      var1.append('\'');
      var1.append(", idc='");
      var1.append(this.idc);
      var1.append('\'');
      var1.append(", dns='");
      var1.append(this.dns);
      var1.append('\'');
      var1.append(", host_ip='");
      var1.append(this.host_ip);
      var1.append('\'');
      var1.append(", net_type='");
      var1.append(this.net_type);
      var1.append('\'');
      var1.append(", protocol='");
      var1.append(this.protocol);
      var1.append('\'');
      var1.append(", cache='");
      var1.append(this.cache);
      var1.append('\'');
      var1.append(", duration=");
      var1.append(this.duration);
      var1.append(", content_length=");
      var1.append(this.content_length);
      var1.append(", bandwidth=");
      var1.append(this.bandwidth);
      var1.append(", buffer=");
      var1.append(this.buffer);
      var1.append('}');
      return var1.toString();
   }
}
