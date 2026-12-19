package com.youth.banner.loader;

import android.content.Context;
import android.widget.ImageView;

public abstract class ImageLoader implements ImageLoaderInterface<ImageView> {
   public ImageView createImageView(Context var1, Object var2) {
      return new ImageView(var1);
   }
}
