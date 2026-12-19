package com.swlauthnew.view;

import android.content.Context;
import android.os.Handler;
import android.util.AttributeSet;
import android.widget.TextView;
import android.widget.TextView.BufferType;

public class ScrollTextView extends TextView {
   Handler mHandler;
   Runnable mRunnable;

   public ScrollTextView(Context var1) {
      this(var1, null);
   }

   public ScrollTextView(Context var1, AttributeSet var2) {
      super(var1, var2);
   }

   private void initSrcoll() {
      if (this.mHandler == null) {
         this.mHandler = new Handler();
      }

      if (this.mRunnable == null) {
         this.mRunnable = new ScrollTextView$1(this);
      }
   }

   private void startScroll() {
      this.initSrcoll();
      this.scrollTo(0, 0);
      this.mHandler.removeCallbacks(this.mRunnable);
      this.mHandler.postDelayed(this.mRunnable, 3000L);
   }

   protected void onDetachedFromWindow() {
      super.onDetachedFromWindow();
      Handler var1 = this.mHandler;
      if (var1 != null) {
         var1.removeCallbacksAndMessages(null);
      }
   }

   public void setText(CharSequence var1, BufferType var2) {
      super.setText(var1, var2);
      this.startScroll();
   }
}
