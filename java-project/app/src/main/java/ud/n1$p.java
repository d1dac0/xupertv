package ud;

import com.module.diagnostics.PlaybackErrorReporter;

final class n1$p extends ne.l implements me.l {
   public static final n1$p a = new n1$p();

   n1$p() {
      super(1);
   }

   public final void a(Throwable var1) {
      PlaybackErrorReporter.record("vod-start-play", -1, -1, String.valueOf(var1), null);
      m2.b.a(var1, "onStartPlayVodSuc");
   }

   public Object f(Object var1) {
      a((Throwable)var1);
      return null;
   }
}
