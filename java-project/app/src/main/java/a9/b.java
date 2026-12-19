package a9;

import com.main.ui.activity.HomeActivity;
import io.reactivex.functions.Consumer;
import me.l;

// $VF: synthetic class
public final class b implements Consumer {
   public final l a;

   public b(l var1) {
      this.a = var1;
   }

   @Override
   public final void accept(Object var1) {
      HomeActivity.i6(this.a, var1);
   }
}
