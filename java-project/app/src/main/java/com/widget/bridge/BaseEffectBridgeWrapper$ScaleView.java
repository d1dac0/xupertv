package com.widget.bridge;

import android.view.View;

public class BaseEffectBridgeWrapper$ScaleView {
   private int height;
   final BaseEffectBridgeWrapper this$0;
   private View view;
   private int width;

   public BaseEffectBridgeWrapper$ScaleView(BaseEffectBridgeWrapper var1, View var2) {
      this.this$0 = var1;
      this.view = var2;
   }

   public int getHeight() {
      return this.view.getLayoutParams().height;
   }

   public int getWidth() {
      return this.view.getLayoutParams().width;
   }

   public void setHeight(int var1) {
      this.height = var1;
      android.view.ViewGroup.LayoutParams var2 = this.view.getLayoutParams();
      if (var2.height != var1) {
         var2.height = var1;
         this.view.requestLayout();
      }
   }

   public void setWidth(int var1) {
      this.width = var1;
      android.view.ViewGroup.LayoutParams var2 = this.view.getLayoutParams();
      if (var2.width != var1) {
         var2.width = var1;
         this.view.requestLayout();
      }
   }
}
