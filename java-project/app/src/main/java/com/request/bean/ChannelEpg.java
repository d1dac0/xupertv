package com.request.bean;

import java.util.ArrayList;
import org.xutils.db.annotation.Column;
import org.xutils.db.annotation.Table;

@Table(name = "channel_epg")
public final class ChannelEpg {
   @Column(name = "channel_code")
   private String channelCode;
   @Column(name = "epg_date")
   private String epgDate;
   @Column(name = "epg_json")
   private String epgJson;
   @Column(autoGen = true, isId = true, name = "id")
   private int id;
   private ArrayList<EpgProgram> programList;

   public final String getChannelCode() {
      return this.channelCode;
   }

   public final String getEpgDate() {
      return this.epgDate;
   }

   public final String getEpgJson() {
      return this.epgJson;
   }

   public final int getId() {
      return this.id;
   }

   public final ArrayList<EpgProgram> getProgramList() {
      return this.programList;
   }

   public final void setChannelCode(String var1) {
      this.channelCode = var1;
   }

   public final void setEpgDate(String var1) {
      this.epgDate = var1;
   }

   public final void setEpgJson(String var1) {
      this.epgJson = var1;
   }

   public final void setId(int var1) {
      this.id = var1;
   }

   public final void setProgramList(ArrayList<EpgProgram> var1) {
      this.programList = var1;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("ChannelEpg(id=");
      var1.append(this.id);
      var1.append(", channelCode=");
      var1.append(this.channelCode);
      var1.append(", epgJson=");
      var1.append(this.epgJson);
      var1.append(", programList=");
      var1.append(this.programList);
      var1.append(')');
      return var1.toString();
   }
}
