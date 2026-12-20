package com.vod.ui.activity;

import com.request.result.ChildColumn;
import com.vod.R$string;
import fa.d;
import kd.a2;
import ne.k;
import ne.u;
import xa.y;

public final class VodDetailsActivity$j implements a2.a {
   final VodDetailsActivity a;

   VodDetailsActivity$j(VodDetailsActivity var1) {
      this.a = var1;
   }

   @Override
   public void a(String var1, int var2) {
      k.f(var1, "genre");
      u var11 = new u();
      u var10 = new u();
      u var9 = new u();
      boolean var3 = k.a(this.a.G, "0");
      String var4 = "";
      d var7 = null;
      d var8 = null;
      if (var3) {
         ja.a var5 = ja.a.a;
         var7 = d.a;
         ChildColumn var14 = (ChildColumn)var5.a(var7.k());
         if (var14 instanceof ChildColumn) {
            var14 = var14;
         } else {
            var14 = null;
         }

         String var6 = var4;
         if (var14 != null) {
            var6 = var14.getCode();
            if (var6 == null) {
               var6 = var4;
            }
         }

         var11.a = var6;
         Integer var12 = null;
         if (var14 != null) {
            var12 = var14.getId();
         }

         var10.a = var12;
         var9.a = var7.t();
      } else {
         ja.a var16 = ja.a.a;
         var8 = d.a;
         ChildColumn var17 = (ChildColumn)var16.a(var8.j());
         if (var17 instanceof ChildColumn) {
            var17 = var17;
         } else {
            var17 = null;
         }

         String var19 = var4;
         if (var17 != null) {
            var19 = var17.getCode();
            if (var19 == null) {
               var19 = var4;
            }
         }

         var11.a = var19;
         Integer var13 = null;
         if (var17 != null) {
            var13 = var17.getId();
         }

         var10.a = var13;
         var9.a = var8.s();
      }

      if (var10.a != null && !k.a(var1, this.a.getString(R$string.unknown))) {
         y.a.c(this.a.S4(), VodCategoryActivity.class, null, new VodDetailsActivity$j$a(var10, var11, var9, var1));
      }
   }
}
