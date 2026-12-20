package ud;

import com.module.diagnostics.PlaybackErrorReporter;

final class n1$d extends ne.l implements me.l {
   public static final n1$d a = new n1$d();

   n1$d() {
      super(1);
   }

   public final void a(Throwable var1) {
      PlaybackErrorReporter.record("vod-audio-record", -1, -1, String.valueOf(var1), null);
   }

   public Object f(Object var1) {
      a((Throwable)var1);
      return null;
   }
}
