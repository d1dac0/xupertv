package com.widget.bridge;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import com.widget.view.MainUpView;

public abstract class BaseEffectBridge extends BaseEffectHelper {
   public void alignBorderEveryTime() {
      LayoutParams var3 = this.getMainUpView().getLayoutParams();
      int var2 = var3.width;
      int var1 = super.mFinalWidth;
      if (var2 != var1 || var3.height != super.mFinalHeight) {
         var3.width = var1;
         var3.height = super.mFinalHeight;
         this.getMainUpView().requestLayout();
      }
   }

   @Override
   public void calibrationBorder() {
      if (super.isCalibration) {
         super.isCalibration = false;
         MainUpView var1 = this.getMainUpView();
         var1.getLayoutParams().width = super.mFinalWidth;
         var1.getLayoutParams().height = super.mFinalHeight;
         this.getMainUpView().requestLayout();
      }
   }

   public RectF getDrawShadowRect() {
      return null;
   }

   public RectF getDrawUpRect() {
      return null;
   }

   public MainUpView getMainUpView() {
      return null;
   }

   public Drawable getShadowDrawable() {
      return null;
   }

   public Drawable getUpRectDrawable() {
      return null;
   }

   public abstract boolean onDrawMainUpView(Canvas var1);

   public abstract void onFocusView(View var1, float var2, float var3);

   public abstract void onInitBridge(MainUpView var1);

   public abstract void onOldFocusView(View var1, float var2, float var3);

   public void setDrawShadowRectPadding(Rect var1) {
   }

   public void setDrawShadowRectPadding(RectF var1) {
   }

   public void setDrawUpRectPadding(Rect var1) {
   }

   public void setDrawUpRectPadding(RectF var1) {
   }

   public void setMainUpView(MainUpView var1) {
   }

   public void setShadowDrawable(Drawable var1) {
   }

   public void setShadowResource(int var1) {
   }

   public void setUpRectDrawable(Drawable var1) {
   }

   public void setUpRectResource(int var1) {
   }
}
