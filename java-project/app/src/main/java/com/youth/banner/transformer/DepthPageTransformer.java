package com.youth.banner.transformer;

import android.view.View;

public class DepthPageTransformer extends ABaseTransformer {
   private static final float MIN_SCALE = 0.75F;

   @Override
   protected boolean isPagingEnabled() {
      return true;
   }

   @Override
   protected void onTransform(View var1, float var2) {
      if (var2 <= 0.0F) {
         var1.setTranslationX(0.0F);
         var1.setScaleX(1.0F);
         var1.setScaleY(1.0F);
      } else if (var2 <= 1.0F) {
         float var3 = (1.0F - Math.abs(var2)) * 0.25F + 0.75F;
         var1.setAlpha(1.0F - var2);
         var1.setPivotY(var1.getHeight() * 0.5F);
         var1.setTranslationX(var1.getWidth() * -var2);
         var1.setScaleX(var3);
         var1.setScaleY(var3);
      }
   }
}
