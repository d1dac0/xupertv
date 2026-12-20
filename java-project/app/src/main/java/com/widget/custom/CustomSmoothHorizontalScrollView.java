package com.widget.custom;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.widget.HorizontalScrollView;
import com.module.diagnostics.DiagnosticsLog;
import com.widget.R$dimen;
import java.lang.reflect.Field;

public class CustomSmoothHorizontalScrollView extends HorizontalScrollView {
   private final String TAG = "SmoothHorizontalScrollView";
   private Field mLastScrollField;
   private int mScrollDuration = 400;
   private int scrollDistance;
   private FixedSpeedOverScroller scroller;

   public CustomSmoothHorizontalScrollView(Context var1) {
      this(var1, null, 0);
   }

   public CustomSmoothHorizontalScrollView(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public CustomSmoothHorizontalScrollView(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.setSmoothScrollingEnabled(true);
      this.setSoundEffectsEnabled(true);
      this.initScroller(var1, this.mScrollDuration);
      this.initLastScrollField();
   }

   private void initLastScrollField() {
      try {
         Field var1 = HorizontalScrollView.class.getDeclaredField("mLastScroll");
         this.mLastScrollField = var1;
         var1.setAccessible(true);
         this.mLastScrollField.set(this, 0);
      } catch (Exception var2) {
         var2.printStackTrace();
         DiagnosticsLog.append("SmoothScroll", "Failed to access mLastScroll: " + Log.getStackTraceString(var2));
      }
   }

   private void initScroller(Context var1, int var2) {
      try {
         Field var4 = HorizontalScrollView.class.getDeclaredField("mScroller");
         var4.setAccessible(true);
         FixedSpeedOverScroller var3 = new FixedSpeedOverScroller(var1);
         this.scroller = var3;
         var4.set(this, var3);
         this.scroller.setScrollDuration(var2);
      } catch (Exception var5) {
         var5.printStackTrace();
         DiagnosticsLog.append("SmoothScroll", "Failed to replace mScroller: " + Log.getStackTraceString(var5));
      }
   }

   protected int computeScrollDeltaToGetChildRectOnScreen(Rect var1) {
      int var2 = this.getChildCount();
      byte var5 = 0;
      if (var2 == 0) {
         return 0;
      }

      int var6 = this.getWidth();
      int var3 = this.getScrollX();
      var2 = var3 + var6;
      int var7 = this.getResources().getDimensionPixelSize(R$dimen.fading_edge);
      int var4 = var3;
      if (var1.left > 0) {
         var4 = var3 + var7;
      }

      var3 = var2;
      if (var1.right < this.getChildAt(0).getWidth()) {
         var3 = var2 - var7;
      }

      var7 = var1.right;
      if (var7 > var3 && var1.left > var4) {
         if (var1.width() > var6) {
            var2 = var1.left - var4;
         } else {
            var2 = var1.right - var3;
         }

         var2 = Math.min(var2 + 0, this.getChildAt(0).getRight() - var3);
      } else {
         var2 = var5;
         if (var1.left < var4) {
            var2 = var5;
            if (var7 < var3) {
               if (var1.width() > var6) {
                  var2 = 0 - (var3 - var1.right);
               } else {
                  var2 = 0 - (var4 - var1.left);
               }

               var2 = Math.max(var2, -this.getScrollX());
            }
         }
      }

      this.scrollDistance = var2;
      return var2;
   }

   public boolean dispatchKeyEvent(KeyEvent var1) {
      Field var2 = this.mLastScrollField;
      if (var2 != null) {
         try {
            var2.set(this, 0);
         } catch (IllegalAccessException var3) {
            var3.printStackTrace();
            DiagnosticsLog.append("SmoothScroll", "Failed to reset mLastScroll on key event: " + Log.getStackTraceString(var3));
         }
      }

      return super.dispatchKeyEvent(var1);
   }

   public int getScrollDistance() {
      return this.scrollDistance;
   }

   public int getScrollDuration() {
      return this.mScrollDuration;
   }

   public boolean isSmoothScrollX() {
      boolean var1;
      if (this.scrollDistance != 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public void setScrollDuration(int var1) {
      this.mScrollDuration = var1;
      this.scroller.setScrollDuration(var1);
   }
}
