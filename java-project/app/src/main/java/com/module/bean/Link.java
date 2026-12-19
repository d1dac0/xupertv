package com.module.bean;

import java.io.Serializable;
import org.xutils.db.annotation.Column;
import org.xutils.db.annotation.Table;

@Table(name = "Link_2_0")
public class Link implements Serializable {
   @Column(isId = true, name = "contentId")
   private String contentId;
   @Column(name = "albumId")
   private String programId;
   @Column(name = "recordTime")
   private int recordTime;

   public String getContentId() {
      return this.contentId;
   }

   public String getProgramId() {
      return this.programId;
   }

   public int getRecordTime() {
      return this.recordTime;
   }

   public void setContentId(String var1) {
      this.contentId = var1;
   }

   public void setProgramId(String var1) {
      this.programId = var1;
   }

   public void setRecordTime(int var1) {
      this.recordTime = var1;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("Link{contentId='");
      var1.append(this.contentId);
      var1.append('\'');
      var1.append(", programId='");
      var1.append(this.programId);
      var1.append('\'');
      var1.append(", recordTime=");
      var1.append(this.recordTime);
      var1.append('}');
      return var1.toString();
   }
}
