package com.live.db;

import java.io.Serializable;
import java.util.List;
import ne.k;
import org.xutils.db.annotation.Column;
import org.xutils.db.annotation.Table;

@Table(name = "ChannelList")
public final class ChannelList implements Serializable {
   private final String TAG = "ChannelList";
   @Column(name = "alias")
   private String alias;
   @Column(isId = true, name = "channelCode")
   private String channelCode;
   @Column(name = "channelNumber")
   private int channelNumber;
   @Column(name = "collectionTime")
   private long collectionTime;
   @Column(name = "eventKey")
   private String eventKey;
   @Column(name = "index")
   private int index;
   @Column(name = "keyWords")
   private String keyWords;
   private List<LiveAddressList> liveAddressList;
   @Column(name = "locked_end_time")
   private String locked_end_time = "";
   @Column(name = "locked_start_time")
   private String locked_start_time;
   @Column(name = "locked_time_zone")
   private String locked_time_zone = "";
   @Column(name = "name")
   private String name;
   @Column(name = "page")
   private int page;
   @Column(name = "posterUrl")
   private String posterUrl;
   @Column(name = "program_state")
   private int program_state;
   @Column(name = "quality")
   private String quality;
   @Column(name = "restricted")
   private String restricted;
   @Column(name = "supportBusiness")
   private String supportBusiness;
   private String supportVideoType;

   public ChannelList() {
      this.locked_start_time = "";
   }

   public final String getAlias() {
      return this.alias;
   }

   public final String getChannelCode() {
      return this.channelCode;
   }

   public final int getChannelNumber() {
      return this.channelNumber;
   }

   public final long getCollectionTime() {
      return this.collectionTime;
   }

   public final String getEventKey() {
      return this.eventKey;
   }

   public final int getIndex() {
      return this.index;
   }

   public final String getKeyWords() {
      return this.keyWords;
   }

   public final List<LiveAddressList> getLiveAddressList() {
      return this.liveAddressList;
   }

   public final String getLocked_end_time() {
      return this.locked_end_time;
   }

   public final String getLocked_start_time() {
      return this.locked_start_time;
   }

   public final String getLocked_time_zone() {
      return this.locked_time_zone;
   }

   public final String getName() {
      return this.name;
   }

   public final int getPage() {
      return this.page;
   }

   public final String getPosterUrl() {
      return this.posterUrl;
   }

   public final int getProgram_state() {
      return this.program_state;
   }

   public final String getQuality() {
      return this.quality;
   }

   public final String getRestricted() {
      return this.restricted;
   }

   public final String getSupportBusiness() {
      return this.supportBusiness;
   }

   public final String getSupportVideoType() {
      return this.supportVideoType;
   }

   public final String getTAG() {
      return this.TAG;
   }

   public final void setAlias(String var1) {
      this.alias = var1;
   }

   public final void setChannelCode(String var1) {
      this.channelCode = var1;
   }

   public final void setChannelNumber(int var1) {
      this.channelNumber = var1;
   }

   public final void setCollectionTime(long var1) {
      this.collectionTime = var1;
   }

   public final void setEventKey(String var1) {
      this.eventKey = var1;
   }

   public final void setIndex(int var1) {
      this.index = var1;
   }

   public final void setKeyWords(String var1) {
      this.keyWords = var1;
   }

   public final void setLiveAddressList(List<LiveAddressList> var1) {
      this.liveAddressList = var1;
   }

   public final void setLocked_end_time(String var1) {
      k.f(var1, "<set-?>");
      this.locked_end_time = var1;
   }

   public final void setLocked_start_time(String var1) {
      k.f(var1, "<set-?>");
      this.locked_start_time = var1;
   }

   public final void setLocked_time_zone(String var1) {
      k.f(var1, "<set-?>");
      this.locked_time_zone = var1;
   }

   public final void setName(String var1) {
      this.name = var1;
   }

   public final void setPage(int var1) {
      this.page = var1;
   }

   public final void setPosterUrl(String var1) {
      this.posterUrl = var1;
   }

   public final void setProgram_state(int var1) {
      this.program_state = var1;
   }

   public final void setQuality(String var1) {
      this.quality = var1;
   }

   public final void setRestricted(String var1) {
      this.restricted = var1;
   }

   public final void setSupportBusiness(String var1) {
      this.supportBusiness = var1;
   }

   public final void setSupportVideoType(String var1) {
      this.supportVideoType = var1;
   }
}
