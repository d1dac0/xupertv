package com.widget.bridge;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.DecelerateInterpolator;

public class RecyclerViewBridge extends OpenEffectBridge {
   protected AnimatorSet mCurrentAnimatorSet;
   private boolean mFlayAnimEnabled = true;

   @Override
   public void clearAnimator() {
      AnimatorSet var1 = this.mCurrentAnimatorSet;
      if (var1 != null) {
         var1.end();
      }
   }

   @Override
   public void flyWhiteBorder(View var1, View var2, float var3, float var4) {
      RectF var16 = this.getDrawUpRect();
      int var9;
      int var10;
      int var20;
      int var21;
      int var22;
      int var23;
      if (var1 != null) {
         int var5 = (int)(var1.getMeasuredWidth() * var3);
         int var8 = (int)(var1.getMeasuredHeight() * var4);
         var9 = var2.getMeasuredWidth();
         var10 = var2.getMeasuredHeight();
         Rect var17 = this.findLocationWithView(var2);
         Rect var15 = this.findLocationWithView(var1);
         int var14 = var15.left;
         int var13 = var17.left;
         var21 = (int)Math.rint(var16.left);
         var22 = var15.top;
         int var11 = var17.top;
         int var12 = (int)Math.rint(var16.top);
         var21 = var14 - var13 - var21 - Math.abs(var1.getMeasuredWidth() - var5) / 2;
         var22 = var22 - var11 - var12 - Math.abs(var1.getMeasuredHeight() - var8) / 2;
         var20 = var5 + (int)Math.rint(var16.right) + (int)Math.rint(var16.left);
         super.mFinalWidth = var20;
         var23 = var8 + (int)Math.rint(var16.bottom) + (int)Math.rint(var16.top);
         super.mFinalHeight = var23;
      } else {
         var20 = 0;
         var23 = 0;
         var9 = 0;
         var10 = 0;
         var22 = 0;
         var21 = 0;
      }

      AnimatorSet var24 = this.mCurrentAnimatorSet;
      if (var24 != null) {
         var24.cancel();
      }

      ObjectAnimator var26 = ObjectAnimator.ofFloat(var2, "translationX", new float[]{var21});
      ObjectAnimator var25 = ObjectAnimator.ofFloat(var2, "translationY", new float[]{var22});
      ObjectAnimator var27 = ObjectAnimator.ofInt(new BaseEffectBridgeWrapper$ScaleView(this, var2), "width", new int[]{var9, var20});
      ObjectAnimator var18 = ObjectAnimator.ofInt(new BaseEffectBridgeWrapper$ScaleView(this, var2), "height", new int[]{var10, var23});
      AnimatorSet var19 = new AnimatorSet();
      var19.playTogether(new Animator[]{var26, var25, var27, var18});
      var19.setInterpolator(new DecelerateInterpolator(1.0F));
      if (this.mFlayAnimEnabled) {
         var19.setDuration(this.getTranDurAnimTime());
      } else {
         var19.setDuration(0L);
      }

      var19.addListener(new RecyclerViewBridge$1(this, var1));
      var19.start();
      this.mCurrentAnimatorSet = var19;
   }

   @Override
   public boolean onDrawMainUpView(Canvas var1) {
      return false;
   }

   @Override
   public void onFocusView(View var1, float var2, float var3) {
      if (this.isAnimEnabled()) {
         if (var1 != null) {
            this.runTranslateAnimation(var1, var2, var3);
            var1.animate().scaleX(var2).scaleY(var3).setDuration(this.getTranDurAnimTime()).start();
         }
      }
   }

   @Override
   public void onOldFocusView(View var1, float var2, float var3) {
      if (this.isAnimEnabled()) {
         if (var1 != null) {
            var1.animate().scaleX(var2).scaleY(var3).setDuration(this.getTranDurAnimTime()).start();
         }
      }
   }

   public void setFlyAnimEnabled(boolean var1) {
      this.mFlayAnimEnabled = var1;
   }

   @Override
   public void setUpRectDrawable(Drawable var1) {
      this.getMainUpView().setBackgroundDrawable(var1);
   }

   @Override
   public void setUpRectResource(int var1) {
      this.getMainUpView().setBackgroundResource(var1);
   }
}
