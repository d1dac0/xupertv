package com.main.ui.activity;

import be.h;
import com.main.R$id;
import com.module.event.MsgUnReadSizeUpdateEvent;
import com.vod.view.NotificationBar;
import io.reactivex.Observable;
import wd.k;

/**
 * Owns the home screen message-center popup: lazy creation of the {@link k}
 * window, showing and dismissing it, and refreshing the unread badge.
 *
 * <p>Extracted from {@link HomeActivity} (issue #32). HomeActivity keeps its
 * original public API and delegates to this collaborator.
 */
public final class MessageCenterController {
   private final HomeActivity a;
   private final h b;

   public MessageCenterController(HomeActivity var1) {
      ne.k.f(var1, "activity");
      this.a = var1;
      this.b = be.i.b(new HomeActivity$n(var1));
   }

   /** The lazily created message-center popup. */
   public final k popup() {
      return (k)this.b.getValue();
   }

   /** Shows the popup, or dismisses it when it is already open. */
   public final void toggle() {
      if (!this.popup().isShowing()) {
         this.popup().A();
      } else {
         this.dismiss();
      }
   }

   /** Dismisses the popup and clears the unread badge. */
   public final void dismiss() {
      this.popup().dismiss();
      NotificationBar var1 = (NotificationBar)this.a.t6(R$id.mNotificationBar);
      if (var1 != null) {
         var1.n();
      }
   }

   /** Re-queries the unread count and updates the badge. */
   public final void refreshUnread() {
      this.a.h0(
         Observable.fromCallable(new a9.a())
            .compose(u2.f.b())
            .subscribe(new a9.b(new HomeActivity$f(this.a)), new a9.c(HomeActivity$g.a)));
   }

   /** Asks the badge to refresh; posted when the screen resumes. */
   public final void postUnreadUpdate() {
      ye.c.d().m(new MsgUnReadSizeUpdateEvent());
   }
}
