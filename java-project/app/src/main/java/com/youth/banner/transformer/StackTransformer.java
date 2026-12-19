package com.youth.banner.transformer;

import android.view.View;

public class StackTransformer extends ABaseTransformer {
   @Override
   protected void onTransform(View var1, float var2) {
      float var3 = 0.0F;
      if (var2 < 0.0F) {
         var2 = var3;
      } else {
         var2 = -var1.getWidth() * var2;
      }

      var1.setTranslationX(var2);
   }
}
