package com.titans.entity;

public class PlayInfo {
   int Status;
   String app_ctx;
   long archive_bytes;
   String auth;
   long buffer_bytes;
   long buffer_duration;
   String cache;
   String dashboard;
   long delay;
   String desc;
   long expire_bytes;
   long express;
   String format;
   long gop_duration;
   String group;
   long in_latency;
   String lang;
   String license;
   String live_pcdn_mode;
   String local_ip;
   String media;
   long media_duration;
   String media_encrypt;
   long media_spent;
   String media_url;
   long out_latency;
   long p2p_err;
   String p2p_mode;
   long peer_num;
   long play_duration;
   String play_url;
   String player;
   int priority;
   String program;
   String protocol;
   String quality;
   long recv30s;
   long recv_bytes;
   long recv_duration;
   long recv_peer_bytes;
   long recv_server_bytes;
   long recvx30s;
   long rtt;
   String rule_id_code;
   long schedule_spent;
   long send_peer_bytes;
   long send_player_bytes;
   int serial;
   String server_code;
   String slb_code;
   String snapinfo_url;
   String snapshot_queue;
   String snapshot_url;
   int source_count;
   String source_id_code;
   String source_url;
   int source_weight_in_use;
   String tag;
   long total_recv_peer_bytes;
   long total_recv_server_bytes;
   long total_send_peer_bytes;
   String trans_id;
   String user_id;
   String video_codec;

   public PlayInfo clonePlayInfo() {
      PlayInfo var1 = new PlayInfo();
      var1.program = this.program;
      var1.desc = this.desc;
      var1.media = this.media;
      var1.protocol = this.protocol;
      var1.format = this.format;
      var1.video_codec = this.video_codec;
      var1.player = this.player;
      var1.tag = this.tag;
      var1.source_url = this.source_url;
      var1.quality = this.quality;
      var1.lang = this.lang;
      var1.trans_id = this.trans_id;
      var1.media_url = this.media_url;
      var1.snapinfo_url = this.snapinfo_url;
      var1.snapshot_url = this.snapshot_url;
      var1.snapshot_queue = this.snapshot_queue;
      var1.auth = this.auth;
      var1.license = this.license;
      var1.slb_code = this.slb_code;
      var1.live_pcdn_mode = this.live_pcdn_mode;
      var1.server_code = this.server_code;
      var1.play_url = this.play_url;
      var1.app_ctx = this.app_ctx;
      var1.dashboard = this.dashboard;
      var1.group = this.group;
      var1.p2p_mode = this.p2p_mode;
      var1.user_id = this.user_id;
      var1.local_ip = this.local_ip;
      var1.media_encrypt = this.media_encrypt;
      var1.gop_duration = this.gop_duration;
      var1.source_count = this.source_count;
      var1.priority = this.priority;
      var1.serial = this.serial;
      var1.Status = this.Status;
      var1.schedule_spent = this.schedule_spent;
      var1.media_spent = this.media_spent;
      var1.media_duration = this.media_duration;
      var1.play_duration = this.play_duration;
      var1.recv_duration = this.recv_duration;
      var1.recv_bytes = this.recv_bytes;
      var1.archive_bytes = this.archive_bytes;
      var1.expire_bytes = this.expire_bytes;
      var1.recv30s = this.recv30s;
      var1.recvx30s = this.recvx30s;
      var1.express = this.express;
      var1.p2p_err = this.p2p_err;
      var1.recv_peer_bytes = this.recv_peer_bytes;
      var1.send_peer_bytes = this.send_peer_bytes;
      var1.send_player_bytes = this.send_player_bytes;
      var1.total_recv_peer_bytes = this.total_recv_peer_bytes;
      var1.total_send_peer_bytes = this.total_send_peer_bytes;
      var1.recv_server_bytes = this.recv_server_bytes;
      var1.total_recv_server_bytes = this.total_recv_server_bytes;
      var1.peer_num = this.peer_num;
      var1.buffer_duration = this.buffer_duration;
      var1.buffer_bytes = this.buffer_bytes;
      var1.in_latency = this.in_latency;
      var1.out_latency = this.out_latency;
      var1.rtt = this.rtt;
      var1.delay = this.delay;
      return var1;
   }

   public String getApp_ctx() {
      return this.app_ctx;
   }

   public long getArchive_bytes() {
      return this.archive_bytes;
   }

   public String getAuth() {
      return this.auth;
   }

   public long getBuffer_bytes() {
      return this.buffer_bytes;
   }

   public long getBuffer_duration() {
      return this.buffer_duration;
   }

   public String getCache() {
      return this.cache;
   }

   public String getDashboard() {
      return this.dashboard;
   }

   public long getDelay() {
      return this.delay;
   }

   public String getDesc() {
      return this.desc;
   }

