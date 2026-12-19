package com.swlauthnew.view;

class ScrollTextView$1 implements Runnable {
   final ScrollTextView this$0;

   ScrollTextView$1(ScrollTextView var1) {
      this.this$0 = var1;
   }

   @Override
   public void run() {
      int var4 = this.this$0.getHeight();
      int var6 = this.this$0.getPaddingBottom();
      int var7 = this.this$0.getPaddingTop();
      int var3 = this.this$0.getScrollY();
      int var8 = this.this$0.getLineHeight();
      int var5 = this.this$0.getLineCount();
      double var1 = Math.floor((var4 - var6 - var7) / var8);
      if (!(var5 <= var1)) {
         if (var3 >= var5 * var8) {
            this.this$0.scrollTo(0, 0);
            this.this$0.mHandler.postDelayed(this, 1000L);
         } else {
            this.this$0.scrollBy(0, 1);
            this.this$0.mHandler.postDelayed(this, 100L);
         }
      }
   }
}
