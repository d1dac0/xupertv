package com.module.view;

import android.content.Context;
import android.widget.ImageView;
import com.bumptech.glide.l;
import com.module.R$color;
import com.youth.banner.loader.ImageLoader;
import ne.k;
import xa.b0;

public final class MFInfoBar$a extends ImageLoader {
   @Override
   public void displayImage(Context var1, Object var2, ImageView var3) {
      k.f(var1, "context");
      k.f(var3, "imageView");
      l var5 = com.bumptech.glide.c.u(var1.getApplicationContext());
      k.e(var5, "with(context.applicationContext)");
      com.bumptech.glide.k var6 = b0.g(var5, String.valueOf(var2), false);
      int var4 = R$color.transparent;
      ((com.bumptech.glide.k)((com.bumptech.glide.k)var6.c0(var4)).j(var4)).E0(var3);
   }
}
