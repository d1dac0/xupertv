package com.open.leanback.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Bitmap.Config;
import android.graphics.PorterDuff.Mode;
import android.graphics.Shader.TileMode;
import android.util.AttributeSet;
import android.view.View;
import com.open.leanback.R$styleable;

public class HorizontalGridView extends com.open.leanback.widget.a {
   private boolean m;
   private boolean n;
   private Paint o = new Paint();
   private Bitmap p;
   private LinearGradient q;
   private int r;
   private int s;
   private Bitmap t;
   private LinearGradient u;
   private int v;
   private int w;
   private Rect x = new Rect();
   private final Canvas mReuseCanvas = new Canvas();

   public HorizontalGridView(Context var1) {
      this(var1, null);
   }

   public HorizontalGridView(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public HorizontalGridView(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      super.a.setOrientation(0);
      this.g(var1, var2);
   }

   private Bitmap getTempBitmapHigh() {
      Bitmap var1 = this.t;
      if (var1 == null || var1.getWidth() != this.v || this.t.getHeight() != this.getHeight()) {
         this.t = Bitmap.createBitmap(this.v, this.getHeight(), Config.ARGB_8888);
      }

      return this.t;
   }

   private Bitmap getTempBitmapLow() {
      Bitmap var1 = this.p;
      if (var1 == null || var1.getWidth() != this.r || this.p.getHeight() != this.getHeight()) {
         this.p = Bitmap.createBitmap(this.r, this.getHeight(), Config.ARGB_8888);
      }

      return this.p;
   }

   private boolean h() {
      if (!this.n) {
         return false;
      }

      for (int var1 = this.getChildCount() - 1; var1 >= 0; var1--) {
         View var2 = this.getChildAt(var1);
         if (super.a.K(var2) > this.getWidth() - this.getPaddingRight() + this.w) {
            return true;
         }
      }

      return false;
   }

   private boolean i() {
      if (!this.m) {
         return false;
      }

      int var2 = this.getChildCount();

      for (int var1 = 0; var1 < var2; var1++) {
         View var3 = this.getChildAt(var1);
         if (super.a.J(var3) < this.getPaddingLeft() - this.s) {
            return true;
         }
      }

      return false;
   }

   private void j() {
      if (!this.m && !this.n) {
         this.setLayerType(0, null);
         this.setWillNotDraw(true);
      } else {
         this.setLayerType(2, null);
         this.setWillNotDraw(false);
      }
   }

   @Override
   public void draw(Canvas var1) {
      boolean var9 = this.i();
      boolean var8 = this.h();
      if (!var9) {
         this.p = null;
      }

      if (!var8) {
         this.t = null;
      }

      if (!var9 && !var8) {
         super.draw(var1);
      } else {
         int var3;
         if (this.m) {
            var3 = this.getPaddingLeft() - this.s - this.r;
         } else {
            var3 = 0;
         }

         int var4;
         if (this.n) {
            var4 = this.getWidth() - this.getPaddingRight() + this.w + this.v;
         } else {
            var4 = this.getWidth();
         }

         int var7 = var1.save();
         int var5;
         if (this.m) {
            var5 = this.r;
         } else {
            var5 = 0;
         }

         int var6;
         if (this.n) {
            var6 = this.v;
         } else {
            var6 = 0;
         }

         var1.clipRect(var5 + var3, 0, var4 - var6, this.getHeight());
         super.draw(var1);
         var1.restoreToCount(var7);
         Canvas var10 = this.mReuseCanvas;
         Rect var11 = this.x;
         var11.top = 0;
         var11.bottom = this.getHeight();
         if (var9 && this.r > 0) {
            Bitmap var18 = this.getTempBitmapLow();
            var18.eraseColor(0);
            var10.setBitmap(var18);
            var5 = var10.save();
            var10.clipRect(0, 0, this.r, this.getHeight());
            float var2 = -var3;
            var10.translate(var2, 0.0F);
            super.draw(var10);
            var10.restoreToCount(var5);
            this.o.setShader(this.q);
            var10.drawRect(0.0F, 0.0F, this.r, this.getHeight(), this.o);
            Rect var12 = this.x;
            var12.left = 0;
            var12.right = this.r;
            var1.translate(var3, 0.0F);
            var12 = this.x;
            var1.drawBitmap(var18, var12, var12, null);
            var1.translate(var2, 0.0F);
         }

         if (var8 && this.v > 0) {
            Bitmap var19 = this.getTempBitmapHigh();
            var19.eraseColor(0);
            var10.setBitmap(var19);
            var3 = var10.save();
            var10.clipRect(0, 0, this.v, this.getHeight());
            var10.translate(-(var4 - this.v), 0.0F);
            super.draw(var10);
            var10.restoreToCount(var3);
            this.o.setShader(this.u);
            var10.drawRect(0.0F, 0.0F, this.v, this.getHeight(), this.o);
            Rect var16 = this.x;
            var16.left = 0;
            var3 = this.v;
            var16.right = var3;
            var1.translate(var4 - var3, 0.0F);
            Rect var17 = this.x;
            var1.drawBitmap(var19, var17, var17, null);
            var1.translate(-(var4 - this.v), 0.0F);
         }
      }
   }

   protected void g(Context var1, AttributeSet var2) {
      this.e(var1, var2);
      TypedArray var3 = var1.obtainStyledAttributes(var2, R$styleable.a0);
      this.setRowHeight(var3);
      this.setNumRows(var3.getInt(R$styleable.lbHorizontalGridView_numberOfRows, 1));
      var3.recycle();
      this.j();
      Paint var4 = new Paint();
      this.o = var4;
      var4.setXfermode(new PorterDuffXfermode(Mode.DST_IN));
   }

   public final boolean getFadingLeftEdge() {
      return this.m;
   }

   public final int getFadingLeftEdgeLength() {
      return this.r;
   }

   public final int getFadingLeftEdgeOffset() {
      return this.s;
   }

   public final boolean getFadingRightEdge() {
      return this.n;
   }

   public final int getFadingRightEdgeLength() {
      return this.v;
   }

   public final int getFadingRightEdgeOffset() {
      return this.w;
   }

   public final void setFadingLeftEdge(boolean var1) {
      if (this.m != var1) {
         this.m = var1;
         if (!var1) {
            this.p = null;
         }

         this.invalidate();
         this.j();
      }
   }

   public final void setFadingLeftEdgeLength(int var1) {
      if (this.r != var1) {
         this.r = var1;
         if (var1 != 0) {
            this.q = new LinearGradient(0.0F, 0.0F, this.r, 0.0F, 0, -16777216, TileMode.CLAMP);
         } else {
            this.q = null;
         }

         this.invalidate();
      }
   }

   public final void setFadingLeftEdgeOffset(int var1) {
      if (this.s != var1) {
         this.s = var1;
         this.invalidate();
      }
   }

   public final void setFadingRightEdge(boolean var1) {
      if (this.n != var1) {
         this.n = var1;
         if (!var1) {
            this.t = null;
         }

         this.invalidate();
         this.j();
      }
   }

   public final void setFadingRightEdgeLength(int var1) {
      if (this.v != var1) {
         this.v = var1;
         if (var1 != 0) {
            this.u = new LinearGradient(0.0F, 0.0F, this.v, 0.0F, -16777216, 0, TileMode.CLAMP);
         } else {
            this.u = null;
         }

         this.invalidate();
      }
   }

   public final void setFadingRightEdgeOffset(int var1) {
      if (this.w != var1) {
         this.w = var1;
         this.invalidate();
      }
   }

   public void setNumRows(int var1) {
      super.a.j1(var1);
      this.requestLayout();
   }

   public void setRowHeight(int var1) {
      super.a.o1(var1);
      this.requestLayout();
   }

   void setRowHeight(TypedArray var1) {
      int var2 = R$styleable.lbHorizontalGridView_rowHeight;
      if (var1.peekValue(var2) != null) {
         this.setRowHeight(var1.getLayoutDimension(var2, 0));
      }
   }
}
