package com.youth.banner;

import android.content.Context;
import android.view.animation.Interpolator;
import android.widget.Scroller;

public class BannerScroller extends Scroller {
   private int mDuration = 800;

   public BannerScroller(Context var1) {
      super(var1);
   }

   public BannerScroller(Context var1, Interpolator var2) {
      super(var1, var2);
   }

   public BannerScroller(Context var1, Interpolator var2, boolean var3) {
      super(var1, var2, var3);
   }

   public void setDuration(int var1) {
      this.mDuration = var1;
   }

   public void startScroll(int var1, int var2, int var3, int var4) {
      super.startScroll(var1, var2, var3, var4, this.mDuration);
   }

   public void startScroll(int var1, int var2, int var3, int var4, int var5) {
      super.startScroll(var1, var2, var3, var4, this.mDuration);
   }
}
