package ud;

import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.List;

// $VF: synthetic class
public final class u0 implements ObservableOnSubscribe {
   public final n1 a;
   public final String b;
   public final List c;

   @Override
   public final void subscribe(ObservableEmitter var1) {
      n1.fa(this.a, this.b, this.c, var1);
   }

   public u0(n1 var0, String var1, List var2) {
      this.a = var0;
      this.b = var1;
      this.c = var2;
   }
}
