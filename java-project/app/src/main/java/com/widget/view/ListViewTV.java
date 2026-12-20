package com.widget.view;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.ListView;
import com.module.diagnostics.DiagnosticsLog;

public class ListViewTV extends ListView {
   WidgetTvViewBring mWidgetTvViewBring;

   public ListViewTV(Context var1) {
      this(var1, null);
   }

   public ListViewTV(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.init(var1, var2);
   }

   private void init(Context var1, AttributeSet var2) {
      this.setChildrenDrawingOrderEnabled(true);
      this.mWidgetTvViewBring = new WidgetTvViewBring(this);
   }

   public void bringChildToFront(View var1) {
      this.mWidgetTvViewBring.bringChildToFront(this, var1);
   }

   protected void dispatchDraw(Canvas var1) {
      try {
         super.dispatchDraw(var1);
      } catch (Exception var2) {
         var2.printStackTrace();
         DiagnosticsLog.append("ListViewTV", "dispatchDraw failed: " + Log.getStackTraceString(var2));
      }
   }

   protected int getChildDrawingOrder(int var1, int var2) {
      return this.mWidgetTvViewBring.getChildDrawingOrder(var1, var2);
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
