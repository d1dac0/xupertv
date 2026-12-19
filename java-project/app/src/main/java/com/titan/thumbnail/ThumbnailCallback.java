package com.titan.thumbnail;

import android.graphics.Bitmap;

public interface ThumbnailCallback {
   void onBitmapPrepared(boolean var1, Bitmap var2);

   void onGetThumbnail(boolean var1);
}
