package ud;

import com.request.result.TotalMovieListItem;
import java.util.HashMap;
import java.util.List;

final class n1$m extends ne.l implements me.l {
   final n1 a;

   n1$m(n1 var1) {
      super(1);
      this.a = var1;
   }

   public final HashMap a(List var1) {
      ne.k.f(var1, "it");
      HashMap var5 = new HashMap();
      HashMap var4 = new HashMap();

      for (TotalMovieListItem var6 : (List<TotalMovieListItem>) var1) {
         String var3 = var6.getQuality();
         String var8 = var3;
         if (var3 == null) {
            var8 = "";
         }

         var4.put(var8, var6);
         var1 = var6.getMovieList();
         int var2;
         if (var1 != null && !var1.isEmpty()) {
            var2 = 0;
         } else {
            var2 = 1;
         }

         if (var2 == 0) {
            String var10 = var6.getQuality();
            if (var10 != null) {
               var2 = var10.hashCode();
               if (var2 != 1604548) {
                  if (var2 != 1688155) {
                     if (var2 == 46737913 && var10.equals("1080p")) {
                        var5.put("1080p", var6);
                     }
                  } else if (var10.equals("720p")) {
                     var5.put("720p", var6);
                  }
               } else if (var10.equals("480p")) {
                  var5.put("480p", var6);
               }
            }
         }
      }

      n1.Ab(this.a, var4);
      return var5;
   }

   public Object f(Object var1) {
      return a((List)var1);
   }
}
