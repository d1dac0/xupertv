package com.core.sysopt.mark.vod.detail;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import com.module.diagnostics.DiagnosticsLog;
import com.zhy.autolayout.AutoFrameLayout;

public class VodDetailRootView extends AutoFrameLayout {
   public VodDetailRootView(Context var1, AttributeSet var2) {
      super(var1, var2);
   }

   protected void dispatchDraw(Canvas var1) {
      // Trace only on failure: nothing is allocated on the normal draw path.
      try {
         super.dispatchDraw(var1);
      } catch (RuntimeException var3) {
         Log.e("VodDetailRootView", "dispatchDraw failed for " + this, var3);
         DiagnosticsLog.append("VodDetailRootView", "dispatchDraw failed for " + this + ": " + Log.getStackTraceString(var3));
         throw var3;
      }
   }

   @Override
   protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
      super.onLayout(var1, var2, var3, var4, var5);
   }

   @Override
   protected void onMeasure(int var1, int var2) {
      super.onMeasure(var1, var2);
   }
}
