package com.widget.bridge;

public abstract class BaseEffectHelper {
   protected boolean isCalibration = true;
   protected boolean isHideFirstBridge = true;
   protected int mFinalHeight;
   protected int mFinalWidth;
   protected int mFinalX;
   protected int mFinalY;

   public abstract void calibrationBorder();

   public void setCalibration() {
      this.isCalibration = true;
   }

   public void setFocusViewLocation(int var1, int var2) {
      this.mFinalX = var1;
      this.mFinalY = var2;
   }

   public void setFocusViewSize(int var1, int var2) {
      this.mFinalWidth = var1;
      this.mFinalHeight = var2;
   }

   public void setHideFirstBridge() {
      this.isHideFirstBridge = true;
   }
}
