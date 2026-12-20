package com.core.sysopt.mark;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import androidx.appcompat.widget.r;
import com.module.diagnostics.DiagnosticsLog;

public class TraceRecycledImageView extends r {
   public TraceRecycledImageView(Context var1, AttributeSet var2) {
      super(var1, var2);
   }

   protected void onDraw(Canvas var1) {
      try {
         super.onDraw(var1);
      } catch (RuntimeException var3) {
         StringBuilder var4 = new StringBuilder();
         var4.append("find exception and view is ");
         var4.append(this);
         Log.e("TraceRecycledImageView", var4.toString());
         DiagnosticsLog.append("TraceRecycledImageView", "onDraw failed for " + this + ": " + Log.getStackTraceString(var3));
         throw var3;
      }
   }
}
