package com.youth.banner.transformer;

import android.view.View;

public class RotateDownTransformer extends ABaseTransformer {
   private static final float ROT_MOD = -15.0F;

   @Override
   protected boolean isPagingEnabled() {
      return true;
   }

   @Override
   protected void onTransform(View var1, float var2) {
      float var4 = var1.getWidth();
      float var3 = var1.getHeight();
      var1.setPivotX(var4 * 0.5F);
      var1.setPivotY(var3);
      var1.setRotation(var2 * -15.0F * -1.25F);
   }
}
