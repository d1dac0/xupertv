package ud;

import com.request.result.StartPlayVODResultData;
import java.util.HashMap;

final class n1$o extends ne.l implements me.l {
   final n1 a;
   final StartPlayVODResultData b;

   n1$o(n1 var1, StartPlayVODResultData var2) {
      super(1);
      this.a = var1;
      this.b = var2;
   }

   public final void a(HashMap var1) {
      String var3 = n1.Xa(this.a);
      StringBuilder var2 = new StringBuilder();
      var2.append("totalMovieList:");
      var2.append(var1);
      h2.b.b(var3, var2.toString());
      n1 var4 = this.a;
      ne.k.e(var1, "totalMovieList");
      n1.Ib(var4, var1);
      this.a.pc(var1, this.b.getName());
   }

   public Object f(Object var1) {
      a((HashMap)var1);
      return null;
   }
}
