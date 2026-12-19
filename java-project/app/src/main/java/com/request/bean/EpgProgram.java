package com.request.bean;

import android.text.TextUtils;
import java.io.Serializable;
import ne.k;

public final class EpgProgram implements Serializable, Cloneable {
   private String contentId;
   private transient String date = "";
   private String desc;
   private String endTime;
   private transient int flag;
   private String programName;
   private String remark;
   private transient String start = "";
   private String startTime;
   private transient String stop = "";
   private String type;

   public EpgProgram clone() {
      EpgProgram var1 = new EpgProgram();
      var1.contentId = this.contentId;
      var1.programName = this.programName;
      var1.startTime = this.startTime;
      var1.endTime = this.endTime;
      var1.remark = this.remark;
      var1.type = this.type;
      var1.desc = this.desc;
      var1.flag = this.flag;
      return var1;
   }

   public final String getContentId() {
      return this.contentId;
   }

   public final String getDate() {
      if (TextUtils.isEmpty(this.date) && !TextUtils.isEmpty(this.startTime)) {
         String var1 = this.startTime;
         k.c(var1);
         if (var1.length() == 14) {
            StringBuilder var3 = new StringBuilder();
            String var2 = this.startTime;
            k.c(var2);
            var2 = var2.substring(0, 4);
            k.e(var2, "this as java.lang.String…ing(startIndex, endIndex)");
            var3.append(var2);
            var3.append('-');
            var2 = this.startTime;
            k.c(var2);
            var2 = var2.substring(4, 6);
            k.e(var2, "this as java.lang.String…ing(startIndex, endIndex)");
            var3.append(var2);
            var3.append('-');
            var2 = this.startTime;
            k.c(var2);
            var2 = var2.substring(6, 8);
            k.e(var2, "this as java.lang.String…ing(startIndex, endIndex)");
            var3.append(var2);
            this.date = var3.toString();
         }
      }

      return this.date;
   }

   public final String getDesc() {
      return this.desc;
   }

   public final String getEndTime() {
      return this.endTime;
   }

   public final int getFlag() {
      return this.flag;
   }

   public final String getProgramName() {
      return this.programName;
   }

   public final String getRemark() {
      return this.remark;
   }

   public final String getStart() {
      if (TextUtils.isEmpty(this.start) && !TextUtils.isEmpty(this.startTime)) {
         String var1 = this.startTime;
         k.c(var1);
         if (var1.length() == 14) {
            StringBuilder var3 = new StringBuilder();
            String var2 = this.startTime;
            k.c(var2);
            var2 = var2.substring(8, 10);
            k.e(var2, "this as java.lang.String…ing(startIndex, endIndex)");
            var3.append(var2);
            var3.append(':');
            var2 = this.startTime;
            k.c(var2);
            var2 = var2.substring(10, 12);
            k.e(var2, "this as java.lang.String…ing(startIndex, endIndex)");
            var3.append(var2);
            this.start = var3.toString();
         }
      }

      return this.start;
   }

   public final String getStartTime() {
      return this.startTime;
   }

   public final String getStop() {
      if (TextUtils.isEmpty(this.stop) && !TextUtils.isEmpty(this.endTime)) {
         String var1 = this.endTime;
         k.c(var1);
         if (var1.length() == 14) {
            StringBuilder var3 = new StringBuilder();
            String var2 = this.endTime;
            k.c(var2);
            var2 = var2.substring(8, 10);
            k.e(var2, "this as java.lang.String…ing(startIndex, endIndex)");
            var3.append(var2);
            var3.append(':');
            var2 = this.endTime;
            k.c(var2);
            var2 = var2.substring(10, 12);
            k.e(var2, "this as java.lang.String…ing(startIndex, endIndex)");
            var3.append(var2);
            this.stop = var3.toString();
         }
      }

      return this.stop;
   }

   public final String getType() {
      return this.type;
   }

   public final String getYearAndDate() {
      if (!TextUtils.isEmpty(this.startTime)) {
         String var1 = this.startTime;
         k.c(var1);
         if (var1.length() == 14) {
            var1 = this.startTime;
            k.c(var1);
            var1 = var1.substring(0, 8);
            k.e(var1, "this as java.lang.String…ing(startIndex, endIndex)");
            return var1;
         }
      }

      return "";
   }

   public final void setContentId(String var1) {
      this.contentId = var1;
   }

   public final void setDate(String var1) {
      k.f(var1, "date");
      this.date = var1;
   }

   public final void setDesc(String var1) {
      this.desc = var1;
   }

   public final void setEndTime(String var1) {
      this.endTime = var1;
   }

   public final void setFlag(int var1) {
      this.flag = var1;
   }

   public final void setProgramName(String var1) {
      this.programName = var1;
   }

   public final void setRemark(String var1) {
      this.remark = var1;
   }

   public final void setStart(String var1) {
      k.f(var1, "start");
      this.start = var1;
   }

   public final void setStartTime(String var1) {
      this.startTime = var1;
   }

   public final void setStop(String var1) {
      k.f(var1, "stop");
      this.stop = var1;
   }

   public final void setType(String var1) {
      this.type = var1;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("EpgProgramList{contentId='");
      var1.append(this.contentId);
      var1.append("', programName='");
      var1.append(this.programName);
      var1.append("', startTime='");
      var1.append(this.startTime);
      var1.append("', endTime='");
      var1.append(this.endTime);
      var1.append("', remark='");
      var1.append(this.remark);
      var1.append("', type='");
      var1.append(this.type);
      var1.append("', desc='");
      var1.append(this.desc);
      var1.append("', date='");
      var1.append(this.date);
      var1.append("', start='");
      var1.append(this.start);
      var1.append("', stop='");
      var1.append(this.stop);
      var1.append("', flag=");
      var1.append(this.flag);
      var1.append('}');
      return var1.toString();
   }
}
