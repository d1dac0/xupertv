package com.widget.bridge;

import android.animation.Animator;
import android.animation.Animator.AnimatorListener;
import android.view.View;
import com.widget.view.MainUpView;

class RecyclerViewBridge$1 implements AnimatorListener {
   final RecyclerViewBridge this$0;
   final View val$focusView;

   RecyclerViewBridge$1(RecyclerViewBridge var1, View var2) {
      this.this$0 = var1;
      this.val$focusView = var2;
   }

   public void onAnimationCancel(Animator var1) {
   }

   public void onAnimationEnd(Animator var1) {
      MainUpView var3 = this.this$0.getMainUpView();
      byte var2;
      if (this.this$0.isVisibleWidget()) {
         var2 = 8;
      } else {
         var2 = 0;
      }

      var3.setVisibility(var2);
      if (this.this$0.getNewAnimatorListener() != null) {
         this.this$0.getNewAnimatorListener().onAnimationEnd(this.this$0, this.val$focusView, var1);
      }

      this.this$0.calibrationBorder();
   }

   public void onAnimationRepeat(Animator var1) {
   }

   public void onAnimationStart(Animator var1) {
      if (this.this$0.isVisibleWidget()) {
         this.this$0.getMainUpView().setVisibility(8);
      }

      RecyclerViewBridge var2 = this.this$0;
      if (var2.isHideFirstBridge) {
         var2.isHideFirstBridge = false;
         var2.getMainUpView().setVisibility(8);
      }

      if (this.this$0.getNewAnimatorListener() != null) {
         this.this$0.getNewAnimatorListener().onAnimationStart(this.this$0, this.val$focusView, var1);
      }
   }
}
