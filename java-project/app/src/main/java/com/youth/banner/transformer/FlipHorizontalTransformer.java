package com.youth.banner.transformer;

import android.view.View;

public class FlipHorizontalTransformer extends ABaseTransformer {
   @Override
   protected void onPostTransform(View var1, float var2) {
      super.onPostTransform(var1, var2);
      if (var2 > -0.5F && var2 < 0.5F) {
         var1.setVisibility(0);
      } else {
         var1.setVisibility(4);
      }
   }

   @Override
   protected void onTransform(View var1, float var2) {
      float var3 = var2 * 180.0F;
      if (!(var3 > 90.0F) && !(var3 < -90.0F)) {
         var2 = 1.0F;
      } else {
         var2 = 0.0F;
      }

      var1.setAlpha(var2);
      var1.setPivotX(var1.getWidth() * 0.5F);
      var1.setPivotY(var1.getHeight() * 0.5F);
      var1.setRotationY(var3);
   }
}
