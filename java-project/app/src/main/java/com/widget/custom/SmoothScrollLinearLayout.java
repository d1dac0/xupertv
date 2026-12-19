package com.widget.custom;

import android.content.Context;
import android.util.AttributeSet;
import android.view.animation.Interpolator;
import androidx.core.widget.s;
import com.zhy.autolayout.AutoLinearLayout;

public class SmoothScrollLinearLayout extends AutoLinearLayout {
   private int duration = 500;
   public int mScrollAbsFinalY;
   public int mScrollDy;
   public int mScrollMarginLeft;
   private s mScroller;
   private final Interpolator sQuinticInterpolator = new SmoothScrollLinearLayout$1(this);

   public SmoothScrollLinearLayout(Context var1) {
      super(var1);
      this.init();
   }

   public SmoothScrollLinearLayout(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.init();
   }

   public SmoothScrollLinearLayout(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.init();
   }

   public void computeScroll() {
      if (this.mScroller.a()) {
         this.mScrollDy = this.mScrollAbsFinalY - this.mScroller.d();
         this.scrollTo(this.mScroller.c(), this.mScroller.d());
         this.postInvalidate();
      } else {
         this.mScrollDy = 0;
      }
   }

   public int getScrollDy() {
      return this.mScrollDy;
   }

   public int getScrollMarginLeft() {
      return this.mScrollMarginLeft;
   }

   public void init() {
      this.mScroller = s.b(this.getContext(), this.sQuinticInterpolator);
   }

   public void setScrollMarginLeft(int var1) {
      this.mScrollMarginLeft = var1;
   }

   public void smoothScrollBy(int var1, int var2, int var3) {
      if (var1 != 0 || var2 != 0) {
         s var4 = this.mScroller;
         var4.e(var4.c(), this.mScroller.d(), var1, var2, var3);
         this.invalidate();
      }
   }

   public void smoothScrollByVertical(int var1, int var2) {
      if (var1 != 0) {
         s var3 = this.mScroller;
         var3.e(var3.c(), this.mScroller.d(), 0, var1, var2);
         this.invalidate();
      }
   }

   public void smoothScrollTo(int var1, int var2) {
      this.mScrollAbsFinalY = var2;
      int var3 = this.mScroller.c();
      var2 -= this.mScroller.d();
      this.mScrollDy = var2;
      this.smoothScrollBy(var1 - var3, var2, this.duration);
   }

   public void smoothScrollToVertical(int var1) {
      this.mScrollAbsFinalY = var1;
      var1 -= this.mScroller.d();
      this.mScrollDy = var1;
      this.smoothScrollByVertical(var1, this.duration);
   }
}
