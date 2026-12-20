package com.vod.ui.activity;

import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.*;
import com.open.leanback.widget.h;
import com.vod.R$id;

public final class VodCategoryActivity$f extends h {
   final VodCategoryActivity a;

   VodCategoryActivity$f(VodCategoryActivity var1) {
      this.a = var1;
   }

   @Override
   public void a(RecyclerView var1, f0 var2, int var3, int var4) {
      var3 = VodCategoryActivity.I6(this.a, var3 + 1);
      TextView var6 = (TextView)this.a.C6(R$id.mTextPage);
      StringBuilder var5 = new StringBuilder();
      var5.append(var3);
      var5.append('/');
      var5.append(VodCategoryActivity.H6(this.a));
      var6.setText(var5.toString());
   }
}
