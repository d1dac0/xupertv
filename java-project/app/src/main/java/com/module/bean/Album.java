package com.module.bean;

import java.io.Serializable;
import org.xutils.db.annotation.Column;
import org.xutils.db.annotation.Table;

@Table(name = "Album_2_0")
public class Album implements Serializable {
   @Column(name = "albumBackgroud")
   private String albumBackgroud;
   @Column(name = "albumPic")
   private String albumPic;
   @Column(name = "albumState")
   private int albumState;
   @Column(name = "albumTitle")
   private String albumTitle;
   @Column(name = "albumType")
   private String albumType;
   @Column(name = "alias")
   private String alias;
   @Column(name = "collectionTime")
   private int collectionTime;
   @Column(name = "contentId")
   private String contentId;
   @Column(name = "contentType")
   private String contentType;
   @Column(name = "decplayIndex")
   private int decplayIndex;
   @Column(isId = true, name = "id")
   private int id;
   @Column(name = "movieRate")
   private float movieRate;
   @Column(name = "playIndexTitle")
   private String playIndexTitle;
   @Column(name = "postiveplayIndex")
   private int postiveplayIndex;
   @Column(name = "realAudio")
   private String realAudio;
   @Column(name = "shelveType")
   private String shelveType;
   @Column(name = "streamNumber")
   private int streamNumber;
   @Column(name = "subIndex")
   private int subIndex;
   @Column(name = "subLanguage")
   private String subLanguage;
   @Column(name = "subLanguageSwitch")
   private String subLanguageSwitch;
   @Column(name = "subSize")
   private int subSize;
   @Column(name = "subStyle")
   private int subStyle;
   @Column(name = "time")
   private String time;
   @Column(name = "totalNum")
   private int totalNum;
   @Column(name = "typeId")
   private int typeId;

   public String getAlbumBackgroud() {
      return this.albumBackgroud;
   }

   public String getAlbumPic() {
      if (this.albumPic == null) {
         this.albumPic = "";
      }

      return this.albumPic;
   }

   public int getAlbumState() {
      return this.albumState;
   }

   public String getAlbumTitle() {
      return this.albumTitle;
   }

   public String getAlbumType() {
      return this.albumType;
   }

   public String getAlias() {
      return this.alias;
   }

   public int getCollectionTime() {
      return this.collectionTime;
   }

   public String getContentId() {
      return this.contentId;
   }

   public String getContentType() {
      return this.contentType;
   }

   public int getDecplayIndex() {
      return this.decplayIndex;
   }

   public int getId() {
      return this.id;
   }

   public float getMovieRate() {
      return this.movieRate;
   }

   public String getPlayIndexTitle() {
      return this.playIndexTitle;
   }

   public int getPostiveplayIndex() {
      return this.postiveplayIndex;
   }

   public String getRealAudio() {
      return this.realAudio;
   }

   public String getShelveType() {
      return this.shelveType;
   }

   public int getStreamNumber() {
      return this.streamNumber;
   }

   public int getSubIndex() {
      return this.subIndex;
   }

   public String getSubLanguage() {
      return this.subLanguage;
   }

   public String getSubLanguageSwitch() {
      return this.subLanguageSwitch;
   }

   public int getSubSize() {
      return this.subSize;
   }

   public int getSubStyle() {
      return this.subStyle;
   }

   public String getTime() {
      return this.time;
   }

   public int getTotalNum() {
      return this.totalNum;
   }

   public int getTypeId() {
      return this.typeId;
   }

   public void setAlbumBackgroud(String var1) {
      this.albumBackgroud = var1;
   }

   public void setAlbumPic(String var1) {
      this.albumPic = var1;
   }

   public void setAlbumState(int var1) {
      this.albumState = var1;
   }

   public void setAlbumTitle(String var1) {
      this.albumTitle = var1;
   }

   public void setAlbumType(String var1) {
      this.albumType = var1;
   }

   public void setAlias(String var1) {
      this.alias = var1;
   }

   public void setCollectionTime(int var1) {
      this.collectionTime = var1;
   }

   public void setContentId(String var1) {
      this.contentId = var1;
   }

   public void setContentType(String var1) {
      this.contentType = var1;
   }

   public void setDecplayIndex(int var1) {
      this.decplayIndex = var1;
   }

   public void setId(int var1) {
      this.id = var1;
   }

   public void setMovieRate(float var1) {
      this.movieRate = var1;
   }

   public void setPlayIndexTitle(String var1) {
      this.playIndexTitle = var1;
   }

   public void setPostiveplayIndex(int var1) {
      this.postiveplayIndex = var1;
   }

   public void setRealAudio(String var1) {
      this.realAudio = var1;
   }

   public void setShelveType(String var1) {
      this.shelveType = var1;
   }

   public void setStreamNumber(int var1) {
      this.streamNumber = var1;
   }

   public void setSubIndex(int var1) {
      this.subIndex = var1;
   }

   public void setSubLanguage(String var1) {
      this.subLanguage = var1;
   }

   public void setSubLanguageSwitch(String var1) {
      this.subLanguageSwitch = var1;
   }

   public void setSubSize(int var1) {
      this.subSize = var1;
   }

   public void setSubStyle(int var1) {
      this.subStyle = var1;
   }

   public void setTime(String var1) {
      this.time = var1;
   }

   public void setTotalNum(int var1) {
      this.totalNum = var1;
   }

   public void setTypeId(int var1) {
      this.typeId = var1;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("Album{id=");
      var1.append(this.id);
      var1.append(", contentId='");
      var1.append(this.contentId);
      var1.append('\'');
      var1.append(", decplayIndex=");
      var1.append(this.decplayIndex);
      var1.append(", postiveplayIndex=");
      var1.append(this.postiveplayIndex);
      var1.append(", playIndexTitle='");
      var1.append(this.playIndexTitle);
      var1.append('\'');
      var1.append(", collectionTime=");
      var1.append(this.collectionTime);
      var1.append(", typeId=");
      var1.append(this.typeId);
      var1.append(", albumType='");
      var1.append(this.albumType);
      var1.append('\'');
      var1.append(", albumTitle='");
      var1.append(this.albumTitle);
      var1.append('\'');
      var1.append(", albumState=");
      var1.append(this.albumState);
      var1.append(", albumPic='");
      var1.append(this.albumPic);
      var1.append('\'');
      var1.append(", albumBackgroud='");
      var1.append(this.albumBackgroud);
      var1.append('\'');
      var1.append(", movieRate=");
      var1.append(this.movieRate);
      var1.append(", streamNumber=");
      var1.append(this.streamNumber);
      var1.append(", shelveType='");
      var1.append(this.shelveType);
      var1.append('\'');
      var1.append(", time='");
      var1.append(this.time);
      var1.append('\'');
      var1.append(", alias='");
      var1.append(this.alias);
      var1.append('\'');
      var1.append(", totalNum=");
      var1.append(this.totalNum);
      var1.append(", contentType='");
      var1.append(this.contentType);
      var1.append('\'');
      var1.append(", subLanguageSwitch='");
      var1.append(this.subLanguageSwitch);
      var1.append('\'');
      var1.append(", subLanguage='");
      var1.append(this.subLanguage);
      var1.append('\'');
      var1.append(", subIndex='");
      var1.append(this.subIndex);
      var1.append('\'');
      var1.append(", subSize='");
      var1.append(this.subSize);
      var1.append('\'');
      var1.append(", subStyle='");
      var1.append(this.subStyle);
      var1.append('\'');
      var1.append(", realAudio='");
      var1.append(this.realAudio);
      var1.append('\'');
      var1.append('}');
      return var1.toString();
   }
}
