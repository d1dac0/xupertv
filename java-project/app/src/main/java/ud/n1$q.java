package ud;

import p0.m;

import com.advertlib.bean.AdInfo;
import com.advertlib.bean.AdInfoWrapper;
import com.titan.ranger.bean.Program;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public final class n1$q implements udfix.FRef {
   final n1 a;
   final Program b;

   n1$q(n1 var1, Program var2) {
      this.a = var1;
      this.b = var2;
   }

   @Override
   public void a(List var1) {
      if (rb.a.h(var1)) {
         ArrayList var2 = new ArrayList();
         String var3 = (String)j2.a.a.a(y9.d.d.a(), k2.g.a.l(), "");
         if (ne.k.a(var3, "2")) {
            ne.k.c(var1);

            for (AdInfoWrapper var18 : (List<AdInfoWrapper>) var1) {
               AdInfo var9 = var18.getAdInfo();
               String var10;
               if (var9 != null) {
                  var10 = var9.is_dealer();
               } else {
                  var10 = null;
               }

               if (!ne.k.a("no", var10)) {
                  AdInfo var11 = var18.getAdInfo();
                  String var12;
                  if (var11 != null) {
                     var12 = var11.is_dealer();
                  } else {
                     var12 = null;
                  }

                  if (!ne.k.a("default", var12)) {
                     continue;
                  }
               }

               var2.add(var18);
            }
         } else if (ne.k.a(var3, "0")) {
            ne.k.c(var1);

            for (AdInfoWrapper var4 : (List<AdInfoWrapper>) var1) {
               AdInfo var5 = var4.getAdInfo();
               String var6;
               if (var5 != null) {
                  var6 = var5.is_dealer();
               } else {
                  var6 = null;
               }

               if (!ne.k.a("yes", var6)) {
                  AdInfo var7 = var4.getAdInfo();
                  String var8;
                  if (var7 != null) {
                     var8 = var7.is_dealer();
                  } else {
                     var8 = null;
                  }

                  if (!ne.k.a("default", var8)) {
                     continue;
                  }
               }

               var2.add(var4);
            }
         }

         if (var2.isEmpty() ^ true) {
            AdInfoWrapper var14 = (AdInfoWrapper)var2.get(new Random().nextInt(var2.size()));
            n1.Eb(this.a, this.b, var14);
            m var13 = m.a;
            AdInfo var15 = var14.getAdInfo();
            ne.k.c(var15);
            var13.W(var15);
         } else {
            n1.Fd(this.a, this.b, false, false, 6, null);
         }
      } else {
         n1.Fd(this.a, this.b, false, false, 6, null);
      }
   }
}
