package com.widget.custom;

import android.view.animation.Interpolator;

class SmoothScrollLinearLayout$1 implements Interpolator {
   final SmoothScrollLinearLayout this$0;

   SmoothScrollLinearLayout$1(SmoothScrollLinearLayout var1) {
      this.this$0 = var1;
   }

   public float getInterpolation(float var1) {
      return --var1 * var1 * var1 * var1 * var1 + 1.0F;
   }
}
