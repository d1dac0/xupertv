package com.main.ui.activity;

import android.content.Context;
import androidx.fragment.app.o;
import com.module.R$string;
import ha.v;
import ne.k;
import x8.p;
import xa.b1;

public final class HomeActivity$v implements ha.v.b {
   final HomeActivity a;
   final v b;

   HomeActivity$v(HomeActivity var1, v var2) {
      this.a = var1;
      this.b = var2;
   }

   @Override
   public void a0() {
      v var1 = HomeActivity.y6(this.a);
      if (var1 != null) {
         var1.p9();
      }

      ((p)this.a.r5()).t();
   }

   @Override
   public void b0() {
      b1 var4;
      o var5;
      String var6;
      label19: {
         var4 = b1.a;
         var5 = this.b.N8();
         k.e(var5, "requireFragmentManager()");
         Context var1 = this.b.J6();
         if (var1 != null) {
            String var2 = var1.getString(R$string.operation_failed_tips);
            var6 = var2;
            if (var2 != null) {
               break label19;
            }
         }

         var6 = "";
      }

      String var8;
      label14: {
         Context var7 = this.b.J6();
         if (var7 != null) {
            String var3 = var7.getString(R$string.commmon_confirm_text);
            var8 = var3;
            if (var3 != null) {
               break label14;
            }
         }

         var8 = "";
      }

      var4.i(var5, var6, "", var8, true, new HomeActivity$v$a(this.a), false, "", true);
   }

   @Override
   public void c0() {
      b1 var4;
      o var5;
      String var6;
      label19: {
         var4 = b1.a;
         var5 = this.b.N8();
         k.e(var5, "requireFragmentManager()");
         Context var1 = this.b.J6();
         if (var1 != null) {
            String var2 = var1.getString(R$string.login_invaild_text);
            var6 = var2;
            if (var2 != null) {
               break label19;
            }
         }

         var6 = "";
      }

      String var8;
      label14: {
         Context var7 = this.b.J6();
         if (var7 != null) {
            String var3 = var7.getString(R$string.commmon_refresh_text);
            var8 = var3;
            if (var3 != null) {
               break label14;
            }
         }

         var8 = "";
      }

      var4.i(var5, var6, "", var8, true, new HomeActivity$v$b(this.a, this.b), false, "", true);
   }
}
