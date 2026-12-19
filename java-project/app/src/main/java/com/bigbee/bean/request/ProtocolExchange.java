package com.bigbee.bean.request;

public class ProtocolExchange {
   long bit_rate;
   String buss;
   long cache;
   long cdp_band;
   long cdp_len;
   long data_already;
   String format;
   long interval;
   int loss_rate;
   String media;
   String net_type;
   String protocol;
   String quality;
   long rtt;
   long rtt_jitter;
   long server_sendbuf_len;
   long server_upband;
   long start_moment;
   long tcp_band;
   long tcp_len;

   public long getBit_rate() {
      return this.bit_rate;
   }

   public String getBuss() {
      return this.buss;
   }

   public long getCache() {
      return this.cache;
   }

   public long getCdp_band() {
      return this.cdp_band;
   }

   public long getCdp_len() {
      return this.cdp_len;
   }

   public long getData_already() {
      return this.data_already;
   }

   public String getFormat() {
      return this.format;
   }

   public long getInterval() {
      return this.interval;
   }

   public int getLoss_rate() {
      return this.loss_rate;
   }

   public String getMedia() {
      return this.media;
   }

   public String getNet_type() {
      return this.net_type;
   }

   public String getProtocol() {
      return this.protocol;
   }

   public String getQuality() {
      return this.quality;
   }

   public long getRtt() {
      return this.rtt;
   }

   public long getRtt_jitter() {
      return this.rtt_jitter;
   }

   public long getServer_sendbuf_len() {
      return this.server_sendbuf_len;
   }

   public long getServer_upband() {
      return this.server_upband;
   }

   public long getStart_moment() {
      return this.start_moment;
   }

   public long getTcp_band() {
      return this.tcp_band;
   }

   public long getTcp_len() {
      return this.tcp_len;
   }

   public void setBit_rate(long var1) {
      this.bit_rate = var1;
   }

   public void setBuss(String var1) {
      this.buss = var1;
   }

   public void setCache(long var1) {
      this.cache = var1;
   }

   public void setCdp_band(long var1) {
      this.cdp_band = var1;
   }

   public void setCdp_len(long var1) {
      this.cdp_len = var1;
   }

   public void setData_already(long var1) {
      this.data_already = var1;
   }

   public void setFormat(String var1) {
      this.format = var1;
   }

   public void setInterval(long var1) {
      this.interval = var1;
   }

   public void setLoss_rate(int var1) {
      this.loss_rate = var1;
   }

   public void setMedia(String var1) {
      this.media = var1;
   }

   public void setNet_type(String var1) {
      this.net_type = var1;
   }

   public void setProtocol(String var1) {
      this.protocol = var1;
   }

   public void setQuality(String var1) {
      this.quality = var1;
   }

   public void setRtt(long var1) {
      this.rtt = var1;
   }

   public void setRtt_jitter(int var1) {
      this.rtt_jitter = var1;
   }

   public void setServer_sendbuf_len(long var1) {
      this.server_sendbuf_len = var1;
   }

   public void setServer_upband(long var1) {
      this.server_upband = var1;
   }

   public void setStart_moment(long var1) {
      this.start_moment = var1;
   }

   public void setTcp_band(long var1) {
      this.tcp_band = var1;
   }

   public void setTcp_len(long var1) {
      this.tcp_len = var1;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("ProtocolExchange{start_moment=");
      var1.append(this.start_moment);
      var1.append(", buss='");
      var1.append(this.buss);
      var1.append('\'');
      var1.append(", media='");
      var1.append(this.media);
      var1.append('\'');
      var1.append(", quality='");
      var1.append(this.quality);
      var1.append('\'');
      var1.append(", format='");
      var1.append(this.format);
      var1.append('\'');
      var1.append(", bit_rate=");
      var1.append(this.bit_rate);
      var1.append(", cache=");
      var1.append(this.cache);
      var1.append(", net_type='");
      var1.append(this.net_type);
      var1.append('\'');
      var1.append(", interval=");
      var1.append(this.interval);
      var1.append(", protocol='");
      var1.append(this.protocol);
      var1.append('\'');
      var1.append(", tcp_band=");
      var1.append(this.tcp_band);
      var1.append(", cdp_band=");
      var1.append(this.cdp_band);
      var1.append(", rtt=");
      var1.append(this.rtt);
      var1.append(", rtt_jitter=");
      var1.append(this.rtt_jitter);
      var1.append(", loss_rate=");
      var1.append(this.loss_rate);
      var1.append(", server_upband=");
      var1.append(this.server_upband);
      var1.append(", server_sendbuf_len=");
      var1.append(this.server_sendbuf_len);
      var1.append(",data_already=");
      var1.append(this.data_already);
      var1.append(",tcp_len=");
      var1.append(this.tcp_len);
      var1.append(",cdp_len=");
      var1.append(this.cdp_len);
      var1.append('}');
      return var1.toString();
   }
}
