package com.widget.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Paint.Align;
import android.util.AttributeSet;
import android.view.View;
import android.view.View.MeasureSpec;
import com.widget.R$styleable;

public class LabelView extends View {
   private static final int DEFAULT_DEGREES = 45;
   private int mBackgroundColor;
   private Paint mBackgroundPaint;
   private boolean mFillTriangle;
   private int mGravity;
   private float mMinSize;
   private float mPadding;
   private Path mPath;
   private boolean mTextAllCaps;
   private boolean mTextBold;
   private int mTextColor;
   private String mTextContent;
   private String mUpperText;
   private Paint mTextPaint = new Paint(1);
   private float mTextSize;

   public LabelView(Context var1) {
      this(var1, null);
   }

   public LabelView(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.mBackgroundPaint = new Paint(1);
      this.mPath = new Path();
      this.obtainAttributes(var1, var2);
      this.mTextPaint.setTextAlign(Align.CENTER);
   }

   private void drawText(int var1, float var2, Canvas var3, float var4, boolean var5) {
      var3.save();
      float var6 = var1 / 2.0F;
      var3.rotate(var2, var6, var6);
      var2 = var4 + this.mPadding * 2.0F;
      if (var5) {
         var2 = -var2 / 2.0F;
      } else {
         var2 /= 2.0F;
      }

      var4 = var1 / 2;
      var6 = (this.mTextPaint.descent() + this.mTextPaint.ascent()) / 2.0F;
      String var7 = this.getDrawText();
      if (var7 != null) {
         var3.drawText(var7, this.getPaddingLeft() + (var1 - this.getPaddingLeft() - this.getPaddingRight()) / 2, var4 - var6 + var2, this.mTextPaint);
      }

      var3.restore();
   }

   private void drawTextWhenFill(int var1, float var2, Canvas var3, boolean var4) {
      var3.save();
      float var5 = var1 / 2.0F;
      var3.rotate(var2, var5, var5);
      int var7;
      if (var4) {
         var7 = -var1 / 4;
      } else {
         var7 = var1 / 4;
      }

      var2 = var7;
      var5 = var1 / 2;
      float var6 = (this.mTextPaint.descent() + this.mTextPaint.ascent()) / 2.0F;
      String var8 = this.getDrawText();
      if (var8 != null) {
         var3.drawText(var8, this.getPaddingLeft() + (var1 - this.getPaddingLeft() - this.getPaddingRight()) / 2, var5 - var6 + var2, this.mTextPaint);
      }
      var3.restore();
   }

   private String getDrawText() {
      if (this.mTextContent == null) {
         return null;
      }
      if (!this.mTextAllCaps) {
         return this.mTextContent;
      }
      if (this.mUpperText == null) {
         this.mUpperText = this.mTextContent.toUpperCase();
      }

      return this.mUpperText;
   }

   private int measureWidth(int var1) {
      int var8 = MeasureSpec.getMode(var1);
      int var6 = MeasureSpec.getSize(var1);
      if (var8 == 1073741824) {
         var1 = var6;
      } else {
         var1 = this.getPaddingLeft();
         int var7 = this.getPaddingRight();
         this.mTextPaint.setColor(this.mTextColor);
         this.mTextPaint.setTextSize(this.mTextSize);
         Paint var9 = this.mTextPaint;
         String var10 = this.getDrawText();
         if (var10 == null) {
            var10 = "";
         }
         double var2 = var1 + var7 + (int)var9.measureText(var10);
         double var4 = Math.sqrt(2.0);
         Double.isNaN(var2);
         var7 = (int)(var2 * var4);
         var1 = var7;
         if (var8 == Integer.MIN_VALUE) {
            var1 = Math.min(var7, var6);
         }

         var1 = Math.max((int)this.mMinSize, var1);
      }

      return var1;
   }

