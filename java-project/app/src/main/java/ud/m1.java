package ud;

import com.titan.ranger.bean.Program;
import java.util.concurrent.Callable;

// $VF: synthetic class
public final class m1 implements Callable {
   public final n1 a;
   public final Program b;

   @Override
   public final Object call() {
      return n1.ha(this.a, this.b);
   }

   public m1(n1 var0, Program var1) {
      this.a = var0;
      this.b = var1;
   }
}
