package c8;

import com.request.bean.EpgProgram;

final class v$e extends ne.l implements me.p {
   public static final v$e a = new v$e();

   v$e() {
      super(2);
   }

   public final Integer a(EpgProgram var1, EpgProgram var2) {
      String var4 = var1.getStartTime();
      int var3;
      if (var4 != null) {
         String var6 = var2.getStartTime();
         String var5 = var6;
         if (var6 == null) {
            var5 = "";
         }

         var3 = var4.compareTo(var5);
      } else {
         var3 = 0;
      }

      return var3;
   }

   @Override
   public /* bridge */ Object h(Object var1, Object var2) {
      return this.a((EpgProgram)var1, (EpgProgram)var2);
   }
}
