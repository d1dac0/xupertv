package com.interactive.brasiliptv.utils;

import android.app.Activity;
import android.view.Window;

public abstract class a {
   public static void a(Activity var0) {
      Window var2 = var0.getWindow();
      int var1 = var2.getDecorView().getSystemUiVisibility();
      var2.getDecorView().setSystemUiVisibility(var1 ^ 2 ^ 4 ^ 4096);
   }
}
