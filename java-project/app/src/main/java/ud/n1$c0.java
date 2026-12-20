package ud;

import com.module.diagnostics.PlaybackErrorReporter;
import com.request.result.StartPlayVODResultData;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;

public final class n1$c0 implements Observer {
   final n1 a;
   final StartPlayVODResultData b;
   final int c;

   public n1$c0(n1 var1, StartPlayVODResultData var2, int var3) {
      this.a = var1;
      this.b = var2;
      this.c = var3;
   }

   public void a(long var1) {
      n1.adCountdown(this.a).onTick(this.a.n7(), this.b, this.c);
   }

   @Override
   public void onNext(Object var1) {
      this.a(((Long)var1).longValue());
   }

   @Override
   public void onComplete() {
      n1.adCountdown(this.a).onFinish(this.a.n7(), this.b, this.c);
   }

   @Override
   public void onError(Throwable var1) {
      ne.k.f(var1, "e");
      PlaybackErrorReporter.record("vod-ad-countdown", -1, -1, String.valueOf(var1), null);
   }

   @Override
   public void onSubscribe(Disposable var1) {
      ne.k.f(var1, "d");
      n1.hb(this.a, var1);
   }
}
