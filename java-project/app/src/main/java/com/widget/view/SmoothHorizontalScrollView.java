package com.widget.view;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.HorizontalScrollView;
import com.widget.R$dimen;

public class SmoothHorizontalScrollView extends HorizontalScrollView {
   final String TAG = "SmoothHorizontalScrollView";
   private int mFadingEdge;

   public SmoothHorizontalScrollView(Context var1) {
      this(var1, null, 0);
   }

   public SmoothHorizontalScrollView(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public SmoothHorizontalScrollView(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
   }

   protected int computeScrollDeltaToGetChildRectOnScreen(Rect var1) {
      int var2 = this.getChildCount();
      byte var5 = 0;
      if (var2 == 0) {
         return 0;
      }

      int var7 = this.getWidth();
      int var3 = this.getScrollX();
      int var6 = var3 + var7;
      var2 = this.mFadingEdge;
      if (var2 <= 0) {
         var2 = this.getResources().getDimensionPixelSize(R$dimen.fading_edge);
      }

      int var4 = var3;
      if (var1.left > 0) {
         var4 = var3 + var2;
      }

      var3 = var6;
      if (var1.right < this.getChildAt(0).getWidth()) {
         var3 = var6 - var2;
      }

      var6 = var1.right;
      if (var6 > var3 && var1.left > var4) {
         if (var1.width() > var7) {
            var2 = var1.left - var4;
         } else {
            var2 = var1.right - var3;
         }

         var2 = Math.min(var2 + 0, this.getChildAt(0).getRight() - var3);
      } else {
         var2 = var5;
         if (var1.left < var4) {
            var2 = var5;
            if (var6 < var3) {
               if (var1.width() > var7) {
                  var2 = 0 - (var3 - var1.right);
               } else {
                  var2 = 0 - (var4 - var1.left);
               }

               var2 = Math.max(var2, -this.getScrollX());
            }
         }
      }

      return var2;
   }

   public void setFadingEdge(int var1) {
      this.mFadingEdge = var1;
   }
}
