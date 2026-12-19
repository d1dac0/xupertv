package com.main.ui.activity;

import ce.j;
import com.main.R$string;
import com.module.bean.TabBean;
import java.util.ArrayList;
import ne.k;
import ne.l;

final class HomeActivity$q extends l implements me.a {
   final HomeActivity a;

   HomeActivity$q(HomeActivity var1) {
      super(0);
      this.a = var1;
   }

   public final ArrayList a() {
      String var1 = this.a.getResources().getString(R$string.home_category_live);
      k.e(var1, "resources.getString(R.string.home_category_live)");
      TabBean var8 = new TabBean(var1, -1);
      String var2 = this.a.getResources().getString(R$string.home_category_featured);
      k.e(var2, "resources.getString(R.st…g.home_category_featured)");
      TabBean var9 = new TabBean(var2, -1);
      String var3 = this.a.getResources().getString(R$string.home_category_movies);
      k.e(var3, "resources.getString(R.string.home_category_movies)");
      TabBean var10 = new TabBean(var3, -1);
      String var4 = this.a.getResources().getString(R$string.home_category_series);
      k.e(var4, "resources.getString(R.string.home_category_series)");
      TabBean var11 = new TabBean(var4, -1);
      String var5 = this.a.getResources().getString(R$string.home_category_kids);
      k.e(var5, "resources.getString(R.string.home_category_kids)");
      TabBean var12 = new TabBean(var5, -1);
      String var6 = this.a.getResources().getString(R$string.home_category_anime);
      k.e(var6, "resources.getString(R.string.home_category_anime)");
      TabBean var13 = new TabBean(var6, -1);
      String var7 = this.a.getResources().getString(R$string.home_category_showtime);
      k.e(var7, "resources.getString(R.st…g.home_category_showtime)");
      return j.c(var8, var9, var10, var11, var12, var13, new TabBean(var7, -1));
   }

   public Object invoke() {
      return this.a();
   }
}
