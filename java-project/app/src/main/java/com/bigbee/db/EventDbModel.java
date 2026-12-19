package com.bigbee.db;

import com.raizlabs.android.dbflow.structure.BaseModel;

public class EventDbModel extends BaseModel {
   public String appVer;
   public String cipherStr;
   public String commonStr;
   public long endTime;
   public String eventId;
   public int id;
   public boolean notIntactEvent;
   public boolean reporting;
   public String reserveA;
   public String reserveB;
   public long startTime;
   public String sysVer;

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("EventDbModel{id=");
      var1.append(this.id);
      var1.append(", appVer='");
      var1.append(this.appVer);
      var1.append('\'');
      var1.append(", sysVer='");
      var1.append(this.sysVer);
      var1.append('\'');
      var1.append(", startTime=");
      var1.append(this.startTime);
      var1.append(", endTime=");
      var1.append(this.endTime);
      var1.append(", eventId='");
      var1.append(this.eventId);
      var1.append('\'');
      var1.append(", reporting=");
      var1.append(this.reporting);
      var1.append(", cipherStr='");
      var1.append(this.cipherStr);
      var1.append('\'');
      var1.append(", commonStr='");
      var1.append(this.commonStr);
      var1.append('\'');
      var1.append(", notIntactEvent=");
      var1.append(this.notIntactEvent);
      var1.append(", reserveA='");
      var1.append(this.reserveA);
      var1.append('\'');
      var1.append(", reserveB='");
      var1.append(this.reserveB);
      var1.append('\'');
      var1.append('}');
      return var1.toString();
   }
}
