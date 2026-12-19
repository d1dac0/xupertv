package com.youth.banner.transformer;

import android.graphics.Camera;
import android.graphics.Matrix;
import android.view.View;

public class TabletTransformer extends ABaseTransformer {
   private static final Camera OFFSET_CAMERA = new Camera();
   private static final Matrix OFFSET_MATRIX = new Matrix();
   private static final float[] OFFSET_TEMP_FLOAT = new float[2];

   protected static final float getOffsetXForRotation(float var0, int var1, int var2) {
      Matrix var5 = OFFSET_MATRIX;
      var5.reset();
      Camera var6 = OFFSET_CAMERA;
      var6.save();
      var6.rotateY(Math.abs(var0));
      var6.getMatrix(var5);
      var6.restore();
      var5.preTranslate(-var1 * 0.5F, -var2 * 0.5F);
      float var3 = var1;
      float var4 = var2;
      var5.postTranslate(var3 * 0.5F, 0.5F * var4);
      float[] var9 = OFFSET_TEMP_FLOAT;
      var9[0] = var3;
      var9[1] = var4;
      var5.mapPoints(var9);
      var4 = var9[0];
      if (var0 > 0.0F) {
         var0 = 1.0F;
      } else {
         var0 = -1.0F;
      }

      return (var3 - var4) * var0;
   }

   @Override
   protected void onTransform(View var1, float var2) {
      float var3;
      if (var2 < 0.0F) {
         var3 = 30.0F;
      } else {
         var3 = -30.0F;
      }

      var2 = var3 * Math.abs(var2);
      var1.setTranslationX(getOffsetXForRotation(var2, var1.getWidth(), var1.getHeight()));
      var1.setPivotX(var1.getWidth() * 0.5F);
      var1.setPivotY(0.0F);
      var1.setRotationY(var2);
   }
}
