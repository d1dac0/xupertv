package com.youth.banner.transformer;

import android.view.View;

public class AccordionTransformer extends ABaseTransformer {
   @Override
   protected void onTransform(View var1, float var2) {
      float var3;
      if (var2 < 0.0F) {
         var3 = 0.0F;
      } else {
         var3 = var1.getWidth();
      }

      var1.setPivotX(var3);
      if (var2 < 0.0F) {
         var2++;
      } else {
         var2 = 1.0F - var2;
      }

      var1.setScaleX(var2);
   }
}
