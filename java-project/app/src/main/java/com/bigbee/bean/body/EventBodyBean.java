package com.bigbee.bean.body;

import com.bigbee.bean.request.BaseRequestBean;
import com.bigbee.db.EventDbModel;

public class EventBodyBean extends BaseRequestBean {
   private String TAG = "EventBodyBean";
   protected long endTime;
   private String parameter;

   public EventBodyBean() {
   }

   public EventBodyBean(String var1, String var2, long var3, String var5, String var6, long var7, String var9) {
      super(var1, var2, var3, var5, var9);
      this.parameter = var6;
      this.endTime = var7;
   }

   @Override
   public EventDbModel transportEventDbModel(EventDbModel var1) {
      var1.eventId = super.eventId;
      var1.appVer = super.appVer;
      var1.sysVer = super.sysVer;
      var1.startTime = super.startTime;
      var1.endTime = this.endTime;
      var1.reserveA = this.parameter;
      return var1;
   }
}
