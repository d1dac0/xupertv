package com.vod.view;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;

public class FocusFirstFrameLayout extends FrameLayout {
   public FocusFirstFrameLayout(Context var1, AttributeSet var2) {
      super(var1, var2);
   }

   public boolean requestFocus(int var1, Rect var2) {
      int var4 = this.getChildCount();

      for (int var3 = 0; var3 < var4; var3++) {
         View var5 = this.getChildAt(var3);
         Object var6 = var5.getTag();
         if (var6 instanceof String && "focus first".equals((String)var6)) {
            var5.requestFocus();
            return true;
         }
      }

      return super.requestFocus(var1, var2);
   }
}