   public long getExpire_bytes() {
      return this.expire_bytes;
   }

   public long getExpress() {
      return this.express;
   }

   public String getFormat() {
      return this.format;
   }

   public long getGop_duration() {
      return this.gop_duration;
   }

   public String getGroup() {
      return this.group;
   }

   public long getIn_latency() {
      return this.in_latency;
   }

   public String getLang() {
      return this.lang;
   }

   public String getLicense() {
      return this.license;
   }

   public String getLive_pcdn_mode() {
      return this.live_pcdn_mode;
   }

   public String getLocal_ip() {
      return this.local_ip;
   }

   public String getMedia() {
      return this.media;
   }

   public long getMedia_duration() {
      return this.media_duration;
   }

   public String getMedia_encrypt() {
      return this.media_encrypt;
   }

   public long getMedia_spent() {
      return this.media_spent;
   }

   public String getMedia_url() {
      return this.media_url;
   }

   public long getOut_latency() {
      return this.out_latency;
   }

   public long getP2p_err() {
      return this.p2p_err;
   }

   public String getP2p_mode() {
      return this.p2p_mode;
   }

   public long getPeer_num() {
      return this.peer_num;
   }

   public long getPlay_duration() {
      return this.play_duration;
   }

   public String getPlay_url() {
      return this.play_url;
   }

   public String getPlayer() {
      return this.player;
   }

   public int getPriority() {
      return this.priority;
   }

   public String getProgram() {
      return this.program;
   }

   public String getProtocol() {
      return this.protocol;
   }

   public String getQuality() {
      return this.quality;
   }

   public long getRecv30s() {
      return this.recv30s;
   }

   public long getRecv_bytes() {
      return this.recv_bytes;
   }

   public long getRecv_duration() {
      return this.recv_duration;
   }

   public long getRecv_peer_bytes() {
      return this.recv_peer_bytes;
   }

   public long getRecv_server_bytes() {
      return this.recv_server_bytes;
   }

   public long getRecvx30s() {
      return this.recvx30s;
   }

   public long getRtt() {
      return this.rtt;
   }

   public String getRule_id_code() {
      return this.rule_id_code;
   }

   public long getSchedule_spent() {
      return this.schedule_spent;
   }

   public long getSend_peer_bytes() {
      return this.send_peer_bytes;
   }

   public long getSend_player_bytes() {
      return this.send_player_bytes;
   }

   public int getSerial() {
      return this.serial + 1;
   }

   public String getServer_code() {
      return this.server_code;
   }

   public String getSlb_code() {
      return this.slb_code;
   }

   public String getSnapinfo_url() {
      return this.snapinfo_url;
   }

   public String getSnapshot_queue() {
      return this.snapshot_queue;
   }

   public String getSnapshot_url() {
      return this.snapshot_url;
   }

   public int getSource_count() {
      return this.source_count;
   }

   public String getSource_id_code() {
      return this.source_id_code;
   }

   public String getSource_url() {
      return this.source_url;
   }

   public int getSource_weight_in_use() {
      return this.source_weight_in_use;
   }

   public int getStatus() {
      return this.Status;
   }

   public String getTag() {
      return this.tag;
   }

   public long getTotal_recv_peer_bytes() {
      return this.total_recv_peer_bytes;
   }

   public long getTotal_recv_server_bytes() {
      return this.total_recv_server_bytes;
   }

   public long getTotal_send_peer_bytes() {
      return this.total_send_peer_bytes;
   }

   public String getTrans_id() {
      return this.trans_id;
   }

   public String getUser_id() {
      return this.user_id;
   }

   public String getVideo_codec() {
      return this.video_codec;
   }

   public void setApp_ctx(String var1) {
      this.app_ctx = var1;
   }

   public void setArchive_bytes(long var1) {
      this.archive_bytes = var1;
   }

   public void setAuth(String var1) {
      this.auth = var1;
   }

   public void setBuffer_bytes(long var1) {
      this.buffer_bytes = var1;
   }

   public void setBuffer_duration(long var1) {
      this.buffer_duration = var1;
   }

   public void setCache(String var1) {
      this.cache = var1;
   }

   public void setDashboard(String var1) {
      this.dashboard = var1;
   }

   public void setDelay(long var1) {
      this.delay = var1;
   }

   public void setDesc(String var1) {
      this.desc = var1;
   }

   public void setExpire_bytes(long var1) {
      this.expire_bytes = var1;
   }

   public void setExpress(int var1) {
      this.express = var1;
   }

   public void setExpress(long var1) {
      this.express = var1;
   }

   public void setFormat(String var1) {
      this.format = var1;
   }

   public void setGop_duration(long var1) {
      this.gop_duration = var1;
   }

