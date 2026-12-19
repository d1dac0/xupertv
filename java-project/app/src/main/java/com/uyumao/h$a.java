package com.uyumao;

import android.content.Context;
import java.io.File;
import org.json.JSONObject;

public class h$a implements Runnable {
   public final Context a;
   public final JSONObject b;

   public h$a(h var1, Context var2, JSONObject var3) {
      this.a = var2;
      this.b = var3;
   }

   @Override
   public void run() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.a.getCacheDir().getPath());
      var1.append(File.separator);
      var1.append("net_change");
      File var2 = new File(var1.toString());
      var1 = new StringBuilder();
      var1.append(this.b.toString());
      var1.append("\n");
      e.a(var2, var1.toString().getBytes(), true);
   }
}
