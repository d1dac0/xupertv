package com.vod.ui.activity;

import android.view.View;
import cc.m0;
import com.vod.R$id;
import com.vod.R$string;
import com.vod.view.VodPlayerWindow;
import k2.m;
import me.p;
import ne.k;
import ne.l;
import xa.j;
import xa.p1;

final class VodDetailsActivity$f extends l implements p {
   final VodDetailsActivity a;

   VodDetailsActivity$f(VodDetailsActivity var1) {
      super(2);
      this.a = var1;
   }

   public final void a(View var1, int var2) {
      k.f(var1, "view");
      switch (var2) {
         case 1:
            if (VodDetailsActivity.y6(this.a) != null) {
               ((VodPlayerWindow)this.a.s6(R$id.mPlayerWindow)).o();
            }
            break;
         case 2:
            ((VodPlayerWindow)this.a.s6(R$id.mPlayerWindow)).r();
            break;
         case 3:
            if (j.a.a()) {
               return;
            }

            if (!m.a.c()) {
               VodDetailsActivity.w6(this.a);
            } else {
               VodDetailsActivity.w6(this.a);
            }
            break;
         case 4:
            m0 var3 = m0.a;
            if (var3.O()) {
               VodDetailsActivity var4 = this.a;
               p1.h(var4, var4.getString(R$string.personal_set_pwd_visitor_tips));
            } else if (var3.I()) {
               VodDetailsActivity var5 = this.a;
               p1.h(var5, var5.getString(R$string.personal_goto_personal_get_vip));
            } else {
               VodDetailsActivity.t6(this.a);
            }
            break;
         case 5:
            if (j.a.a()) {
               return;
            }

            if (!m.a.c()) {
               VodDetailsActivity.x6(this.a);
            } else {
               VodDetailsActivity.x6(this.a);
            }
            break;
         case 6:
            ((VodPlayerWindow)this.a.s6(R$id.mPlayerWindow)).q();
      }
   }

   @Override
   public final Object h(Object var1, Object var2) {
      this.a((View)var1, ((Number)var2).intValue());
      return be.x.a;
   }
}