   private void obtainAttributes(Context var1, AttributeSet var2) {
      TypedArray var5 = var1.obtainStyledAttributes(var2, R$styleable.LabelView);
      this.mTextContent = var5.getString(R$styleable.LabelView_lv_text);
      this.mTextColor = var5.getColor(R$styleable.LabelView_lv_text_color, Color.parseColor("#ffffff"));
      this.mTextSize = var5.getDimension(R$styleable.LabelView_lv_text_size, this.sp2px(11.0F));
      this.mTextBold = var5.getBoolean(R$styleable.LabelView_lv_text_bold, true);
      this.mTextAllCaps = var5.getBoolean(R$styleable.LabelView_lv_text_all_caps, true);
      this.mFillTriangle = var5.getBoolean(R$styleable.LabelView_lv_fill_triangle, false);
      this.mBackgroundColor = var5.getColor(R$styleable.LabelView_lv_background_color, Color.parseColor("#FF4081"));
      int var4 = R$styleable.LabelView_lv_min_size;
      float var3;
      if (this.mFillTriangle) {
         var3 = 35.0F;
      } else {
         var3 = 50.0F;
      }

      this.mMinSize = var5.getDimension(var4, this.dp2px(var3));
      this.mPadding = var5.getDimension(R$styleable.LabelView_lv_padding, this.dp2px(3.5F));
      this.mGravity = var5.getInt(R$styleable.LabelView_lv_gravity, 51);
      var5.recycle();
   }

   protected int dp2px(float var1) {
      return (int)(var1 * this.getResources().getDisplayMetrics().density + 0.5F);
   }

   public int getBgColor() {
      return this.mBackgroundColor;
   }

   public int getGravity() {
      return this.mGravity;
   }

   public float getMinSize() {
      return this.mMinSize;
   }

   public float getPadding() {
      return this.mPadding;
   }

   public String getText() {
      return this.mTextContent;
   }

   public int getTextColor() {
      return this.mTextColor;
   }

   public float getTextSize() {
      return this.mTextSize;
   }

   public boolean isFillTriangle() {
      return this.mFillTriangle;
   }

   public boolean isTextAllCaps() {
      return this.mTextAllCaps;
   }

   public boolean isTextBold() {
      return this.mTextBold;
   }

