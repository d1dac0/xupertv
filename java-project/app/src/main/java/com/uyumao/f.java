package com.uyumao;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.HashMap;

public final class f extends Handler {
   public f(Looper var1) {
      super(var1);
   }

   public void handleMessage(Message var1) {
      if (var1.what == 256) {
         int var2 = var1.arg1;
         Object var3 = var1.obj;
         Integer var5 = var2 / 100;
         HashMap var4 = g.c;
         if (var4 != null) {
            g$a var6;
            if (var4.containsKey(var5)) {
               var6 = g.c.get(var5);
            } else {
               var6 = null;
            }

            if (var6 != null) {
               var6.a(var3, var2);
            }
         }
      }
   }
}
