package com.vod.player;

import com.request.result.StartPlayVODResultData;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import me.l;
import ud.n1;
import ud.n1$c0;
import ud.t0;

/**
 * Owns the VOD pre-roll ad countdown: the 45 x 2s interval subscription, its
 * disposal and the view guards that decide whether the player may proceed.
 */
public final class PlayerAdCountdown {
   private final n1 host;
   private Disposable subscription;

   public PlayerAdCountdown(n1 host) {
      this.host = host;
   }

   public final void start(StartPlayVODResultData data, int index, l predicate) {
      Disposable current = this.subscription;
      if (current != null && !current.isDisposed()) {
         current.dispose();
      }

      Observable ticks = Observable.intervalRange(0L, 45L, 0L, 2L, TimeUnit.SECONDS).filter(new t0(predicate));
      ne.k.e(ticks, "intervalRange(0, 45, 0, …bFinish\n                }");
      rb.a.a(ticks, this.host.N3()).compose(u2.f.a()).subscribe(new n1$c0(this.host, data, index));
   }

   public final void onSubscribe(Disposable d) {
      ne.k.f(d, "d");
      this.subscription = d;
   }

   public final Disposable subscription() {
      return this.subscription;
   }

   public final void onTick(Object view, StartPlayVODResultData data, int index) {
      Disposable current = this.subscription;
      if (current != null) {
         current.dispose();
      }

      if (view != null) {
         this.host.Y1(data, index);
      }
   }

   public final void onFinish(Object view, StartPlayVODResultData data, int index) {
      cc.s.a.b(32600);
      cc.h0.a.q(true);
      if (view != null) {
         this.host.Y1(data, index);
      }
   }

   public final void dispose() {
      Disposable current = this.subscription;
      if (current != null && !current.isDisposed()) {
         current.dispose();
      }

      this.subscription = null;
   }
}