   protected void onDraw(Canvas var1) {
      int var9 = this.getHeight();
      this.mTextPaint.setColor(this.mTextColor);
      this.mTextPaint.setTextSize(this.mTextSize);
      this.mTextPaint.setFakeBoldText(this.mTextBold);
      this.mBackgroundPaint.setColor(this.mBackgroundColor);
      float var6 = this.mTextPaint.descent() - this.mTextPaint.ascent();
      if (this.mFillTriangle) {
         int var10 = this.mGravity;
         if (var10 == 51) {
            this.mPath.reset();
            this.mPath.moveTo(0.0F, 0.0F);
            Path var11 = this.mPath;
            var6 = var9;
            var11.lineTo(0.0F, var6);
            this.mPath.lineTo(var6, 0.0F);
            this.mPath.close();
            var1.drawPath(this.mPath, this.mBackgroundPaint);
            this.drawTextWhenFill(var9, -45.0F, var1, true);
         } else if (var10 == 53) {
            this.mPath.reset();
            Path var26 = this.mPath;
            var6 = var9;
            var26.moveTo(var6, 0.0F);
            this.mPath.lineTo(0.0F, 0.0F);
            this.mPath.lineTo(var6, var6);
            this.mPath.close();
            var1.drawPath(this.mPath, this.mBackgroundPaint);
            this.drawTextWhenFill(var9, 45.0F, var1, true);
         } else if (var10 == 83) {
            this.mPath.reset();
            Path var27 = this.mPath;
            var6 = var9;
            var27.moveTo(0.0F, var6);
            this.mPath.lineTo(0.0F, 0.0F);
            this.mPath.lineTo(var6, var6);
            this.mPath.close();
            var1.drawPath(this.mPath, this.mBackgroundPaint);
            this.drawTextWhenFill(var9, 45.0F, var1, false);
         } else if (var10 == 85) {
            this.mPath.reset();
            Path var28 = this.mPath;
            var6 = var9;
            var28.moveTo(var6, var6);
            this.mPath.lineTo(0.0F, var6);
            this.mPath.lineTo(var6, 0.0F);
            this.mPath.close();
            var1.drawPath(this.mPath, this.mBackgroundPaint);
            this.drawTextWhenFill(var9, -45.0F, var1, false);
         }
      } else {
         double var2 = this.mPadding * 2.0F + var6;
         double var4 = Math.sqrt(2.0);
         Double.isNaN(var2);
         var2 *= var4;
         int var25 = this.mGravity;
         if (var25 == 51) {
            this.mPath.reset();
            Path var29 = this.mPath;
            var4 = var9;
            Double.isNaN(var4);
            float var8 = (float)(var4 - var2);
            var29.moveTo(0.0F, var8);
            var29 = this.mPath;
            float var7 = var9;
            var29.lineTo(0.0F, var7);
            this.mPath.lineTo(var7, 0.0F);
            this.mPath.lineTo(var8, 0.0F);
            this.mPath.close();
            var1.drawPath(this.mPath, this.mBackgroundPaint);
            this.drawText(var9, -45.0F, var1, var6, true);
         } else if (var25 == 53) {
            this.mPath.reset();
            this.mPath.moveTo(0.0F, 0.0F);
            this.mPath.lineTo((float)var2, 0.0F);
            Path var31 = this.mPath;
            float var20 = var9;
            var4 = var9;
            Double.isNaN(var4);
            var31.lineTo(var20, (float)(var4 - var2));
            this.mPath.lineTo(var20, var20);
            this.mPath.close();
            var1.drawPath(this.mPath, this.mBackgroundPaint);
            this.drawText(var9, 45.0F, var1, var6, true);
         } else if (var25 == 83) {
            this.mPath.reset();
            this.mPath.moveTo(0.0F, 0.0F);
            this.mPath.lineTo(0.0F, (float)var2);
            Path var32 = this.mPath;
            var4 = var9;
            Double.isNaN(var4);
            float var23 = (float)(var4 - var2);
            float var21 = var9;
            var32.lineTo(var23, var21);
            this.mPath.lineTo(var21, var21);
            this.mPath.close();
            var1.drawPath(this.mPath, this.mBackgroundPaint);
            this.drawText(var9, 45.0F, var1, var6, false);
         } else if (var25 == 85) {
            this.mPath.reset();
            Path var33 = this.mPath;
            float var24 = var9;
            var33.moveTo(0.0F, var24);
            var33 = this.mPath;
            float var22 = (float)var2;
            var33.lineTo(var22, var24);
            this.mPath.lineTo(var24, var22);
            this.mPath.lineTo(var24, 0.0F);
            this.mPath.close();
            var1.drawPath(this.mPath, this.mBackgroundPaint);
            this.drawText(var9, -45.0F, var1, var6, false);
         }
      }
   }

   protected void onMeasure(int var1, int var2) {
      var1 = this.measureWidth(var1);
      this.setMeasuredDimension(var1, var1);
   }

   public void setBgColor(int var1) {
      this.mBackgroundColor = var1;
      this.invalidate();
   }

   public void setFillTriangle(boolean var1) {
      this.mFillTriangle = var1;
      this.invalidate();
   }

   public void setGravity(int var1) {
      this.mGravity = var1;
   }

   public void setMinSize(float var1) {
      this.mMinSize = this.dp2px(var1);
      this.invalidate();
   }

   public void setPadding(float var1) {
      this.mPadding = this.dp2px(var1);
      this.invalidate();
   }

   public void setText(String var1) {
      this.mTextContent = var1;
      this.mUpperText = null;
      this.invalidate();
   }

   public void setTextAllCaps(boolean var1) {
      this.mTextAllCaps = var1;
      this.mUpperText = null;
      this.invalidate();
   }

   public void setTextBold(boolean var1) {
      this.mTextBold = var1;
      this.invalidate();
   }

   public void setTextColor(int var1) {
      this.mTextColor = var1;
      this.invalidate();
   }

   public void setTextSize(float var1) {
      this.mTextSize = this.sp2px(var1);
      this.invalidate();
   }

   protected int sp2px(float var1) {
      return (int)(var1 * this.getResources().getDisplayMetrics().scaledDensity + 0.5F);
   }
}
