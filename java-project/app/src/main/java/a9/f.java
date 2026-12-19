package a9;

import android.os.MessageQueue.IdleHandler;
import com.main.ui.activity.HomeActivity;

// $VF: synthetic class
public final class f implements IdleHandler {
   public final HomeActivity a;

   public f(HomeActivity var1) {
      this.a = var1;
   }

   public final boolean queueIdle() {
      return HomeActivity.h6(this.a);
   }
}
