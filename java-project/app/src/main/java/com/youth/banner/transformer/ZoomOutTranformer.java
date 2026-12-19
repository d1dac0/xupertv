package com.youth.banner.transformer;

import android.view.View;

public class ZoomOutTranformer extends ABaseTransformer {
   @Override
   protected void onTransform(View var1, float var2) {
      float var3 = Math.abs(var2) + 1.0F;
      var1.setScaleX(var3);
      var1.setScaleY(var3);
      var1.setPivotX(var1.getWidth() * 0.5F);
      var1.setPivotY(var1.getHeight() * 0.5F);
      if (!(var2 < -1.0F) && !(var2 > 1.0F)) {
         var3 = 1.0F - (var3 - 1.0F);
      } else {
         var3 = 0.0F;
      }

      var1.setAlpha(var3);
      if (var2 == -1.0F) {
         var1.setTranslationX(var1.getWidth() * -1);
      }
   }
}
