package com.widget.bridge;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import com.module.diagnostics.DiagnosticsLog;
import com.widget.view.MainUpView;

public class BaseEffectBridgeWrapper extends BaseEffectBridge {
   private static final float DEFAULT_SCALE = 1.0F;
   private static final int DEFAULT_TRAN_DUR_ANIM = 250;
   private Context mContext;
   private Drawable mDrawableShadow;
   private Drawable mDrawableUpRect;
   private MainUpView mMainUpView;
   private RectF mShadowPaddingRect;
   private RectF mUpPaddingRect = new RectF(0.0F, 0.0F, 0.0F, 0.0F);
   private final Rect mTmpRect = new Rect();

   public BaseEffectBridgeWrapper() {
      this.mShadowPaddingRect = new RectF(0.0F, 0.0F, 0.0F, 0.0F);
   }

   public Rect findLocationWithView(View var1) {
      ViewGroup var3 = (ViewGroup)this.getMainUpView().getParent();
      Rect var2 = new Rect();
      var3.offsetDescendantRectToMyCoords(var1, var2);
      return var2;
   }

   public void flyWhiteBorder(View var1, View var2, float var3, float var4) {
      int var6;
      int var7;
      int var8;
      int var9;
      int var18;
      int var19;
      if (var1 != null) {
         var8 = (int)Math.rint(var1.getMeasuredWidth() * var3);
         var6 = (int)Math.rint(var1.getMeasuredHeight() * var4);
         var9 = var2.getMeasuredWidth();
         var7 = var2.getMeasuredHeight();
         Rect var13 = this.findLocationWithView(var2);
         Rect var14 = this.findLocationWithView(var1);
         int var12 = var14.left;
         var19 = var13.left;
         int var11 = var14.top;
         var18 = var13.top;
         var19 = var12 - var19 - Math.abs(var1.getMeasuredWidth() - var8) / 2;
         var18 = var11 - var18 - Math.abs(var1.getMeasuredHeight() - var6) / 2;
      } else {
         var8 = 0;
         var6 = 0;
         var9 = 0;
         var7 = 0;
         var18 = 0;
         var19 = 0;
      }

      ObjectAnimator var20 = ObjectAnimator.ofFloat(var2, "translationX", new float[]{var19});
      ObjectAnimator var21 = ObjectAnimator.ofFloat(var2, "translationY", new float[]{var18});
      ObjectAnimator var16 = ObjectAnimator.ofInt(new BaseEffectBridgeWrapper$ScaleView(this, var2), "width", new int[]{var9, var8});
      ObjectAnimator var17 = ObjectAnimator.ofInt(new BaseEffectBridgeWrapper$ScaleView(this, var2), "height", new int[]{var7, var6});
      AnimatorSet var15 = new AnimatorSet();
      var15.playTogether(new Animator[]{var20, var21, var16, var17});
      var15.setInterpolator(new DecelerateInterpolator(1.0F));
      var15.setDuration(250L);
      var15.start();
   }

   @Override
   public RectF getDrawShadowRect() {
      return this.mShadowPaddingRect;
   }

   @Override
   public RectF getDrawUpRect() {
      return this.mUpPaddingRect;
   }

   @Override
   public MainUpView getMainUpView() {
      return this.mMainUpView;
   }

   @Override
   public Drawable getShadowDrawable() {
      return this.mDrawableShadow;
   }

   @Override
   public Drawable getUpRectDrawable() {
      return this.mDrawableUpRect;
   }

   public int[] getViewLocationScreen(View var1) {
      int[] var2 = new int[2];
      var1.getLocationOnScreen(var2);
      return var2;
   }

   @Override
   public boolean onDrawMainUpView(Canvas var1) {
      var1.save();
      this.onDrawShadow(var1);
      this.onDrawUpRect(var1);
      var1.restore();
      return true;
   }

   public void onDrawShadow(Canvas var1) {
      Drawable var5 = this.getShadowDrawable();
      if (var5 != null) {
         RectF var6 = this.getDrawShadowRect();
         int var2 = this.getMainUpView().getWidth();
         int var3 = this.getMainUpView().getHeight();
         Rect var4 = this.mTmpRect;
         var5.getPadding(var4);
         var5.setBounds(
            -var4.left - (int)Math.rint(var6.left),
            -var4.top - (int)Math.rint(var6.top),
            var2 + var4.right + (int)Math.rint(var6.right),
            var3 + var4.bottom + (int)Math.rint(var6.bottom)
         );
         var5.draw(var1);
      }
   }

