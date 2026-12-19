package com.widget.custom.scaleView;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.widget.R$anim;
import com.zhy.autolayout.AutoRelativeLayout;

public class ZoomRelativeLayout extends AutoRelativeLayout {
   private Animation mAnimFocus;
   private Animation mAnimUnFocus;

   public ZoomRelativeLayout(Context var1) {
      this(var1, null);
   }

   public ZoomRelativeLayout(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public ZoomRelativeLayout(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.setFocusable(true);
      this.setFocusableInTouchMode(true);
      this.mAnimFocus = AnimationUtils.loadAnimation(var1, R$anim.scale_big);
      this.mAnimUnFocus = AnimationUtils.loadAnimation(var1, R$anim.scale_normal);
      this.mAnimFocus.setFillAfter(true);
      this.mAnimUnFocus.setFillAfter(true);
   }

   protected void onFocusChanged(boolean var1, int var2, Rect var3) {
      super.onFocusChanged(var1, var2, var3);
      if (var1) {
         // No bringToFront()/root requestLayout(): that forces a full-window
         // measure/layout on every D-pad move. The scale animation draws the
         // focused view larger without changing the layout.
         this.startAnimation(this.mAnimFocus);
      } else {
         this.startAnimation(this.mAnimUnFocus);
      }
   }
}
