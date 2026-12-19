package com.module.receiver;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import z0.h;

public class ReportService extends Service {
   private String a = ReportService.class.getSimpleName();

   public IBinder onBind(Intent var1) {
      return null;
   }

   public void onCreate() {
      super.onCreate();
   }

   public void onDestroy() {
      super.onDestroy();
   }

   public int onStartCommand(Intent var1, int var2, int var3) {
      h.q.a().t();
      return super.onStartCommand(var1, var2, var3);
   }
}
