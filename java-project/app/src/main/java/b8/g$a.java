package b8;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.live.R$id;

public final class g$a {
   private final ImageView a;
   private final ImageView b;
   private final TextView c;
   final g d;

   public g$a(g var1, View var2) {
      super();
      ne.k.f(var2, "itemView");
      this.d = var1;
      View var3 = var2.findViewById(R$id.mIvChannelIcon);
      ne.k.d(var3, "null cannot be cast to non-null type android.widget.ImageView");
      this.a = (ImageView)var3;
      View var4 = var2.findViewById(R$id.mIvPlay);
      ne.k.d(var4, "null cannot be cast to non-null type android.widget.ImageView");
      this.b = (ImageView)var4;
      View var5 = var2.findViewById(R$id.mTvChannelName);
      ne.k.d(var5, "null cannot be cast to non-null type android.widget.TextView");
      this.c = (TextView)var5;
   }

   public final ImageView a() {
      return this.a;
   }

   public final ImageView b() {
      return this.b;
   }

   public final TextView c() {
      return this.c;
   }
}
