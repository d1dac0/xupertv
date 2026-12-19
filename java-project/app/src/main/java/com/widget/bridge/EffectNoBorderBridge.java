package com.widget.bridge;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;

public class EffectNoBorderBridge extends OpenEffectBridge {
   protected AnimatorSet mCurrentAnimatorSet;

   @Override
   public void clearAnimator() {
   }

   @Override
   public boolean onDrawMainUpView(Canvas var1) {
      return false;
   }

   @Override
   public void onFocusView(View var1, float var2, float var3) {
      if (this.isAnimEnabled()) {
         if (var1 != null) {
            this.runScaleAnimation(var1, var2, var3);
         }
      }
   }

   @Override
   public void onOldFocusView(View var1, float var2, float var3) {
      if (this.isAnimEnabled()) {
         if (var1 != null) {
            this.recoverScaleAnimation(var1, var2, var3);
         }
      }
   }

   public void recoverScaleAnimation(View var1, float var2, float var3) {
      ObjectAnimator var4 = ObjectAnimator.ofFloat(var1, "scaleX", new float[]{var2});
      ObjectAnimator var6 = ObjectAnimator.ofFloat(var1, "scaleY", new float[]{var3});
      AnimatorSet var5 = new AnimatorSet();
      var5.playTogether(new Animator[]{var4, var6});
      var5.setDuration(300L);
      var5.start();
   }

   public void runScaleAnimation(View var1, float var2, float var3) {
      AnimatorSet var4 = this.mCurrentAnimatorSet;
      if (var4 != null) {
         var4.cancel();
      }

      ObjectAnimator var7 = ObjectAnimator.ofFloat(var1, "scaleX", new float[]{1.0F, var2});
      ObjectAnimator var5 = ObjectAnimator.ofFloat(var1, "scaleY", new float[]{1.0F, var3});
      AnimatorSet var6 = new AnimatorSet();
      var6.playTogether(new Animator[]{var7, var5});
      var6.setDuration(300L);
      var6.start();
      this.mCurrentAnimatorSet = var6;
   }

   @Override
   public void setUpRectDrawable(Drawable var1) {
   }

   @Override
   public void setUpRectResource(int var1) {
   }
}
