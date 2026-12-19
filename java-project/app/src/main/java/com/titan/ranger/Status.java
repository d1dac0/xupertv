package com.titan.ranger;

import java.util.List;

public class Status {
   long buffer;
   String buss;
   String format;
   String host;
   long latency;
   List<String> links;
   String media;
   long media_buffer;
   String play_url;
   String program;
   String snapinfo_url;
   String snapshot_url;
   String title;
   boolean url_modified;

   public long getBuffer() {
      return this.buffer;
   }

   public String getBuss() {
      return this.buss;
   }

   public String getFormat() {
      return this.format;
   }

   public String getHost() {
      return this.host;
   }

   public long getLatency() {
      return this.latency;
   }

   public List<String> getLinks() {
      return this.links;
   }

   public String getMedia() {
      return this.media;
   }

   public long getMedia_buffer() {
      return this.media_buffer;
   }

   public String getPlay_url() {
      return this.play_url;
   }

   public String getProgram() {
      return this.program;
   }

   public String getSnapinfo_url() {
      return this.snapinfo_url;
   }

   public String getSnapshot_url() {
      return this.snapshot_url;
   }

   public String getTitle() {
      return this.title;
   }

   public boolean isUrl_modified() {
      return this.url_modified;
   }

   public void setBuffer(long var1) {
      this.buffer = var1;
   }

   public void setBuss(String var1) {
      this.buss = var1;
   }

   public void setFormat(String var1) {
      this.format = var1;
   }

   public void setHost(String var1) {
      this.host = var1;
   }

   public void setLatency(int var1) {
      this.latency = var1;
   }

   public void setLinks(List<String> var1) {
      this.links = var1;
   }

   public void setMedia(String var1) {
      this.media = var1;
   }

   public void setMedia_buffer(long var1) {
      this.media_buffer = var1;
   }

   public void setPlay_url(String var1) {
      this.play_url = var1;
   }

   public void setProgram(String var1) {
      this.program = var1;
   }

   public void setSnapinfo_url(String var1) {
      this.snapinfo_url = var1;
   }

   public void setSnapshot_url(String var1) {
      this.snapshot_url = var1;
   }

   public void setTitle(String var1) {
      this.title = var1;
   }

   public void setUrl_modified(boolean var1) {
      this.url_modified = var1;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("Status{program='");
      var1.append(this.program);
      var1.append('\'');
      var1.append(", buss='");
      var1.append(this.buss);
      var1.append('\'');
      var1.append(", title='");
      var1.append(this.title);
      var1.append('\'');
      var1.append(", media='");
      var1.append(this.media);
      var1.append('\'');
      var1.append(", links=");
      var1.append(this.links);
      var1.append(", latency=");
      var1.append(this.latency);
      var1.append(", buffer=");
      var1.append(this.buffer);
      var1.append(", play_url='");
      var1.append(this.play_url);
      var1.append('\'');
      var1.append(", snapshot_url='");
      var1.append(this.snapshot_url);
      var1.append('\'');
      var1.append(", snapinfo_url='");
      var1.append(this.snapinfo_url);
      var1.append('\'');
      var1.append(", host='");
      var1.append(this.host);
      var1.append('\'');
      var1.append(", url_modified=");
      var1.append(this.url_modified);
      var1.append(", format='");
      var1.append(this.format);
      var1.append('\'');
      var1.append(", media_buffer=");
      var1.append(this.media_buffer);
      var1.append('}');
      return var1.toString();
   }
}
