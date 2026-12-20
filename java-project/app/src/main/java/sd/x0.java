package sd;

import android.os.MessageQueue.IdleHandler;
import com.vod.ui.activity.VodCategoryActivity;

// $VF: synthetic class
public final class x0 implements IdleHandler {
   public final VodCategoryActivity a;

   public x0(VodCategoryActivity var1) {
      this.a = var1;
   }

   public final boolean queueIdle() {
      return VodCategoryActivity.A6(this.a);
   }
}
