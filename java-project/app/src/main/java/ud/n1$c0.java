package ud;

import com.request.result.StartPlayVODResultData;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;

public final class n1$c0 implements Observer {
   final n1 a;
   final StartPlayVODResultData b;
   final int c;

   n1$c0(n1 var1, StartPlayVODResultData var2, int var3) {
      this.a = var1;
      this.b = var2;
      this.c = var3;
   }

   public void a(long var1) {
      Disposable var3 = n1.ya(this.a);
      if (var3 != null) {
         var3.dispose();
      }

      if (this.a.n7() != null) {
         this.a.Y1(this.b, this.c);
      }
   }

   @Override
   public void onNext(Object var1) {
      this.a(((Long)var1).longValue());
   }

   @Override
   public void onComplete() {
      cc.s.a.b(32600);
      cc.h0.a.q(true);
      if (this.a.n7() != null) {
         this.a.Y1(this.b, this.c);
      }
   }

   @Override
   public void onError(Throwable var1) {
      ne.k.f(var1, "e");
   }

   @Override
   public void onSubscribe(Disposable var1) {
      ne.k.f(var1, "d");
      n1.hb(this.a, var1);
   }
}
