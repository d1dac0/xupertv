package com.module.view;

import android.animation.Animator;
import android.animation.Animator.AnimatorListener;
import android.widget.ImageView;
import com.module.R$id;
import ne.k;

public final class MFInfoBar$k$a implements AnimatorListener {
   final MFInfoBar a;

   MFInfoBar$k$a(MFInfoBar var1) {
      this.a = var1;
   }

   public void onAnimationCancel(Animator var1) {
      k.f(var1, "animation");
      if (!this.a.k0()) {
         MFInfoBar var4 = this.a;
         int var3 = R$id.mIvPlayStatus;
         boolean var2;
         if (((ImageView)var4.z(var3)).getTranslationX() == 0.0F) {
            var2 = true;
         } else {
            var2 = false;
         }

         if (!var2) {
            ((ImageView)this.a.z(var3)).setTranslationX(0.0F);
            ((ImageView)this.a.z(var3)).setTranslationY(0.0F);
         }
      }
   }

   public void onAnimationEnd(Animator var1) {
      k.f(var1, "animation");
      if (!this.a.k0()) {
         MFInfoBar var4 = this.a;
         int var3 = R$id.mIvPlayStatus;
         boolean var2;
         if (((ImageView)var4.z(var3)).getTranslationX() == 0.0F) {
            var2 = true;
         } else {
            var2 = false;
         }

         if (!var2) {
            ((ImageView)this.a.z(var3)).setTranslationX(0.0F);
            ((ImageView)this.a.z(var3)).setTranslationY(0.0F);
         }
      }
   }

   public void onAnimationRepeat(Animator var1) {
      k.f(var1, "animation");
   }

   public void onAnimationStart(Animator var1) {
      k.f(var1, "animation");
   }
}
