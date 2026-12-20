package com.widget.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Bitmap.Config;
import android.graphics.PorterDuff.Mode;
import android.graphics.Shader.TileMode;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.FrameLayout;
import com.module.diagnostics.DiagnosticsLog;
import com.widget.R$styleable;
import com.widget.utils.DrawUtils;

public class ReflectItemView extends FrameLayout {
   private static final int DEFUALT_RADIUS = 12;
   private static final int DEFUALT_REFHEIGHT = 80;
   private static final String TAG = "ReflectItemView";
   private static int sViewIDNum;
   private Paint mClearPaint = null;
   private boolean mIsDrawShape;
   private boolean mIsReflection;
   private float mRadius;
   private int mRefHeight;
   private Paint mRefPaint;
   private int mRefleSpacing;
   private Paint mShapePaint = null;
   private int viewIDNum;

   public ReflectItemView(Context var1) {
      this(var1, null, 0);
   }

   public ReflectItemView(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public ReflectItemView(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.mRefPaint = null;
      this.mRefHeight = 80;
      this.mIsDrawShape = false;
      this.mIsReflection = false;
      this.mRadius = 12.0F;
      this.mRefleSpacing = 0;
      this.viewIDNum = 0;
      this.init(var1, var2);
   }

   private void drawRefleCanvas(Canvas var1) {
      if (this.mIsReflection) {
         var1.save();
         int var2 = this.getHeight();
         var1.translate(0, var2 + this.mRefleSpacing);
         this.drawReflection(var1);
         var1.restore();
      }
   }

   private void drawRefleCanvas4_3_18(Canvas var1) {
      if (this.mIsReflection) {
         this.getViewCacheID();
         Bitmap var5 = Bitmap.createBitmap(this.getWidth(), this.mRefHeight, Config.ARGB_8888);
         Canvas var7 = new Canvas(var5);
         var7.drawPaint(this.mClearPaint);
         int var2 = var7.getWidth();
         int var3 = var7.getHeight();
         RectF var6 = new RectF(0.0F, 0.0F, var2, var3);
         Paint var4 = new Paint(1);
         if (this.mIsDrawShape) {
            var7.drawPath(this.getShapePath(var2, var3 + 50, this.mRadius), var4);
            var4.setXfermode(new PorterDuffXfermode(Mode.SRC_IN));
         }

         var7.saveLayer(var6, var4, 31);
         this.drawReflection4_3_18(var7);
         var7.restore();
         var1.save();
         var2 = this.getHeight();
         var1.translate(0, var2 + this.mRefleSpacing);
         var1.drawBitmap(var5, 0.0F, 0.0F, null);
         var1.restore();
      }
   }

   private void drawShapePathCanvas(Canvas var1) {
      if (var1 != null) {
         int var2 = this.getWidth();
         int var3 = this.getHeight();
         if (var2 != 0 && var3 != 0) {
            int var5 = var1.save();
            int var4 = var1.saveLayer(0.0F, 0.0F, var2, var3, null, 31);
            Path var6 = this.getShapePath(var2, var3, this.mRadius);
            super.draw(var1);
            var1.drawPath(var6, this.mShapePaint);
            if (var4 > 0) {
               var1.restoreToCount(var4);
            }

            var1.restoreToCount(var5);
         }
      }
   }

   private int getViewCacheID() {
      if (this.viewIDNum == 0) {
         int var1 = sViewIDNum + 1;
         sViewIDNum = var1;
         this.viewIDNum = var1;
      }

      return this.viewIDNum;
   }

   private void init(Context var1, AttributeSet var2) {
      this.setClipChildren(false);
      this.setClipToPadding(false);
      this.setWillNotDraw(false);
      if (var2 != null) {
         TypedArray var3 = var1.obtainStyledAttributes(var2, R$styleable.reflectItemView);
         this.mIsReflection = var3.getBoolean(R$styleable.reflectItemView_isReflect, false);
         this.mRefHeight = (int)var3.getDimension(R$styleable.reflectItemView_reflect_height, 80.0F);
         this.mIsDrawShape = var3.getBoolean(R$styleable.reflectItemView_isShape, false);
         this.mRadius = var3.getDimension(R$styleable.reflectItemView_radius, 12.0F);
         this.mRefleSpacing = (int)var3.getDimension(R$styleable.reflectItemView_refle_spacing, 0.0F);
         this.setRadius(this.mRadius);
         var3.recycle();
      }

      this.initShapePaint();
      this.initRefPaint();
   }

   private void initRefPaint() {
      if (this.mRefPaint == null) {
         Paint var2 = new Paint(1);
         this.mRefPaint = var2;
         float var1 = this.mRefHeight;
         TileMode var3 = TileMode.CLAMP;
         var2.setShader(new LinearGradient(0.0F, 0.0F, 0.0F, var1, new int[]{1996488704, 1722460842, 5242880, 0}, new float[]{0.0F, 0.1F, 0.9F, 1.0F}, var3));
         this.mRefPaint.setXfermode(new PorterDuffXfermode(Mode.MULTIPLY));
      }

      if (this.mClearPaint == null) {
         Paint var4 = new Paint();
         this.mClearPaint = var4;
         var4.setXfermode(new PorterDuffXfermode(Mode.CLEAR));
      }
   }

   private void initShapePaint() {
      Paint var1 = new Paint();
      this.mShapePaint = var1;
      var1.setAntiAlias(true);
      this.mShapePaint.setXfermode(new PorterDuffXfermode(Mode.DST_IN));
   }

   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public void draw(Canvas var1) {
      if (var1 != null) {
         label30: {
            try {
               if (this.mIsDrawShape && this.mRadius > 0.0F) {
                  this.drawShapePathCanvas(var1);
                  break label30;
               }
            } catch (Exception var4) {
               var4.printStackTrace();
               DiagnosticsLog.append("ReflectItemView", "drawShapePathCanvas failed: " + Log.getStackTraceString(var4));
               return;
            }

            try {
               super.draw(var1);
            } catch (Exception var3) {
               var3.printStackTrace();
               DiagnosticsLog.append("ReflectItemView", "super.draw failed: " + Log.getStackTraceString(var3));
               return;
            }
         }

         try {
            this.drawRefleCanvas(var1);
         } catch (Exception var2) {
            var2.printStackTrace();
            DiagnosticsLog.append("ReflectItemView", "drawRefleCanvas failed: " + Log.getStackTraceString(var2));
         }
      }
   }

   public void drawReflection(Canvas var1) {
      int var3 = this.getWidth();
      int var5 = this.getHeight();
      int var4 = var1.save();
      int var2 = var1.saveLayer(0.0F, 0.0F, var3, this.mRefHeight, null, 31);
      var1.save();
      var1.clipRect(0, 0, this.getWidth(), this.mRefHeight);
      var1.save();
      var1.scale(1.0F, -1.0F);
      var1.translate(0.0F, -this.getHeight());
      super.draw(var1);
      if (this.mIsDrawShape) {
         var1.drawPath(this.getShapePath(var3, var5, this.mRadius), this.mShapePaint);
      }

      var1.restore();
      var1.drawRect(0.0F, 0.0F, this.getWidth(), this.mRefHeight, this.mRefPaint);
      var1.restore();
      if (var2 > 0) {
         var1.restoreToCount(var2);
      }

      var1.restoreToCount(var4);
   }

   public void drawReflection4_3_18(Canvas var1) {
      var1.save();
      var1.clipRect(0, 0, this.getWidth(), this.mRefHeight);
      var1.save();
      var1.scale(1.0F, -1.0F);
      var1.translate(0.0F, -this.getHeight());
      super.draw(var1);
      var1.restore();
      var1.drawRect(0.0F, 0.0F, this.getWidth(), this.mRefHeight, this.mRefPaint);
      var1.restore();
   }

   public int getRefHeight() {
      return this.mRefHeight;
   }

   public Path getShapePath(int var1, int var2, float var3) {
      return DrawUtils.addRoundPath3(this.getWidth(), this.getHeight(), var3);
   }

   public void invalidate() {
      super.invalidate();
   }

   public boolean isDrawShape() {
      return this.mIsDrawShape;
   }

   public boolean isReflection() {
      return this.mIsReflection;
   }

   protected void onDetachedFromWindow() {
      super.onDetachedFromWindow();
   }

   public void setDrawShape(boolean var1) {
      this.mIsDrawShape = var1;
      this.invalidate();
   }

   public void setRadius(float var1) {
      this.mRadius = var1;
      this.invalidate();
   }

   public void setRefHeight(int var1) {
      this.mRefHeight = var1;
      this.invalidate();
   }

   public void setReflection(boolean var1) {
      this.mIsReflection = var1;
      this.invalidate();
   }

   public void setReflectionShader(Shader var1) {
      Paint var2 = this.mRefPaint;
      if (var2 != null) {
         var2.setShader(var1);
         this.invalidate();
      }
   }

   public void setReflectionSpacing(int var1) {
      this.mRefleSpacing = var1;
      this.invalidate();
   }
}
