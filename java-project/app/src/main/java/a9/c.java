package a9;

import com.main.ui.activity.HomeActivity;
import io.reactivex.functions.Consumer;
import me.l;

// $VF: synthetic class
public final class c implements Consumer {
   public final l a;

   public c(l var1) {
      this.a = var1;
   }

   @Override
   public final void accept(Object var1) {
      HomeActivity.s6(this.a, var1);
   }
}
