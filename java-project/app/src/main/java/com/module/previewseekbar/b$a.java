package com.module.previewseekbar;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

class b$a extends AnimatorListenerAdapter {
   final b a;

   b$a(b var1) {
      this.a = var1;
   }

   public void onAnimationEnd(Animator var1) {
      super.onAnimationEnd(var1);
      this.a.c.setVisibility(4);
   }
}
