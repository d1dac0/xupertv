package com.titan.thumbnail;

import android.util.Log;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kf.h;
import lf.a;
import ne.k;
import okhttp3.ConnectionPool;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import zc.b;
import zc.d;

public final class ThumbnailRequest {
   public static final ThumbnailRequest INSTANCE = new ThumbnailRequest();
   private static final String TAG = ThumbnailRequest.class.getSimpleName();
   private static long TIME_OUT = 15L;
   private static final String baseUrl = "http://www.baidu.com";
   private static Disposable mDisposable;
   private static ThumbnailCallback mthumbnailCallback;
   private static final ConnectionPool sConnectionPool = new ConnectionPool(5, 2L, TimeUnit.MINUTES);
   private static volatile Retrofit sRetrofit;

   private ThumbnailRequest() {
   }

   // OkHttpClient owns a dispatcher and its thread pool: build it once, not on
   // every thumbnail request.
   private final Retrofit getRetrofit(String var1) {
      Retrofit var2 = sRetrofit;
      if (var2 == null) {
         synchronized (ThumbnailRequest.class) {
            var2 = sRetrofit;
            if (var2 == null) {
               long var3 = TIME_OUT;
               TimeUnit var5 = TimeUnit.SECONDS;
               OkHttpClient var6 = new OkHttpClient.Builder()
                       .connectTimeout(var3, var5)
                       .readTimeout(TIME_OUT, var5)
                       .writeTimeout(TIME_OUT, var5)
                       .connectionPool(sConnectionPool)
                       .build();
               k.b(var6, "builder.build()");
               var2 = new Retrofit.Builder().c(baseUrl).g(var6).a(h.d()).b(a.f()).e();
               k.b(var2, "Retrofit.Builder()...build()");
               sRetrofit = var2;
            }
         }
      }
      return var2;
   }

   static ThumbnailCallback access$getMthumbnailCallback$p(ThumbnailRequest var0) {
      return mthumbnailCallback;
   }

   static void access$setMDisposable$p(ThumbnailRequest var0, Disposable var1) {
      mDisposable = var1;
   }

   static void access$request(ThumbnailRequest var0, String var1) {
      var0.request(var1);
   }

   private final Observable<ThumbnailResult> getThumbnailResult(String var1) {
      Observable var2 = ((ThumbnailApi)this.getRetrofit(var1).b(ThumbnailApi.class)).getThumbnail(var1).compose(b.a());
      k.b(var2, "getRetrofit(snapInfoUrl)…chedulerHelper.io2main())");
      return var2;
   }

   private final void request(String var1) {
      if (d.a(var1)) {
         ThumbnailCallback var3 = mthumbnailCallback;
         if (var3 != null) {
            var3.onGetThumbnail(false);
         }
      } else {
         Disposable var2 = mDisposable;
         if (var2 != null && !var2.isDisposed()) {
            var2 = mDisposable;
            if (var2 != null) {
               var2.dispose();
            }

            mDisposable = null;
         }

         this.getThumbnailResult(var1).subscribe(new ThumbnailRequest$request$1());
      }
   }

   public final void cancel() {
      Disposable var1 = mDisposable;
      if (var1 != null && !var1.isDisposed()) {
         var1 = mDisposable;
         if (var1 != null) {
            var1.dispose();
         }

         Log.d(TAG, "cancel");
      }

      mDisposable = null;
      // The callback is owned by the player; do not retain it after cancel.
      mthumbnailCallback = null;
   }

   public final void getThumbnail(String var1) {
      k.g(var1, "snapInfoUrl");
      Observable.just("ioSchedulers").<String>compose(b.b()).subscribe(new ThumbnailRequest$getThumbnail$1(var1), ThumbnailRequest$getThumbnail$2.INSTANCE);
   }

   public final void setThumbnailCallback(ThumbnailCallback var1) {
      mthumbnailCallback = var1;
   }
}
