package ud;

import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;

// $VF: synthetic class
public final class d1 implements ObservableOnSubscribe {
   public final n1 a;

   @Override
   public final void subscribe(ObservableEmitter var1) {
      n1.ja(this.a, var1);
   }

   public d1(n1 var0) {
      this.a = var0;
   }
}
