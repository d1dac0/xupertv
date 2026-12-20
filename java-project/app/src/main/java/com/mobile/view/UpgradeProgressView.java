package com.mobile.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Paint.Cap;
import android.graphics.Paint.FontMetrics;
import android.graphics.Paint.Style;
import android.graphics.Shader.TileMode;
import android.util.AttributeSet;
import android.view.View;
import com.mobile.autoupdate.R$color;
import zd.b;

public class UpgradeProgressView extends View {
   private int a = 0;
   private String aText = "0%";
   private float b;
   private float c = 0.0F;
   private Paint d;
   private Paint e;
   private Paint f;
   private final RectF g = new RectF();
   private int mCachedWidth = -1;
   private int mCachedHeight = -1;
   private int mStartColor;
   private int mEndColor;
   private LinearGradient mGradient;

   public UpgradeProgressView(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.a();
   }

   private void a() {
      Paint var1 = new Paint(5);
      this.d = var1;
      var1.setStrokeCap(Cap.ROUND);
      this.d.setStyle(Style.FILL_AND_STROKE);
      this.d.setColor(Color.parseColor("#45454d"));
      this.e = new Paint(5);
      var1 = new Paint(5);
      this.f = var1;
      var1.setColor(-1);
      this.f.setTextSize(zd.b.j(24));
   }

   protected void onDraw(Canvas var1) {
      super.onDraw(var1);
      float var2 = this.b;
      float var4 = this.getMeasuredWidth();
      float var3 = this.b;
      var1.drawLine(var2, var2, var4 - var3, var3, this.d);
      var3 = this.a * 1.0F * this.getMeasuredWidth() / 100.0F;
      RectF var5 = this.g;
      var5.left = 0.0F;
      var5.top = 0.0F;
      var5.right = var3;
      var5.bottom = this.getMeasuredHeight();
      var5 = this.g;
      var2 = this.b;
      var1.drawRoundRect(var5, var2, var2, this.e);
      String var11 = this.aText;
      if (this.a <= 10) {
         var2 = var3 + this.b;
      } else {
         var2 = var3 - this.f.measureText(var11) - this.b;
      }

      var1.drawText(var11, var2, this.c, this.f);
   }

   protected void onMeasure(int var1, int var2) {
      super.onMeasure(var1, var2);
      this.b = this.getMeasuredHeight() * 1.0F / 2.0F;
      this.d.setStrokeWidth(this.getMeasuredHeight());
      int var4 = this.getMeasuredWidth();
      int var3 = this.getMeasuredHeight();
      // The gradient only depends on the measured size and the two colors, so
      // rebuild it (and look the colors up) only when the size changes.
      if (this.mGradient == null || this.mCachedWidth != var4 || this.mCachedHeight != var3) {
         this.mCachedWidth = var4;
         this.mCachedHeight = var3;
         this.mStartColor = this.getResources().getColor(R$color.download_progress_start_color);
         this.mEndColor = this.getResources().getColor(R$color.download_progress_end_color);
         this.mGradient = new LinearGradient(
            0.0F, 0.0F, var4, var3, new int[]{this.mStartColor, this.mEndColor}, null, TileMode.CLAMP);
      }

      this.e.setShader(this.mGradient);
      this.e.setStrokeWidth(this.getMeasuredHeight());
      FontMetrics var11 = this.f.getFontMetrics();
      float var6 = this.b;
      float var7 = var11.bottom;
      this.c = var6 + (var7 - var11.top) / 2.0F - var7;
   }

   public void setInvalid(boolean var1) {
      LinearGradient var11;
      if (var1) {
         float var2 = this.getMeasuredWidth();
         float var3 = this.getMeasuredHeight();
         int var4 = Color.parseColor("#5c5c66");
         int var5 = Color.parseColor("#5c5c66");
         TileMode var6 = TileMode.CLAMP;
         var11 = new LinearGradient(0.0F, 0.0F, var2, var3, new int[]{var4, var5}, null, var6);
      } else {
         float var8 = this.getMeasuredWidth();
         float var7 = this.getMeasuredHeight();
         int var9 = this.getResources().getColor(R$color.download_progress_start_color);
         int var10 = this.getResources().getColor(R$color.download_progress_end_color);
         TileMode var12 = TileMode.CLAMP;
         var11 = new LinearGradient(0.0F, 0.0F, var8, var7, new int[]{var9, var10}, null, var12);
      }

      this.e.setShader(var11);
      this.invalidate();
   }

   public void setProgress(int var1) {
      if (var1 >= 0 && var1 <= 100) {
         this.a = var1;
         this.aText = var1 + "%";
         this.invalidate();
      }
   }
}
