package com.youth.banner.transformer;

import android.view.View;

public class CubeOutTransformer extends ABaseTransformer {
   @Override
   public boolean isPagingEnabled() {
      return true;
   }

   @Override
   protected void onTransform(View var1, float var2) {
      float var3 = 0.0F;
      if (var2 < 0.0F) {
         var3 = var1.getWidth();
      }

      var1.setPivotX(var3);
      var1.setPivotY(var1.getHeight() * 0.5F);
      var1.setRotationY(var2 * 90.0F);
   }
}
