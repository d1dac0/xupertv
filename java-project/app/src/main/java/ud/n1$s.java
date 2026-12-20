package ud;

import com.module.diagnostics.PlaybackErrorReporter;

final class n1$s extends ne.l implements me.l {
   public static final n1$s a = new n1$s();

   n1$s() {
      super(1);
   }

   public final void a(Throwable var1) {
      PlaybackErrorReporter.record("vod-definition-build", -1, -1, String.valueOf(var1), null);
   }

   public Object f(Object var1) {
      a((Throwable)var1);
      return null;
   }
}