   public void setGroup(String var1) {
      this.group = var1;
   }

   public void setIn_latency(long var1) {
      this.in_latency = var1;
   }

   public void setLang(String var1) {
      this.lang = var1;
   }

   public void setLicense(String var1) {
      this.license = var1;
   }

   public void setLive_pcdn_mode(String var1) {
      this.live_pcdn_mode = var1;
   }

   public void setLocal_ip(String var1) {
      this.local_ip = var1;
   }

   public void setMedia(String var1) {
      this.media = var1;
   }

   public void setMedia_duration(long var1) {
      this.media_duration = var1;
   }

   public void setMedia_encrypt(String var1) {
      this.media_encrypt = var1;
   }

   public void setMedia_spent(long var1) {
      this.media_spent = var1;
   }

   public void setMedia_url(String var1) {
      this.media_url = var1;
   }

   public void setOut_latency(long var1) {
      this.out_latency = var1;
   }

   public void setP2p_err(long var1) {
      this.p2p_err = var1;
   }

   public void setP2p_mode(String var1) {
      this.p2p_mode = var1;
   }

   public void setPeer_num(long var1) {
      this.peer_num = var1;
   }

   public void setPlay_duration(long var1) {
      this.play_duration = var1;
   }

   public void setPlay_url(String var1) {
      this.play_url = var1;
   }

   public void setPlayer(String var1) {
      this.player = var1;
   }

   public void setPriority(int var1) {
      this.priority = var1;
   }

   public void setProgram(String var1) {
      this.program = var1;
   }

   public void setProtocol(String var1) {
      this.protocol = var1;
   }

   public void setQuality(String var1) {
      this.quality = var1;
   }

   public void setRecv30s(long var1) {
      this.recv30s = var1;
   }

   public void setRecv_bytes(long var1) {
      this.recv_bytes = var1;
   }

   public void setRecv_duration(long var1) {
      this.recv_duration = var1;
   }

   public void setRecv_peer_bytes(long var1) {
      this.recv_peer_bytes = var1;
   }

   public void setRecv_server_bytes(long var1) {
      this.recv_server_bytes = var1;
   }

   public void setRecvx30s(long var1) {
      this.recvx30s = var1;
   }

   public void setRtt(long var1) {
      this.rtt = var1;
   }

   public void setRule_id_code(String var1) {
      this.rule_id_code = var1;
   }

   public void setSchedule_spent(long var1) {
      this.schedule_spent = var1;
   }

   public void setSend_peer_bytes(long var1) {
      this.send_peer_bytes = var1;
   }

   public void setSend_player_bytes(long var1) {
      this.send_player_bytes = var1;
   }

   public void setSerial(int var1) {
      this.serial = var1;
   }

   public void setServer_code(String var1) {
      this.server_code = var1;
   }

   public void setSlb_code(String var1) {
      this.slb_code = var1;
   }

   public void setSnapinfo_url(String var1) {
      this.snapinfo_url = var1;
   }

   public void setSnapshot_queue(String var1) {
      this.snapshot_queue = var1;
   }

   public void setSnapshot_url(String var1) {
      this.snapshot_url = var1;
   }

   public void setSource_count(int var1) {
      this.source_count = var1;
   }

   public void setSource_id_code(String var1) {
      this.source_id_code = var1;
   }

   public void setSource_url(String var1) {
      this.source_url = var1;
   }

   public void setSource_weights_in_use(int var1) {
      this.source_weight_in_use = var1;
   }

   public void setStatus(int var1) {
      this.Status = var1;
   }

   public void setTag(String var1) {
      this.tag = var1;
   }

   public void setTotal_recv_peer_bytes(long var1) {
      this.total_recv_peer_bytes = var1;
   }

   public void setTotal_recv_server_bytes(long var1) {
      this.total_recv_server_bytes = var1;
   }

   public void setTotal_send_peer_bytes(long var1) {
      this.total_send_peer_bytes = var1;
   }

   public void setTrans_id(String var1) {
      this.trans_id = var1;
   }

   public void setUser_id(String var1) {
      this.user_id = var1;
   }

