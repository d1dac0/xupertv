package ud;

import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

// $VF: synthetic class
public final class m0 implements ObservableOnSubscribe {
   public final HashMap a;
   public final ne.u b;
   public final ne.u c;
   public final n1 d;
   public final ArrayList e;
   public final ne.u f;
   public final ne.u g;
   public final List h;

   @Override
   public final void subscribe(ObservableEmitter var1) {
      n1.ca(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, var1);
   }

   public m0(HashMap var0, ne.u var1, ne.u var2, n1 var3, ArrayList var4, ne.u var5, ne.u var6, List var7) {
      this.a = var0;
      this.b = var1;
      this.c = var2;
      this.d = var3;
      this.e = var4;
      this.f = var5;
      this.g = var6;
      this.h = var7;
   }
}
