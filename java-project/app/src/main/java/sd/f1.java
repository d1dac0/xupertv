package sd;

import android.view.KeyEvent;
import android.view.View;
import android.view.View.OnKeyListener;
import com.vod.ui.activity.VodCategoryActivity;

// $VF: synthetic class
public final class f1 implements OnKeyListener {
   public final VodCategoryActivity a;

   public f1(VodCategoryActivity var1) {
      this.a = var1;
   }

   public final boolean onKey(View var1, int var2, KeyEvent var3) {
      return VodCategoryActivity.g6(this.a, var1, var2, var3);
   }
}