   public void setVideo_codec(String var1) {
      this.video_codec = var1;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("PlayInfo{program='");
      var1.append(this.program);
      var1.append('\'');
      var1.append(", desc='");
      var1.append(this.desc);
      var1.append('\'');
      var1.append(", media='");
      var1.append(this.media);
      var1.append('\'');
      var1.append(", protocol='");
      var1.append(this.protocol);
      var1.append('\'');
      var1.append(", format='");
      var1.append(this.format);
      var1.append('\'');
      var1.append(", video_codec='");
      var1.append(this.video_codec);
      var1.append('\'');
      var1.append(", player='");
      var1.append(this.player);
      var1.append('\'');
      var1.append(", tag='");
      var1.append(this.tag);
      var1.append('\'');
      var1.append(", source_url='");
      var1.append(this.source_url);
      var1.append('\'');
      var1.append(", quality='");
      var1.append(this.quality);
      var1.append('\'');
      var1.append(", lang='");
      var1.append(this.lang);
      var1.append('\'');
      var1.append(", trans_id='");
      var1.append(this.trans_id);
      var1.append('\'');
      var1.append(", media_url='");
      var1.append(this.media_url);
      var1.append('\'');
      var1.append(", snapinfo_url='");
      var1.append(this.snapinfo_url);
      var1.append('\'');
      var1.append(", snapshot_url='");
      var1.append(this.snapshot_url);
      var1.append('\'');
      var1.append(", snapshot_queue='");
      var1.append(this.snapshot_queue);
      var1.append('\'');
      var1.append(", auth='");
      var1.append(this.auth);
      var1.append('\'');
      var1.append(", license='");
      var1.append(this.license);
      var1.append('\'');
      var1.append(", slb_code='");
      var1.append(this.slb_code);
      var1.append('\'');
      var1.append(", live_pcdn_mode='");
      var1.append(this.live_pcdn_mode);
      var1.append('\'');
      var1.append(", server_code='");
      var1.append(this.server_code);
      var1.append('\'');
      var1.append(", play_url='");
      var1.append(this.play_url);
      var1.append('\'');
      var1.append(", app_ctx='");
      var1.append(this.app_ctx);
      var1.append('\'');
      var1.append(", dashboard='");
      var1.append(this.dashboard);
      var1.append('\'');
      var1.append(", group='");
      var1.append(this.group);
      var1.append('\'');
      var1.append(", p2p_mode='");
      var1.append(this.p2p_mode);
      var1.append('\'');
      var1.append(", user_id='");
      var1.append(this.user_id);
      var1.append('\'');
      var1.append(", local_ip='");
      var1.append(this.local_ip);
      var1.append('\'');
      var1.append(", media_encrypt='");
      var1.append(this.media_encrypt);
      var1.append('\'');
      var1.append(", gop_duration=");
      var1.append(this.gop_duration);
      var1.append(", source_count=");
      var1.append(this.source_count);
      var1.append(", priority=");
      var1.append(this.priority);
      var1.append(", serial=");
      var1.append(this.serial);
      var1.append(", Status=");
      var1.append(this.Status);
      var1.append(", schedule_spent=");
      var1.append(this.schedule_spent);
      var1.append(", media_spent=");
      var1.append(this.media_spent);
      var1.append(", media_duration=");
      var1.append(this.media_duration);
      var1.append(", play_duration=");
      var1.append(this.play_duration);
      var1.append(", recv_duration=");
      var1.append(this.recv_duration);
      var1.append(", recv_bytes=");
      var1.append(this.recv_bytes);
      var1.append(", archive_bytes=");
      var1.append(this.archive_bytes);
      var1.append(", expire_bytes=");
      var1.append(this.expire_bytes);
      var1.append(", recv30s=");
      var1.append(this.recv30s);
      var1.append(", recvx30s=");
      var1.append(this.recvx30s);
      var1.append(", express=");
      var1.append(this.express);
      var1.append(", p2p_err=");
      var1.append(this.p2p_err);
      var1.append(", recv_peer_bytes=");
      var1.append(this.recv_peer_bytes);
      var1.append(", send_peer_bytes=");
      var1.append(this.send_peer_bytes);
      var1.append(", send_player_bytes=");
      var1.append(this.send_player_bytes);
      var1.append(", total_recv_peer_bytes=");
      var1.append(this.total_recv_peer_bytes);
      var1.append(", total_send_peer_bytes=");
      var1.append(this.total_send_peer_bytes);
      var1.append(", recv_server_bytes=");
      var1.append(this.recv_server_bytes);
      var1.append(", total_recv_server_bytes=");
      var1.append(this.total_recv_server_bytes);
      var1.append(", peer_num=");
      var1.append(this.peer_num);
      var1.append(", buffer_duration=");
      var1.append(this.buffer_duration);
      var1.append(", buffer_bytes=");
      var1.append(this.buffer_bytes);
      var1.append(", in_latency=");
      var1.append(this.in_latency);
      var1.append(", out_latency=");
      var1.append(this.out_latency);
      var1.append(", rtt=");
      var1.append(this.rtt);
      var1.append(", cache=");
      var1.append(this.cache);
      var1.append(", source_id_code=");
      var1.append(this.source_id_code);
      var1.append(", rule_id_code=");
      var1.append(this.rule_id_code);
      var1.append(", source_weights_in_use=");
      var1.append(this.source_weight_in_use);
      var1.append('}');
      return var1.toString();
   }
}
