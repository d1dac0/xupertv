package com.main.ui.activity;

import android.view.KeyEvent;
import androidx.viewpager2.widget.ViewPager2;
import com.main.R$id;
import com.open.leanback.widget.VerticalGridView;
import com.vod.view.NotificationBar;
import l8.t;
import u8.h;
import x9.x;

/**
 * Owns the D-pad / remote key routing that used to live inline in
 * HomeActivity.onKeyDown, onKeyUp and dispatchKeyEvent.
 *
 * HomeActivity keeps the framework overrides (and the super calls they need)
 * and delegates the routing decisions here.
 */
public final class HomeKeyRouter {
   private final HomeActivity activity;

   HomeKeyRouter(HomeActivity activity) {
      this.activity = activity;
   }

   final void dispatchKeyEvent(KeyEvent event) {
      ne.k.f(event, "event");
      if (event.isLongPress()) {
         this.activity.keyRouterLastKeyCode(event.getKeyCode());
      }

      if (event.getKeyCode() != this.activity.keyRouterLastKeyCode() && event.getAction() == 0) {
         this.activity.keyRouterLastKeyCode(event.getKeyCode());
         dd.d.c(String.valueOf(event.getKeyCode()), "start");
      } else if (event.getAction() == 1) {
         this.activity.keyRouterLastKeyCode(0);
         dd.d.c(String.valueOf(event.getKeyCode()), "stop");
      }
   }

   final boolean onKeyDown(int keyCode, KeyEvent event) {
      ne.k.f(event, "event");
      StringBuilder log = new StringBuilder();
      log.append("c");
      log.append(keyCode);
      u2.e.e(2, log.toString());

      boolean canRouteToPage = true;
      boolean handled;
      if (keyCode == 82 && event.getAction() == 0) {
         jc.a menu = this.activity.keyRouterMenu();
         boolean menuOpened = menu != null ? menu.u() : false;
         handled = menuOpened;
         if (menuOpened) {
            return true;
         }
      } else {
         handled = false;
      }

      boolean tabHandled;
      label85: {
         if (keyCode != 19) {
            if (keyCode != 20) {
               tabHandled = handled;
               break label85;
            }

            if (((NotificationBar)this.activity.t6(R$id.mNotificationBar)).getFocusedChild() != null) {
               x tabRail = HomeActivity.C6(this.activity);
               if (tabRail != null) {
                  tabRail.m(false);
               }

               HomeActivity.w6(this.activity, false);
               ((VerticalGridView)this.activity.t6(R$id.mGridTab)).requestFocus();
            } else {
               int grid = R$id.mGridTab;
               tabHandled = handled;
               if (((VerticalGridView)this.activity.t6(grid)).getFocusedChild() == null) {
                  break label85;
               }

               tabHandled = handled;
               if (((VerticalGridView)this.activity.t6(grid)).getSelectedPosition() != ((VerticalGridView)this.activity.t6(grid)).getChildCount() - 1) {
                  break label85;
               }
            }
         } else {
            int grid = R$id.mGridTab;
            tabHandled = handled;
            if (((VerticalGridView)this.activity.t6(grid)).getFocusedChild() == null) {
               break label85;
            }

            tabHandled = handled;
            if (((VerticalGridView)this.activity.t6(grid)).getSelectedPosition() != 0) {
               break label85;
            }

            x tabRail = HomeActivity.C6(this.activity);
            if (tabRail != null) {
               tabRail.m(true);
            }

            HomeActivity.w6(this.activity, true);
            if (!this.activity.keyRouterTabHasPosition(0) && !this.activity.keyRouterTabHasPosition(1)) {
               ((NotificationBar)this.activity.t6(R$id.mNotificationBar)).t();
            } else {
               ((NotificationBar)this.activity.t6(R$id.mNotificationBar)).m();
            }
         }

         tabHandled = true;
      }

      handled = tabHandled;
      if (!tabHandled) {
         handled = tabHandled;
         t player = HomeActivity.z6(this.activity);
         if (player.sa()) {
            handled = player.onKeyDown(keyCode, event);
         }
      }

      tabHandled = handled;
      if (!handled) {
         int pagerId = R$id.mViewPager;
         tabHandled = handled;
         if (((ViewPager2)this.activity.t6(pagerId)).getCurrentItem() < this.activity.keyRouterTabData().size()) {
            label62: {
               h pagerAdapter = HomeActivity.A6(this.activity);
               if (pagerAdapter != null) {
                  aa.b page = pagerAdapter.d(((ViewPager2)this.activity.t6(pagerId)).getCurrentItem());
                  if (page != null && page.b5()) {
                     break label62;
                  }
               }

               canRouteToPage = false;
            }

            tabHandled = handled;
            if (canRouteToPage) {
               h pagerAdapter = HomeActivity.A6(this.activity);
               ne.k.c(pagerAdapter);
               aa.b page = pagerAdapter.d(((ViewPager2)this.activity.t6(pagerId)).getCurrentItem());
               ne.k.c(page);
               tabHandled = page.onKeyDown(keyCode, event);
            }
         }
      }

      return tabHandled;
   }

   final boolean onKeyUp(int keyCode, KeyEvent event) {
      ne.k.f(event, "event");
      boolean handled;
      t player = HomeActivity.z6(this.activity);
      if (player.sa()) {
         handled = player.ta(keyCode, event);
      } else {
         handled = false;
      }

      return handled;
   }
}
