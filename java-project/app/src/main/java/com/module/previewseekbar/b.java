package com.module.previewseekbar;

import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

class b extends a {
   private AnimatorListenerAdapter f = new b$a(this);

   public b(ViewGroup var1, e var2, View var3, FrameLayout var4, View var5) {
      super(var1, var2, var3, var4, var5);
   }

   @Override
   public void e() {
      super.c.setAlpha(1.0F);
      super.c.animate().cancel();
      super.c.animate().setDuration(200L).alpha(0.0F).setListener(this.f);
   }

   @Override
   public void f() {
      super.c.setX(this.a());
   }

   @Override
   public void g() {
      this.f();
      super.c.setVisibility(0);
      super.c.setAlpha(0.0F);
      super.c.animate().cancel();
      super.c.animate().setDuration(200L).alpha(1.0F).setListener(null);
   }
}
