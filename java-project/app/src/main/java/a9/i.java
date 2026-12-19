package a9;

import android.view.KeyEvent;
import com.main.ui.activity.HomeActivity;

// $VF: synthetic class
public final class i implements com.open.leanback.widget.a.h {
   public final HomeActivity a;

   public i(HomeActivity var1) {
      this.a = var1;
   }

   @Override
   public final boolean a(KeyEvent var1) {
      return HomeActivity.g6(this.a, var1);
   }
}
