package com.widget.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.GridView;

public class GridViewTV extends GridView {
   public GridViewTV(Context var1) {
      this(var1, null);
   }

   public GridViewTV(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.init(var1, var2);
   }

   private void init(Context var1, AttributeSet var2) {
      this.setChildrenDrawingOrderEnabled(true);
   }

   protected int getChildDrawingOrder(int var1, int var2) {
      if (this.getSelectedItemPosition() != -1) {
         if (this.getFirstVisiblePosition() + var2 == this.getSelectedItemPosition()) {
            return var1 - 1;
         }

         if (var2 == var1 - 1) {
            return this.getSelectedItemPosition() - this.getFirstVisiblePosition();
         }
      }

      return var2;
   }

   public boolean isInTouchMode() {
      boolean var1;
      if (this.hasFocus() && !super.isInTouchMode()) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public void setDefualtSelect(int var1) {
      this.requestFocusFromTouch();
      this.setSelection(var1);
   }
}
