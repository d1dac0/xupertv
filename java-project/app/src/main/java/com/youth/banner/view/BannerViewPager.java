package com.youth.banner.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.viewpager.widget.ViewPager;

public class BannerViewPager extends ViewPager {
   int lastX;
   int lastY;
   private boolean scrollable = true;

   public BannerViewPager(Context var1) {
      super(var1);
      this.lastX = -1;
      this.lastY = -1;
   }

   public BannerViewPager(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.lastX = -1;
      this.lastY = -1;
   }

   public boolean dispatchTouchEvent(MotionEvent var1) {
      int var2 = (int)var1.getRawX();
      int var3 = (int)var1.getRawY();
      int var4 = var1.getAction();
      if (var4 != 0) {
         if (var4 == 2) {
            if (Math.abs(var2 - this.lastX) + 0 >= Math.abs(var3 - this.lastY) + 0) {
               this.getParent().requestDisallowInterceptTouchEvent(true);
            } else {
               this.getParent().requestDisallowInterceptTouchEvent(false);
            }

            this.lastX = var2;
            this.lastY = var3;
         }
      } else {
         this.getParent().requestDisallowInterceptTouchEvent(true);
      }

      return super.dispatchTouchEvent(var1);
   }

   @Override
   public boolean onInterceptTouchEvent(MotionEvent var1) {
      if (this.scrollable) {
         return this.getCurrentItem() == 0 && this.getChildCount() == 0 ? false : super.onInterceptTouchEvent(var1);
      } else {
         return false;
      }
   }

   @Override
   public boolean onTouchEvent(MotionEvent var1) {
      if (this.scrollable) {
         return this.getCurrentItem() == 0 && this.getChildCount() == 0 ? false : super.onTouchEvent(var1);
      } else {
         return false;
      }
   }

   public void setScrollable(boolean var1) {
      this.scrollable = var1;
   }
}
