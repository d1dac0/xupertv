package com.youth.banner.transformer;

import android.view.View;

public class ZoomInTransformer extends ABaseTransformer {
   @Override
   protected void onTransform(View var1, float var2) {
      float var5 = 0.0F;
      float var3;
      if (var2 < 0.0F) {
         var3 = var2 + 1.0F;
      } else {
         var3 = Math.abs(1.0F - var2);
      }

      var1.setScaleX(var3);
      var1.setScaleY(var3);
      var1.setPivotX(var1.getWidth() * 0.5F);
      var1.setPivotY(var1.getHeight() * 0.5F);
      float var4 = var5;
      if (!(var2 < -1.0F)) {
         if (var2 > 1.0F) {
            var4 = var5;
         } else {
            var4 = 1.0F - (var3 - 1.0F);
         }
      }

      var1.setAlpha(var4);
   }
}
