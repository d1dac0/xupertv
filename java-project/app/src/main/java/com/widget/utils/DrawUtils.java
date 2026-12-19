package com.widget.utils;

import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Path.Direction;

public class DrawUtils {
   public static Path addRoundPath3(int var0, int var1, float var2) {
      Path var3 = new Path();
      var3.addRoundRect(new RectF(0.0F, 0.0F, var0, var1), var2, var2, Direction.CW);
      return var3;
   }
}
