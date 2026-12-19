package com.bigbee.bean.request;

public class PlayFile {
   String app;
   String app_ver;
   String buss;
   long caton_count;
   long caton_duration;
   long duration;
   long err;
   String from;
   String ip;
   String media;
   String model;
   String net_type;
   String player;
   long player_repeat_req_count;
   long player_reset_count;
   long prepare_spent;
   String program;
   long read_cache_bytes;
   long recv_cache_bytes;
   long recv_origin_cdp_bytes;
   long recv_origin_tcp_bytes;
   long recv_peer_bytes;
   long send_peer_bytes;
   String sn;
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

   public long getDuration() {
      return this.duration;
   }

   public long getErr() {
      return this.err;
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

   public String getNet_type() {
      return this.net_type;
   }

   public String getPlayer() {
      return this.player;
   }

   public long getPlayer_repeat_req_count() {
      return this.player_repeat_req_count;
   }

   public long getPlayer_reset_count() {
      return this.player_reset_count;
   }

   public long getPrepare_spent() {
      return this.prepare_spent;
   }

   public String getProgram() {
      return this.program;
   }

   public long getRead_cache_bytes() {
      return this.read_cache_bytes;
   }

   public long getRecv_cache_bytes() {
      return this.recv_cache_bytes;
   }

   public long getRecv_origin_cdp_bytes() {
      return this.recv_origin_cdp_bytes;
   }

   public long getRecv_origin_tcp_bytes() {
      return this.recv_origin_tcp_bytes;
   }

   public long getRecv_peer_bytes() {
      return this.recv_peer_bytes;
   }

   public long getSend_peer_bytes() {
      return this.send_peer_bytes;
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

   public void setDuration(long var1) {
      this.duration = var1;
   }

   public void setErr(long var1) {
      this.err = var1;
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

   public void setNet_type(String var1) {
      this.net_type = var1;
   }

   public void setPlayer(String var1) {
      this.player = var1;
   }

   public void setPlayer_repeat_req_count(long var1) {
      this.player_repeat_req_count = var1;
   }

   public void setPlayer_reset_count(long var1) {
      this.player_reset_count = var1;
   }

   public void setPrepare_spent(long var1) {
      this.prepare_spent = var1;
   }

   public void setProgram(String var1) {
      this.program = var1;
   }

   public void setRead_cache_bytes(long var1) {
      this.read_cache_bytes = var1;
   }

   public void setRecv_cache_bytes(long var1) {
      this.recv_cache_bytes = var1;
   }

   public void setRecv_origin_cdp_bytes(long var1) {
      this.recv_origin_cdp_bytes = var1;
   }

   public void setRecv_origin_tcp_bytes(long var1) {
      this.recv_origin_tcp_bytes = var1;
   }

   public void setRecv_peer_bytes(long var1) {
      this.recv_peer_bytes = var1;
   }

   public void setSend_peer_bytes(long var1) {
      this.send_peer_bytes = var1;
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

   public void setUid(String var1) {
      this.uid = var1;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("PlayFile{app='");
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
      var1.append(", duration=");
      var1.append(this.duration);
      var1.append(", player='");
      var1.append(this.player);
      var1.append('\'');
      var1.append(", prepare_spent=");
      var1.append(this.prepare_spent);
      var1.append(", caton_count=");
      var1.append(this.caton_count);
      var1.append(", caton_duration=");
      var1.append(this.caton_duration);
      var1.append(", net_type='");
      var1.append(this.net_type);
      var1.append('\'');
      var1.append(", err=");
      var1.append(this.err);
      var1.append(", player_reset_count=");
      var1.append(this.player_reset_count);
      var1.append(", recv_cache_bytes=");
      var1.append(this.recv_cache_bytes);
      var1.append(", recv_peer_bytes=");
      var1.append(this.recv_peer_bytes);
      var1.append(", recv_origin_tcp_bytes=");
      var1.append(this.recv_origin_tcp_bytes);
      var1.append(", recv_origin_cdp_bytes=");
      var1.append(this.recv_origin_cdp_bytes);
      var1.append(", read_cache_bytes=");
      var1.append(this.read_cache_bytes);
      var1.append(", send_peer_bytes=");
      var1.append(this.send_peer_bytes);
      var1.append(", player_repeat_req_count=");
      var1.append(this.player_repeat_req_count);
      var1.append('}');
      return var1.toString();
   }
}
