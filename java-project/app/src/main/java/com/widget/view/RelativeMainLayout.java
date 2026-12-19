package com.widget.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.zhy.autolayout.AutoRelativeLayout;

public class RelativeMainLayout extends AutoRelativeLayout {
   WidgetTvViewBring mWidgetTvViewBring;

   public RelativeMainLayout(Context var1) {
      super(var1);
      this.init(var1);
   }

   public RelativeMainLayout(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.init(var1);
   }

   public RelativeMainLayout(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.init(var1);
   }

   private void init(Context var1) {
      this.setChildrenDrawingOrderEnabled(true);
      this.mWidgetTvViewBring = new WidgetTvViewBring(this);
   }

   public void bringChildToFront(View var1) {
      this.mWidgetTvViewBring.bringChildToFront(this, var1);
   }

   protected int getChildDrawingOrder(int var1, int var2) {
      return this.mWidgetTvViewBring.getChildDrawingOrder(var1, var2);
   }
}
