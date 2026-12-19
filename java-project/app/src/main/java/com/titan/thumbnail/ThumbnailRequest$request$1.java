package com.titan.thumbnail;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.util.List;
import ne.k;
import zc.d;

public final class ThumbnailRequest$request$1 implements Observer<ThumbnailResult> {
   ThumbnailRequest$request$1() {
   }

   @Override
   public void onComplete() {
      ThumbnailRequest.access$setMDisposable$p(ThumbnailRequest.INSTANCE, null);
   }

   @Override
   public void onError(Throwable var1) {
      k.g(var1, "e");
      ThumbnailCallback var2 = ThumbnailRequest.access$getMthumbnailCallback$p(ThumbnailRequest.INSTANCE);
      if (var2 != null) {
         var2.onGetThumbnail(false);
      }
   }

   public void onNext(ThumbnailResult var1) {
      k.g(var1, "t");
      if (d.b(var1.getSource_url()) && var1.getCombines() != null) {
         List var2 = var1.getCombines();
         if (var2 == null) {
            k.n();
         }

         if (var2.isEmpty() ^ true) {
            ThumbnailUtil.INSTANCE.setData(var1);
            ThumbnailCallback var4 = ThumbnailRequest.access$getMthumbnailCallback$p(ThumbnailRequest.INSTANCE);
            if (var4 != null) {
               var4.onGetThumbnail(true);
            }

            return;
         }
      }

      ThumbnailCallback var3 = ThumbnailRequest.access$getMthumbnailCallback$p(ThumbnailRequest.INSTANCE);
      if (var3 != null) {
         var3.onGetThumbnail(false);
      }
   }

   @Override
   public void onSubscribe(Disposable var1) {
      k.g(var1, "d");
      ThumbnailRequest.access$setMDisposable$p(ThumbnailRequest.INSTANCE, var1);
   }
}
