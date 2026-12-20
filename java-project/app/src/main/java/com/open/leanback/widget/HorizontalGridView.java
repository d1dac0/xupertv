package com.open.leanback.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader.TileMode;
import android.util.AttributeSet;
import android.view.View;
import com.open.leanback.R$styleable;

public class HorizontalGridView extends com.open.leanback.widget.a {
   private boolean m;
   private boolean n;
   private Paint o = new Paint();
   private LinearGradient q;
   private int r;
   private int s;
   private LinearGradient u;
   private int v;
   private int w;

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
      // The fading edges are a plain gradient scrim drawn over the children,
      // so no hardware layer is ever needed.
      this.setLayerType(0, null);
      this.setWillNotDraw(!this.m && !this.n);
   }

   @Override
   public void draw(Canvas var1) {
      super.draw(var1);
      boolean var2 = this.m && this.r > 0 && this.i();
      boolean var3 = this.n && this.v > 0 && this.h();
      if (!var2 && !var3) {
         return;
      }

      int var4 = var1.save();
      if (var2) {
         this.o.setShader(this.q);
         int var5 = this.getPaddingLeft() - this.s;
         var1.drawRect(var5 - this.r, 0.0F, var5, this.getHeight(), this.o);
      }

      if (var3) {
         this.o.setShader(this.u);
         int var6 = this.getWidth() - this.getPaddingRight() + this.w;
         var1.drawRect(var6, 0.0F, var6 + this.v, this.getHeight(), this.o);
      }

      var1.restoreToCount(var4);
   }

   protected void g(Context var1, AttributeSet var2) {
      this.e(var1, var2);
      TypedArray var3 = var1.obtainStyledAttributes(var2, R$styleable.a0);
      this.setRowHeight(var3);
      this.setNumRows(var3.getInt(R$styleable.lbHorizontalGridView_numberOfRows, 1));
      var3.recycle();
      this.j();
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
         this.invalidate();
         this.j();
      }
   }

   public final void setFadingLeftEdgeLength(int var1) {
      if (this.r != var1) {
         this.r = var1;
         if (var1 != 0) {
            // Opaque at the very edge, transparent towards the content.
            this.q = new LinearGradient(0.0F, 0.0F, this.r, 0.0F, -16777216, 0, TileMode.CLAMP);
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
         this.invalidate();
         this.j();
      }
   }

   public final void setFadingRightEdgeLength(int var1) {
      if (this.v != var1) {
         this.v = var1;
         if (var1 != 0) {
            // Transparent towards the content, opaque at the very edge.
            this.u = new LinearGradient(0.0F, 0.0F, this.v, 0.0F, 0, -16777216, TileMode.CLAMP);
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
