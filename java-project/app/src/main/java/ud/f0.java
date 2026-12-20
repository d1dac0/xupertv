package ud;

import com.request.result.StartPlayVODResultData;
import java.util.concurrent.Callable;

// $VF: synthetic class
public final class f0 implements Callable {
   public final n1 a;
   public final StartPlayVODResultData b;
   public final ne.u c;
   public final ne.u d;

   @Override
   public final Object call() {
      return n1.Y9(this.a, this.b, this.c, this.d);
   }

   public f0(n1 var0, StartPlayVODResultData var1, ne.u var2, ne.u var3) {
      this.a = var0;
      this.b = var1;
      this.c = var2;
      this.d = var3;
   }
}
