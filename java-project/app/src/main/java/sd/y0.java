package sd;

import com.vod.ui.activity.VodCategoryActivity;
import java.util.List;
import java.util.concurrent.Callable;

// $VF: synthetic class
public final class y0 implements Callable {
   public final List a;
   public final VodCategoryActivity b;

   public y0(List var1, VodCategoryActivity var2) {
      this.a = var1;
      this.b = var2;
   }

   public final Object call() {
      return VodCategoryActivity.j6(this.a, this.b);
   }
}
