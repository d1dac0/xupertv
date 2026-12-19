package com.bigbee.bean.request;

import com.bigbee.db.IEventTransport;

public abstract class BaseRequestBean implements IEventTransport {
   protected String appVer;
   protected String eventId;
   protected String rangerVer;
   protected long startTime;
   protected String sysVer;

   public BaseRequestBean() {
   }

   public BaseRequestBean(String var1, String var2, long var3, String var5, String var6) {
      this.appVer = var1;
      this.sysVer = var2;
      this.startTime = var3;
      this.eventId = var5;
      this.rangerVer = var6;
   }
}
