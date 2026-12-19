package com.youth.banner.transformer;

import android.view.View;

public class CubeInTransformer extends ABaseTransformer {
   @Override
   public boolean isPagingEnabled() {
      return true;
   }

   @Override
   protected void onTransform(View var1, float var2) {
      float var3;
      if (var2 > 0.0F) {
         var3 = 0.0F;
      } else {
         var3 = var1.getWidth();
      }

      var1.setPivotX(var3);
      var1.setPivotY(0.0F);
      var1.setRotationY(var2 * -90.0F);
   }
}
