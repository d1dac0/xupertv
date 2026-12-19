package com.youth.banner.transformer;

import android.view.View;

public class BackgroundToForegroundTransformer extends ABaseTransformer {
   @Override
   protected void onTransform(View var1, float var2) {
      float var4 = var1.getHeight();
      float var5 = var1.getWidth();
      float var3 = 1.0F;
      if (!(var2 < 0.0F)) {
         var3 = Math.abs(1.0F - var2);
      }

      var3 = ABaseTransformer.min(var3, 0.5F);
      var1.setScaleX(var3);
      var1.setScaleY(var3);
      var1.setPivotX(var5 * 0.5F);
      var1.setPivotY(var4 * 0.5F);
      if (var2 < 0.0F) {
         var2 = var5 * var2;
      } else {
         var2 = -var5 * var2 * 0.25F;
      }

      var1.setTranslationX(var2);
   }
}
