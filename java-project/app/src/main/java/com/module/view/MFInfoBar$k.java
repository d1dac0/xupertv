package com.module.view;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.widget.ImageView;
import cc.m0;
import com.adimage.view.PauseAdView;
import com.advertlib.bean.AdInfo;
import com.module.R$id;
import ne.k;
import ne.l;
import p0.m;
import p0.q;
import xa.m1;
import xa.m1.a;

final class MFInfoBar$k extends l implements me.l {
   final MFInfoBar a;
   final AdInfo b;

   MFInfoBar$k(MFInfoBar var1, AdInfo var2) {
      super(1);
      this.a = var1;
      this.b = var2;
   }

   public final void a(boolean var1) {
      if (var1) {
         PauseAdView var5 = MFInfoBar.B(this.a);
         if (var5 != null) {
            MFInfoBar var3 = this.a;
            AdInfo var4 = this.b;
            var5.setVisibility(0);
            m var7 = m.a;
            Context var6 = var3.getContext();
            k.e(var6, "context");
            n0.a var10 = n0.a.a;
            var7.g0(var6, var10.e(), var4.getAd_id());
            q var12 = q.a;
            Context var14 = var3.getContext();
            k.e(var14, "context");
            var12.i(var14, m0.a.w(), var10.e(), var4);
            m1.a.a(((xa.m1.a) null).a.a(), var3.getProgramTitle());
            String var8 = v0.b.a(var4);
            if (!rb.a.d(var8)) {
               k.c(var8);
               MFInfoBar.G(var3, var8);
            }

            int var2 = R$id.mIvPlayStatus;
            ObjectAnimator var13 = ObjectAnimator.ofFloat((ImageView)var3.z(var2), "translationX", new float[]{0.0F, zd.b.j(450)});
            ObjectAnimator var11 = ObjectAnimator.ofFloat((ImageView)var3.z(var2), "translationY", new float[]{0.0F, zd.b.g(240)});
            AnimatorSet var9 = new AnimatorSet();
            var9.playTogether(new Animator[]{var13, var11});
            var9.setDuration(500L);
            var9.addListener(new MFInfoBar$k$a(var3));
            var9.start();
         }
      }
   }
   @Override
   public final Object f(Object var1) {
      this.a(((Boolean) var1).booleanValue());
      return null;
   }
}
