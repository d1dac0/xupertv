package com.titan.ranger.bean.report;

public class PlayProgram {
   String app;
   String app_ver;
   String buss;
   long caton_count;
   long caton_duration;
   String cause;
   long duration;
   String episode;
   String from;
   int instance;
   String ip;
   String mac;
   long media_duration;
   String model;
   long prepare_spent;
   String program;
   String route_mac;
   String session;
   String sn;
   long start;
   long switch_count;
   String sys_ver;
   String titan_ver;
   String title;
   String uid;

   public String getApp() {
      return this.app;
   }

   public String getApp_ver() {
      return this.app_ver;
   }

   public String getBuss() {
      return this.buss;
   }

   public long getCaton_count() {
      return this.caton_count;
   }

   public long getCaton_duration() {
      return this.caton_duration;
   }

   public String getCause() {
      return this.cause;
   }

   public long getDuration() {
      return this.duration;
   }

   public String getEpisode() {
      return this.episode;
   }

   public String getFrom() {
      return this.from;
   }

   public int getInstance() {
      return this.instance;
   }

   public String getIp() {
      return this.ip;
   }

   public String getMac() {
      return this.mac;
   }

   public long getMedia_duration() {
      return this.media_duration;
   }

   public String getModel() {
      return this.model;
   }

   public long getPrepare_spent() {
      return this.prepare_spent;
   }

   public String getProgram() {
      return this.program;
   }

   public String getRoute_mac() {
      return this.route_mac;
   }

   public String getSession() {
      return this.session;
   }

   public String getSn() {
      return this.sn;
   }

   public long getStart() {
      return this.start;
   }

   public long getSwitch_count() {
      return this.switch_count;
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

   public String getUid() {
      return this.uid;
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

   public void setCaton_count(long var1) {
      this.caton_count = var1;
   }

   public void setCaton_duration(long var1) {
      this.caton_duration = var1;
   }

   public void setCause(String var1) {
      this.cause = var1;
   }

   public void setDuration(long var1) {
      this.duration = var1;
   }

   public void setEpisode(String var1) {
      this.episode = var1;
   }

   public void setFrom(String var1) {
      this.from = var1;
   }

   public void setInstance(int var1) {
      this.instance = var1;
   }

   public void setIp(String var1) {
      this.ip = var1;
   }

   public void setMac(String var1) {
      this.mac = var1;
   }

   public void setMedia_duration(long var1) {
      this.media_duration = var1;
   }

   public void setModel(String var1) {
      this.model = var1;
   }

   public void setPrepare_spent(long var1) {
      this.prepare_spent = var1;
   }

   public void setProgram(String var1) {
      this.program = var1;
   }

   public void setRoute_mac(String var1) {
      this.route_mac = var1;
   }

   public void setSession(String var1) {
      this.session = var1;
   }

   public void setSn(String var1) {
      this.sn = var1;
   }

   public void setStart(long var1) {
      this.start = var1;
   }

   public void setSwitch_count(long var1) {
      this.switch_count = var1;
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

   public void setUid(String var1) {
      this.uid = var1;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("PlayProgram{app='");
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
      var1.append(", mac='");
      var1.append(this.mac);
      var1.append('\'');
      var1.append(", route_mac='");
      var1.append(this.route_mac);
      var1.append('\'');
      var1.append(", instance=");
      var1.append(this.instance);
      var1.append(", program='");
      var1.append(this.program);
      var1.append('\'');
      var1.append(", title='");
      var1.append(this.title);
      var1.append('\'');
      var1.append(", episode='");
      var1.append(this.episode);
      var1.append('\'');
      var1.append(", buss='");
      var1.append(this.buss);
      var1.append('\'');
      var1.append(", session='");
      var1.append(this.session);
      var1.append('\'');
      var1.append(", cause='");
      var1.append(this.cause);
      var1.append('\'');
      var1.append(", from='");
      var1.append(this.from);
      var1.append('\'');
      var1.append(", duration=");
      var1.append(this.duration);
      var1.append(", start=");
      var1.append(this.start);
      var1.append(", switch_count=");
      var1.append(this.switch_count);
      var1.append(", media_duration=");
      var1.append(this.media_duration);
      var1.append(", prepare_spent=");
      var1.append(this.prepare_spent);
      var1.append(", caton_count=");
      var1.append(this.caton_count);
      var1.append(", caton_duration=");
      var1.append(this.caton_duration);
      var1.append('}');
      return var1.toString();
   }
}
