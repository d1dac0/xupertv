package a9;

import com.main.ui.activity.HomeActivity;
import db.l;

// $VF: synthetic class
public final class j implements Runnable {
   public final l a;
   public final HomeActivity b;

   public j(l var1, HomeActivity var2) {
      this.a = var1;
      this.b = var2;
   }

   @Override
   public final void run() {
      HomeActivity.q6(this.a, this.b);
   }
}
