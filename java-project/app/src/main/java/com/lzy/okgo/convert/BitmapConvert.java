package com.lzy.okgo.convert;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Bitmap.Config;
import android.graphics.BitmapFactory.Options;
import android.widget.ImageView.ScaleType;
import okhttp3.Response;
import okhttp3.ResponseBody;

public class BitmapConvert implements Converter<Bitmap> {
   private Config decodeConfig;
   private int maxHeight;
   private int maxWidth;
   private ScaleType scaleType;

   public BitmapConvert() {
      this(1000, 1000, Config.ARGB_8888, ScaleType.CENTER_INSIDE);
   }

   public BitmapConvert(int var1, int var2) {
      this(var1, var2, Config.ARGB_8888, ScaleType.CENTER_INSIDE);
   }

   public BitmapConvert(int var1, int var2, Config var3, ScaleType var4) {
      this.maxWidth = var1;
      this.maxHeight = var2;
      this.decodeConfig = var3;
      this.scaleType = var4;
   }

   private static int findBestSampleSize(int var0, int var1, int var2, int var3) {
      double var6 = var0;
      double var4 = var2;
      Double.isNaN(var6);
      Double.isNaN(var4);
      var4 = var6 / var4;
      double var8 = var1;
      var6 = var3;
      Double.isNaN(var8);
      Double.isNaN(var6);
      var4 = Math.min(var4, var8 / var6);
      float var10 = 1.0F;

      while (true) {
         float var11 = 2.0F * var10;
         if (!(var11 <= var4)) {
            return (int)var10;
         }

         var10 = var11;
      }
   }

   private static int getResizedDimension(int var0, int var1, int var2, int var3, ScaleType var4) {
      if (var0 == 0 && var1 == 0) {
         return var2;
      }

      if (var4 == ScaleType.FIT_XY) {
         return var0 == 0 ? var2 : var0;
      }

      if (var0 == 0) {
         double var16 = var1;
         double var12 = var3;
         Double.isNaN(var16);
         Double.isNaN(var12);
         var12 = var16 / var12;
         var16 = var2;
         Double.isNaN(var16);
         return (int)(var16 * var12);
      }

      if (var1 == 0) {
         return var0;
      }

      double var7 = var3;
      double var5 = var2;
      Double.isNaN(var7);
      Double.isNaN(var5);
      var5 = var7 / var5;
      if (var4 == ScaleType.CENTER_CROP) {
         double var18 = var0;
         Double.isNaN(var18);
         var7 = var1;
         if (var18 * var5 < var7) {
            Double.isNaN(var7);
            var0 = (int)(var7 / var5);
         }

         return var0;
      } else {
         var7 = var0;
         Double.isNaN(var7);
         double var9 = var1;
         if (var7 * var5 > var9) {
            Double.isNaN(var9);
            var0 = (int)(var9 / var5);
         }

         return var0;
      }
   }

   private Bitmap parse(byte[] var1) {
      Options var6 = new Options();
      Bitmap var7;
      if (this.maxWidth == 0 && this.maxHeight == 0) {
         var6.inPreferredConfig = this.decodeConfig;
         var7 = BitmapFactory.decodeByteArray(var1, 0, var1.length, var6);
      } else {
         var6.inJustDecodeBounds = true;
         BitmapFactory.decodeByteArray(var1, 0, var1.length, var6);
         int var5 = var6.outWidth;
         int var2 = var6.outHeight;
         int var4 = getResizedDimension(this.maxWidth, this.maxHeight, var5, var2, this.scaleType);
         int var3 = getResizedDimension(this.maxHeight, this.maxWidth, var2, var5, this.scaleType);
         var6.inJustDecodeBounds = false;
         var6.inSampleSize = findBestSampleSize(var5, var2, var4, var3);
         Bitmap var8 = BitmapFactory.decodeByteArray(var1, 0, var1.length, var6);
         var7 = var8;
         if (var8 != null) {
            if (var8.getWidth() <= var4) {
               Bitmap var9 = var8;
               if (var8.getHeight() <= var3) {
                  return var9;
               }
            }

            var7 = Bitmap.createScaledBitmap(var8, var4, var3, true);
            var8.recycle();
         }
      }

      return var7;
   }

   public Bitmap convertResponse(Response var1) {
      ResponseBody var2 = var1.body();
      return var2 == null ? null : this.parse(var2.bytes());
   }
}
