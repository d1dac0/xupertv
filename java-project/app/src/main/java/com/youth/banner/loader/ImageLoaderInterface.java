package com.youth.banner.loader;

import android.content.Context;
import android.view.View;
import java.io.Serializable;

public interface ImageLoaderInterface<T extends View> extends Serializable {
   T createImageView(Context var1, Object var2);

   void displayImage(Context var1, Object var2, T var3);
}
