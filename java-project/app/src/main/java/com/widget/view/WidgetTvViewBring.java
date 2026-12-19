package com.widget.view;

import android.view.View;
import android.view.ViewGroup;

public class WidgetTvViewBring {
   private int position = 0;

   public WidgetTvViewBring() {
   }

   public WidgetTvViewBring(ViewGroup var1) {
      var1.setClipChildren(false);
      var1.setClipToPadding(false);
   }

   public void bringChildToFront(ViewGroup var1, View var2) {
      int var3 = var1.indexOfChild(var2);
      this.position = var3;
      if (var3 != -1) {
         var1.postInvalidate();
      }
   }

   public int getChildDrawingOrder(int var1, int var2) {
      int var3 = this.position;
      if (var3 != -1) {
         if (var2 == --var1) {
            return var3;
         }

         if (var2 == var3) {
            return var1;
         }
      }

      return var2;
   }
}