   public void onDrawUpRect(Canvas var1) {
      Drawable var6 = this.getUpRectDrawable();
      if (var6 != null) {
         RectF var5 = this.getDrawUpRect();
         int var2 = this.getMainUpView().getWidth();
         int var3 = this.getMainUpView().getHeight();
         Rect var4 = this.mTmpRect;
         var6.getPadding(var4);
         var6.setBounds(
            -var4.left - (int)Math.rint(var5.left),
            -var4.top - (int)Math.rint(var5.top),
            var2 + var4.right + (int)Math.rint(var5.right),
            var3 + var4.bottom + (int)Math.rint(var5.bottom)
         );
         var6.draw(var1);
      }
   }

   @Override
   public void onFocusView(View var1, float var2, float var3) {
      if (var1 != null) {
         var1.animate().scaleX(var2).scaleY(var3).setDuration(250L).start();
         this.runTranslateAnimation(var1, var2, var3);
      }
   }

   @Override
   public void onInitBridge(MainUpView var1) {
      this.mContext = var1.getContext();
   }

   @Override
   public void onOldFocusView(View var1, float var2, float var3) {
      if (var1 != null) {
         var1.animate().scaleX(var2).scaleY(var3).setDuration(250L).start();
      }
   }

   public void runTranslateAnimation(View var1, float var2, float var3) {
      try {
         this.flyWhiteBorder(var1, this.getMainUpView(), var2, var3);
      } catch (Exception var4) {
         var4.printStackTrace();
         DiagnosticsLog.append("FocusEffect", "Focus border translate animation failed: " + Log.getStackTraceString(var4));
      }
   }

   public void setDrawShadowPadding(int var1) {
      this.setDrawShadowRectPadding(new Rect(var1, var1, var1, var1));
   }

   @Override
   public void setDrawShadowRectPadding(Rect var1) {
      this.mShadowPaddingRect.set(var1);
   }

   @Override
   public void setDrawShadowRectPadding(RectF var1) {
      this.mShadowPaddingRect.set(var1);
   }

   public void setDrawUpRectPadding(int var1) {
      this.setDrawUpRectPadding(new Rect(var1, var1, var1, var1));
   }

   @Override
   public void setDrawUpRectPadding(Rect var1) {
      this.mUpPaddingRect.set(var1);
   }

   @Override
   public void setDrawUpRectPadding(RectF var1) {
      this.mUpPaddingRect.set(var1);
   }

   public void setFocusView(View var1, float var2) {
      this.setFocusView(var1, var2, var2);
   }

   public void setFocusView(View var1, float var2, float var3) {
      this.onFocusView(var1, var2, var3);
   }

   public void setFocusView(View var1, View var2, float var3) {
      this.setFocusView(var1, var3);
      this.setUnFocusView(var2);
   }

   @Override
   public void setMainUpView(MainUpView var1) {
      this.mMainUpView = var1;
   }

   @Override
   public void setShadowDrawable(Drawable var1) {
      this.mDrawableShadow = var1;
   }

   @Override
   public void setShadowResource(int var1) {
      try {
         this.mDrawableShadow = this.mContext.getResources().getDrawable(var1);
      } catch (Exception var3) {
         this.mDrawableShadow = null;
         var3.printStackTrace();
         DiagnosticsLog.append("FocusEffect", "Failed to load shadow drawable " + var1 + ": " + Log.getStackTraceString(var3));
      }
   }

   public void setUnFocusView(View var1) {
      this.setUnFocusView(var1, 1.0F, 1.0F);
   }

   public void setUnFocusView(View var1, float var2, float var3) {
      this.onOldFocusView(var1, var2, var3);
   }

   @Override
   public void setUpRectDrawable(Drawable var1) {
      this.mDrawableUpRect = var1;
   }

   @Override
   public void setUpRectResource(int var1) {
      try {
         this.mDrawableUpRect = this.mContext.getResources().getDrawable(var1);
      } catch (Exception var3) {
         var3.printStackTrace();
         DiagnosticsLog.append("FocusEffect", "Failed to load focus rect drawable " + var1 + ": " + Log.getStackTraceString(var3));
      }
   }
}
