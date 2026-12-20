package c8;

import com.request.bean.ChannelEpg;
import java.util.ArrayList;
import java.util.HashMap;

final class v$g extends ne.l implements me.l {
   public static final v$g a = new v$g();

   v$g() {
      super(1);
   }

   public final HashMap a(ArrayList var1) {
      ne.k.f(var1, "epgList");
      HashMap var2 = new HashMap(var1.size());

      for (ChannelEpg var4 : (ArrayList<ChannelEpg>)(ArrayList)var1) {
         var4.setEpgJson(null);
         if (!rb.a.d(var4.getChannelCode()) && !rb.a.e(var4.getProgramList())) {
            String var3 = var4.getChannelCode();
            ne.k.c(var3);
            ne.k.e(var4, "downloadEpg");
            var2.put(var3, var4);
         }
      }

      return var2;
   }

   @Override
   public /* bridge */ Object f(Object var1) {
      return this.a((ArrayList)var1);
   }
}
