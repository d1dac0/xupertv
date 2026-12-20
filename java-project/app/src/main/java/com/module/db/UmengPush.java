package com.module.db;

import java.io.Serializable;
import org.xutils.db.annotation.Column;
import org.xutils.db.annotation.Table;

@Table(name = "UmengPush")
public class UmengPush implements Serializable {
   // Values recovered from the original dex (Kotlin const val fields lost by
   // the decompiler). Without these every message type is null at runtime and
   // the message center routes every item to the wrong dialog.
   public static final String ALREADY_READ = "1";
   public static final String TYPE_EVENT = "4";
   public static final String TYPE_LOGIN = "2";
   public static final String TYPE_ORDER = "1";
   public static final String TYPE_UPGRADE = "3";
   public static final String UN_READ = "0";
   @Column(name = "contentId")
   private String contentId;
   @Column(name = "extArgs")
   private String extArgs;
   @Column(autoGen = true, isId = true, name = "id")
   private int id;
   @Column(name = "loginCity")
   private String loginCity;
   @Column(name = "loginCountry")
   private String loginCountry;
   @Column(name = "loginIp")
   private String loginIp;
   @Column(name = "messageTime")
   private String messageTime;
   @Column(name = "messageType")
   private String messageType;
   @Column(name = "msgId")
   private String msgId;
   @Column(name = "sn")
   private String sn;
   @Column(name = "status")
   private String status;
   @Column(name = "text")
   private String text;
   @Column(name = "ticker")
   private String ticker;
   @Column(name = "title")
   private String title;
   @Column(name = "type")
   private String type;
   @Column(name = "userId")
   private String userId;
   @Column(name = "userToken")
   private String userToken;

   public UmengPush() {
      this.status = UN_READ;
   }

   public String getContentId() {
      return this.contentId;
   }

   public String getExtArgs() {
      return this.extArgs;
   }

   public int getId() {
      return this.id;
   }

   public String getLoginCity() {
      return this.loginCity;
   }

   public String getLoginCountry() {
      return this.loginCountry;
   }

   public String getLoginIp() {
      return this.loginIp;
   }

   public String getMessageTime() {
      return this.messageTime;
   }

   public String getMessageType() {
      return this.messageType;
   }

   public String getMsgId() {
      return this.msgId;
   }

   public String getSn() {
      return this.sn;
   }

   public String getStatus() {
      return this.status;
   }

   public String getText() {
      return this.text;
   }

   public String getTicker() {
      return this.ticker;
   }

   public String getTitle() {
      return this.title;
   }

   public String getType() {
      return this.type;
   }

   public String getUserId() {
      return this.userId;
   }

   public String getUserToken() {
      return this.userToken;
   }

   public void setContentId(String var1) {
      this.contentId = var1;
   }

   public void setExtArgs(String var1) {
      this.extArgs = var1;
   }

   public void setId(int var1) {
      this.id = var1;
   }

   public void setLoginCity(String var1) {
      this.loginCity = var1;
   }

   public void setLoginCountry(String var1) {
      this.loginCountry = var1;
   }

   public void setLoginIp(String var1) {
      this.loginIp = var1;
   }

   public void setMessageTime(String var1) {
      this.messageTime = var1;
   }

   public void setMessageType(String var1) {
      this.messageType = var1;
   }

   public void setMsgId(String var1) {
      this.msgId = var1;
   }

   public void setSn(String var1) {
      this.sn = var1;
   }

   public void setStatus(String var1) {
      this.status = var1;
   }

   public void setText(String var1) {
      this.text = var1;
   }

   public void setTicker(String var1) {
      this.ticker = var1;
   }

   public void setTitle(String var1) {
      this.title = var1;
   }

   public void setType(String var1) {
      this.type = var1;
   }

   public void setUserId(String var1) {
      this.userId = var1;
   }

   public void setUserToken(String var1) {
      this.userToken = var1;
   }
}
