package com.live.db;

import java.io.Serializable;
import java.util.List;
import org.xutils.db.annotation.Column;
import org.xutils.db.annotation.Table;

@Table(name = "LiveAddressList")
public final class LiveAddressList implements Serializable {
   @Column(name = "audioType")
   private String audioType;
   @Column(name = "bitRateType")
   private String bitRateType;
   @Column(name = "cdnType")
   private String cdnType;
   @Column(isId = true, name = "channelCode")
   private String channelCode;
   @Column(name = "encodeFormat")
   private String encodeFormat;
   @Column(name = "playCode")
   private String playCode;
   @Column(name = "playUrl")
   private String playUrl;
   private List<String> playUrlList;
   @Column(name = "quality")
   private String quality;
   @Column(name = "urlInvalidTime")
   private String urlInvalidTime;

   public final String getAudioType() {
      return this.audioType;
   }

   public final String getBitRateType() {
      return this.bitRateType;
   }

   public final String getCdnType() {
      return this.cdnType;
   }

   public final String getChannelCode() {
      return this.channelCode;
   }

   public final String getEncodeFormat() {
      return this.encodeFormat;
   }

   public final String getPlayCode() {
      return this.playCode;
   }

   public final String getPlayUrl() {
      return this.playUrl;
   }

   public final List<String> getPlayUrlList() {
      return this.playUrlList;
   }

   public final String getQuality() {
      return this.quality;
   }

   public final String getUrlInvalidTime() {
      return this.urlInvalidTime;
   }

   public final void setAudioType(String var1) {
      this.audioType = var1;
   }

   public final void setBitRateType(String var1) {
      this.bitRateType = var1;
   }

   public final void setCdnType(String var1) {
      this.cdnType = var1;
   }

   public final void setChannelCode(String var1) {
      this.channelCode = var1;
   }

   public final void setEncodeFormat(String var1) {
      this.encodeFormat = var1;
   }

   public final void setPlayCode(String var1) {
      this.playCode = var1;
   }

   public final void setPlayUrl(String var1) {
      this.playUrl = var1;
   }

   public final void setPlayUrlList(List<String> var1) {
      this.playUrlList = var1;
   }

   public final void setQuality(String var1) {
      this.quality = var1;
   }

   public final void setUrlInvalidTime(String var1) {
      this.urlInvalidTime = var1;
   }
}
