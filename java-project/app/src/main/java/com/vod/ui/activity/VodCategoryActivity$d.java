package com.vod.ui.activity;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.widget.TextView;
import com.request.result.ChildColumn;
import com.vod.R$id;
import com.vod.R$string;
import ne.k;
import pd.u;
import xa.p1;

public final class VodCategoryActivity$d extends Handler {
   final VodCategoryActivity a;

   VodCategoryActivity$d(VodCategoryActivity var1, Looper var2) {
      super(var2);
      this.a = var1;
   }

   public void handleMessage(Message var1) {
      k.f(var1, "msg");
      int var2 = var1.what;
      if (var2 == 10001) {
         ChildColumn var4 = VodCategoryActivity.F6(this.a);
         Integer var5;
         if (var4 != null) {
            var5 = var4.getId();
         } else {
            var5 = null;
         }

         if (var5 != null) {
            VodCategoryActivity.N6(this.a, 0);
            u var6 = (u)this.a.r5();
            ChildColumn var3 = VodCategoryActivity.F6(this.a);
            k.c(var3);
            var6.Y3(var3.getId(), 12, 1, 24);
         }
      } else if (var2 == 10002) {
         if (VodCategoryActivity.G6(this.a) > 0 && VodCategoryActivity.G6(this.a) <= VodCategoryActivity.H6(this.a)) {
            VodCategoryActivity var7 = this.a;
            VodCategoryActivity.J6(var7, VodCategoryActivity.G6(var7));
         } else {
            p1.h(this.a.S4(), this.a.getString(R$string.tip_invalid_pro_number));
         }

         VodCategoryActivity.M6(this.a, 0);
         VodCategoryActivity var8 = this.a;
         var2 = R$id.mTextInputNumber;
         ((TextView)var8.C6(var2)).setText("");
         ((TextView)this.a.C6(var2)).setVisibility(8);
      }
   }
}
