package com.youth.banner.transformer;

import android.view.View;

public class ZoomOutSlideTransformer extends ABaseTransformer {
   private static final float MIN_ALPHA = 0.5F;
   private static final float MIN_SCALE = 0.85F;

   @Override
   protected void onTransform(View var1, float var2) {
      if (var2 >= -1.0F || var2 <= 1.0F) {
         float var3 = var1.getHeight();
         float var5 = var1.getWidth();
         float var6 = Math.max(0.85F, 1.0F - Math.abs(var2));
         float var7 = 1.0F - var6;
         float var4 = var3 * var7 / 2.0F;
         var7 = var7 * var5 / 2.0F;
         var1.setPivotY(var3 * 0.5F);
         var1.setPivotX(var5 * 0.5F);
         if (var2 < 0.0F) {
            var1.setTranslationX(var7 - var4 / 2.0F);
         } else {
            var1.setTranslationX(-var7 + var4 / 2.0F);
         }

         var1.setScaleX(var6);
         var1.setScaleY(var6);
         var1.setAlpha((var6 - 0.85F) / 0.14999998F * 0.5F + 0.5F);
      }
   }
}
