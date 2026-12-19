package com.widget.custom;

import android.content.Context;
import android.view.animation.Interpolator;
import android.widget.OverScroller;

public class FixedSpeedOverScroller extends OverScroller {
   private int mDuration = 500;

   public FixedSpeedOverScroller(Context var1) {
      super(var1);
   }

   public FixedSpeedOverScroller(Context var1, Interpolator var2) {
      super(var1, var2);
   }

   public int getScrollDuration() {
      return this.mDuration;
   }

   public void setScrollDuration(int var1) {
      this.mDuration = var1;
   }

   public void startScroll(int var1, int var2, int var3, int var4) {
      super.startScroll(var1, var2, var3, var4, this.mDuration);
   }

   public void startScroll(int var1, int var2, int var3, int var4, int var5) {
      super.startScroll(var1, var2, var3, var4, this.mDuration);
   }
}
