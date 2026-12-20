package com.core.sysopt.mark.welcome;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.LinearLayout;
import com.module.diagnostics.DiagnosticsLog;

public class WelcomeRootView extends LinearLayout {
   public WelcomeRootView(Context var1, AttributeSet var2) {
      super(var1, var2);
   }

   protected void dispatchDraw(Canvas var1) {
      try {
         super.dispatchDraw(var1);
      } catch (RuntimeException var3) {
         StringBuilder var4 = new StringBuilder();
         var4.append("find exception and view is ");
         var4.append(this);
         Log.e("WelcomeRootView", var4.toString());
         DiagnosticsLog.append("WelcomeRootView", "dispatchDraw failed for " + this + ": " + Log.getStackTraceString(var3));
         throw var3;
      }
   }

   protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
      super.onLayout(var1, var2, var3, var4, var5);
   }

   protected void onMeasure(int var1, int var2) {
      super.onMeasure(var1, var2);
   }
}
