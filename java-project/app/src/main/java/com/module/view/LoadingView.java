package com.module.view;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.module.R$id;
import com.module.R$layout;
import com.module.R$styleable;

public class LoadingView extends LinearLayout {
   private ImageView a;
   private ObjectAnimator b = null;

   public LoadingView(Context var1) {
      this(var1, null);
   }

   public LoadingView(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public LoadingView(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      TypedArray var4 = var1.obtainStyledAttributes(var2, R$styleable.l0);
      Drawable var6 = var4.getDrawable(R$styleable.LoadingView_anim);
      var4.recycle();
      ImageView var5 = (ImageView)LayoutInflater.from(var1).inflate(R$layout.layout_loading, this, true).findViewById(R$id.loading_image);
      this.a = var5;
      if (var6 != null) {
         var5.setBackgroundDrawable(var6);
      }
   }

   private ObjectAnimator a() {
      if (this.b == null) {
         ObjectAnimator var1 = ObjectAnimator.ofFloat(this.a, "rotation", new float[]{0.0F, 360.0F});
         this.b = var1;
         var1.setDuration(1500L);
         this.b.setRepeatCount(-1);
         this.b.setRepeatMode(1);
         this.b.setInterpolator(new LinearInterpolator());
      }

      return this.b;
   }

   private void b() {
      ObjectAnimator var1 = this.a();
      if (!var1.isRunning()) {
         var1.start();
      }
   }

   private void c() {
      ObjectAnimator var1 = this.a();
      if (var1.isRunning()) {
         var1.cancel();
      }

      this.b = null;
   }

   protected void onDetachedFromWindow() {
      super.onDetachedFromWindow();
      this.c();
   }

   public void setVisibility(int var1) {
      super.setVisibility(var1);
      if (var1 == 0) {
         this.b();
      } else {
         this.c();
      }
   }
}
