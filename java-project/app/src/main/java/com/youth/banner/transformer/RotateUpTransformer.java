package com.youth.banner.transformer;

import android.view.View;

public class RotateUpTransformer extends ABaseTransformer {
   private static final float ROT_MOD = -15.0F;

   @Override
   protected boolean isPagingEnabled() {
      return true;
   }

   @Override
   protected void onTransform(View var1, float var2) {
      var1.setPivotX(var1.getWidth() * 0.5F);
      var1.setPivotY(0.0F);
      var1.setTranslationX(0.0F);
      var1.setRotation(var2 * -15.0F);
   }
}
