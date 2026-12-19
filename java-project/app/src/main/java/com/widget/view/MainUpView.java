package com.widget.view;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroup.LayoutParams;
import android.widget.FrameLayout;
import com.widget.R$styleable;
import com.widget.bridge.BaseEffectBridge;
import com.widget.bridge.ScaleBorderBridge;

public class MainUpView extends FrameLayout {
   private static final float DEFUALT_SCALE = 1.0F;
   private static final String TAG = "MainUpView";
   private BaseEffectBridge mEffectBridge;

   public MainUpView(Context var1) {
      super(var1, null, 0);
      this.init(var1, null);
   }

   public MainUpView(Context var1, AttributeSet var2) {
      super(var1, var2, 0);
      this.init(var1, var2);
   }

   public MainUpView(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.init(var1, var2);
   }

   private void init(Context var1, AttributeSet var2) {
      this.setWillNotDraw(false);
      this.initEffectBridge();
      if (var2 != null) {
         TypedArray var5 = var1.obtainStyledAttributes(var2, R$styleable.MainUpView);
         Drawable var4 = var5.getDrawable(R$styleable.MainUpView_upImageRes);
         Drawable var3 = var5.getDrawable(R$styleable.MainUpView_shadowImageRes);
         this.setUpRectDrawable(var4);
         this.setShadowDrawable(var3);
         var5.recycle();
      }
   }

   private void initEffectBridge() {
      // ScaleBorderBridge animates translation only; OpenEffectBridge
      // re-layouts the border on every animation frame.
      ScaleBorderBridge var1 = new ScaleBorderBridge();
      var1.onInitBridge(this);
      var1.setMainUpView(this);
      this.setEffectBridge(var1);
   }

   public void attach2Window(Activity var1) {
      ViewGroup var2 = (ViewGroup)var1.findViewById(16908290);
      var2.addView(this, new LayoutParams(-2, -2));
      var2.setClipChildren(false);
      var2.setClipToPadding(false);
   }

   public Rect getDrawShadowRect() {
      BaseEffectBridge var4 = this.mEffectBridge;
      if (var4 != null) {
         RectF var5 = var4.getDrawShadowRect();
         int var2 = (int)Math.rint(var5.left);
         int var3 = (int)Math.rint(var5.right);
         int var1 = (int)Math.rint(var5.bottom);
         return new Rect(var2, (int)Math.rint(var5.top), var3, var1);
      } else {
         return null;
      }
   }

   public RectF getDrawShadowRectF() {
      BaseEffectBridge var1 = this.mEffectBridge;
      return var1 != null ? var1.getDrawShadowRect() : null;
   }

   public Rect getDrawUpRect() {
      BaseEffectBridge var4 = this.mEffectBridge;
      if (var4 != null) {
         RectF var5 = var4.getDrawUpRect();
         int var2 = (int)Math.rint(var5.left);
         int var1 = (int)Math.rint(var5.right);
         int var3 = (int)Math.rint(var5.bottom);
         return new Rect(var2, (int)Math.rint(var5.top), var1, var3);
      } else {
         return null;
      }
   }

   public RectF getDrawUpRectF() {
      BaseEffectBridge var1 = this.mEffectBridge;
      return var1 != null ? var1.getDrawUpRect() : null;
   }

   public BaseEffectBridge getEffectBridge() {
      return this.mEffectBridge;
   }

   public Drawable getShadowDrawable() {
      BaseEffectBridge var1 = this.mEffectBridge;
      return var1 != null ? var1.getShadowDrawable() : null;
   }

   public Drawable getUpRectDrawable() {
      BaseEffectBridge var1 = this.mEffectBridge;
      return var1 != null ? var1.getUpRectDrawable() : null;
   }

   protected void onDraw(Canvas var1) {
      BaseEffectBridge var2 = this.mEffectBridge;
      if (var2 == null || !var2.onDrawMainUpView(var1)) {
         super.onDraw(var1);
      }
   }

   public void setDrawShadowPadding(int var1) {
      this.setDrawShadowRectPadding(new Rect(var1, var1, var1, var1));
   }

   public void setDrawShadowRectPadding(Rect var1) {
      BaseEffectBridge var2 = this.mEffectBridge;
      if (var2 != null) {
         var2.setDrawShadowRectPadding(var1);
         this.invalidate();
      }
   }

   public void setDrawUpRectPadding(int var1) {
      this.setDrawUpRectPadding(new Rect(var1, var1, var1, var1));
   }

   public void setDrawUpRectPadding(Rect var1) {
      BaseEffectBridge var2 = this.mEffectBridge;
      if (var2 != null) {
         var2.setDrawUpRectPadding(var1);
         this.invalidate();
      }
   }

   public void setDrawUpRectPadding(RectF var1) {
      BaseEffectBridge var2 = this.mEffectBridge;
      if (var2 != null) {
         var2.setDrawUpRectPadding(var1);
         this.invalidate();
      }
   }

   public void setEffectBridge(BaseEffectBridge var1) {
      this.mEffectBridge = var1;
      if (var1 != null) {
         var1.onInitBridge(this);
         this.mEffectBridge.setMainUpView(this);
         this.invalidate();
      }
   }

   public void setFocusView(View var1, float var2) {
      this.setFocusView(var1, var2, var2);
   }

   public void setFocusView(View var1, float var2, float var3) {
      BaseEffectBridge var4 = this.mEffectBridge;
      if (var4 != null) {
         var4.onFocusView(var1, var2, var3);
      }
   }

   public void setFocusView(View var1, View var2, float var3) {
      this.setFocusView(var1, var3);
      this.setUnFocusView(var2);
   }

   public void setFocusViewWhenBorder(View var1, View var2, float var3) {
      this.setFocusView(var1, var3);
      if (var1 == var2) {
         if (!var1.hasFocus()) {
            this.setUnFocusView(var2);
         }
      } else {
         this.setUnFocusView(var2);
      }
   }

   public void setShadowDrawable(Drawable var1) {
      BaseEffectBridge var2 = this.mEffectBridge;
      if (var2 != null) {
         var2.setShadowDrawable(var1);
         this.invalidate();
      }
   }

   public void setShadowResource(int var1) {
      BaseEffectBridge var2 = this.mEffectBridge;
      if (var2 != null) {
         var2.setShadowResource(var1);
         this.invalidate();
      }
   }

   public void setUnFocusView(View var1) {
      this.setUnFocusView(var1, 1.0F, 1.0F);
   }

   public void setUnFocusView(View var1, float var2, float var3) {
      BaseEffectBridge var4 = this.mEffectBridge;
      if (var4 != null) {
         var4.onOldFocusView(var1, var2, var3);
      }
   }

   public void setUpRectDrawable(Drawable var1) {
      BaseEffectBridge var2 = this.mEffectBridge;
      if (var2 != null) {
         var2.setUpRectDrawable(var1);
      }
   }

   public void setUpRectResource(int var1) {
      BaseEffectBridge var2 = this.mEffectBridge;
      if (var2 != null) {
         var2.setUpRectResource(var1);
      }
   }
}
