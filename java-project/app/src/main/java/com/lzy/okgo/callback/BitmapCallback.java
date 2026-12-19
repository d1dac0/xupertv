package com.lzy.okgo.callback;

import android.graphics.Bitmap;
import android.graphics.Bitmap.Config;
import android.widget.ImageView.ScaleType;
import com.lzy.okgo.convert.BitmapConvert;
import okhttp3.Response;

public abstract class BitmapCallback extends AbsCallback<Bitmap> {
   private BitmapConvert convert;

   public BitmapCallback() {
      this.convert = new BitmapConvert();
   }

   public BitmapCallback(int var1, int var2) {
      this.convert = new BitmapConvert(var1, var2);
   }

   public BitmapCallback(int var1, int var2, Config var3, ScaleType var4) {
      this.convert = new BitmapConvert(var1, var2, var3, var4);
   }

   public Bitmap convertResponse(Response var1) {
      Bitmap var2 = this.convert.convertResponse(var1);
      var1.close();
      return var2;
   }
}
