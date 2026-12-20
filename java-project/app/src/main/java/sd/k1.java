package sd;

import com.vod.ui.activity.VodCategoryActivity;
import io.reactivex.functions.Action;
import java.util.List;

// $VF: synthetic class
public final class k1 implements Action {
   public final VodCategoryActivity a;
   public final List b;

   public k1(VodCategoryActivity var1, List var2) {
      this.a = var1;
      this.b = var2;
   }

   public final void run() {
      VodCategoryActivity.B6(this.a, this.b);
   }
}
