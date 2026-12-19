package com.widget.view;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.ScrollView;
import com.widget.R$dimen;

public class SmoothVorizontalScrollView extends ScrollView {
   private int mFadingEdge;

   public SmoothVorizontalScrollView(Context var1) {
      super(var1, null, 0);
   }

   public SmoothVorizontalScrollView(Context var1, AttributeSet var2) {
      super(var1, var2, 0);
   }

   public SmoothVorizontalScrollView(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
   }

   protected int computeScrollDeltaToGetChildRectOnScreen(Rect var1) {
      int var2 = this.getChildCount();
      byte var5 = 0;
      if (var2 == 0) {
         return 0;
      }

      int var7 = this.getHeight();
      int var3 = this.getScrollY();
      int var6 = var3 + var7;
      var2 = this.mFadingEdge;
      if (var2 <= 0) {
         var2 = this.getResources().getDimensionPixelSize(R$dimen.fading_edge);
      }

      int var4 = var3;
      if (var1.top > 0) {
         var4 = var3 + var2;
      }

      var3 = var6;
      if (var1.bottom < this.getChildAt(0).getHeight()) {
         var3 = var6 - var2;
      }

      var6 = var1.bottom;
      if (var6 > var3 && var1.top > var4) {
         if (var1.height() > var7) {
            var2 = var1.top - var4;
         } else {
            var2 = var1.bottom - var3;
         }

         var2 = Math.min(var2 + 0, this.getChildAt(0).getBottom() - var3);
      } else {
         var2 = var5;
         if (var1.top < var4) {
            var2 = var5;
            if (var6 < var3) {
               if (var1.height() > var7) {
                  var2 = 0 - (var3 - var1.bottom);
               } else {
                  var2 = 0 - (var4 - var1.top);
               }

               var2 = Math.max(var2, -this.getScrollY());
            }
         }
      }

      return var2;
   }

   public void setFadingEdge(int var1) {
      this.mFadingEdge = var1;
   }
}
