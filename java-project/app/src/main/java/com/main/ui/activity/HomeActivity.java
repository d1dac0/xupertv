package com.main.ui.activity;

import a9.g;
import a9.j;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.os.Build.VERSION;
import android.text.Html;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.o;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import bc.f;
import be.h;
import cc.l0;
import cc.m0;
import com.advertlib.bean.AdInfo;
import com.core.sysopt.mark.live.NotificationBarRootView;
import com.google.firebase.iid.FirebaseInstanceId;
import com.live.R$layout;
import com.live.ui.activity.LiveVoiceSearchActivity;
import com.main.R$color;
import com.main.R$id;
import com.main.R$mipmap;
import com.main.R$string;
import com.module.bean.TabBean;
import com.module.db.UmengPushDao;
import com.module.event.AdLoadCompleteEvent;
import com.module.event.AwakenVoiceAssistEvent;
import com.module.event.ChangeUserAccountSuccessEvent;
import com.module.event.MsgUnReadSizeUpdateEvent;
import com.module.event.PlayVoiceSearchLiveEvent;
import com.module.event.RefreshTableTitleEvent;
import com.module.event.RefreshUerInfoDisplayEvent;
import com.module.event.ShowErrorMsgEvent;
import com.module.event.ShowJoinMembershipEvent;
import com.module.event.StopWhenPlayVoiceLiveEvent;
import com.module.event.TimeChangedEvent;
import com.module.event.UpdateCouponReceiveStatus;
import com.module.event.UsbChangedEvent;
import com.module.view.AdvertiseLayout;
import com.module.view.notice.NoticeTextView;
import com.open.leanback.widget.VerticalGridView;
import com.request.result.CouponCodeList;
import com.request.result.GetAuthInfoResult;
import com.request.result.GetAuthInfoResultData;
import com.request.result.UserInfo;
import com.vod.view.NotificationBar;
import db.l;
import db.s0;
import fa.d;
import ha.i;
import ha.k0;
import ha.m;
import ha.n0;
import ha.p0;
import ha.v;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import l8.s1;
import l8.t;
import me.jessyan.autosize.utils.AutoSizeUtils;
import org.greenrobot.eventbus.ThreadMode;
import org.model.notice.NoticeManagerNew;
import x8.p;
import x9.x;
import xa.b1;
import xa.c0;
import xa.g0;
import xa.i1;
import xa.l1;
import xa.q1;
import xa.r1;
import xa.t1;
import xa.w;
import xa.x0;
import xa.y;

public final class HomeActivity extends com.module.basemvp.a implements v8.a, r9.c {
   private boolean E;
   private final int F;
   private final h G;
   private final String H;
   private x I;
   private u8.h J;
   private ArrayList K;
   private ArrayList L;
   private int M;
   private jc.a N;
   private t O;
   private GetAuthInfoResultData V;
   private final h W;
   private final h X;
   private List Y;
   private m Z;
   private boolean g0;
   private boolean h0;
   private i i0;
   private v j0;
   private final h k0;
   private boolean l0;
   private int m0;
   private int n0;
   private final h o0;
   private final h p0;
   private final HomeActivity$p q0;
   private final HomeActivity$o r0;
   private final h s0;
   private HomeActivity$h t0;
   public Map u0;

   public HomeActivity() {
      super();
      this.F = 0;
      this.u0 = new LinkedHashMap();
      this.G = be.i.b(new HomeActivity$q(this));
      this.H = "HomeActivity";
      this.K = new ArrayList();
      this.L = new ArrayList();
      this.O = new t();
      this.W = be.i.b(HomeActivity$b.a);
      this.X = be.i.b(HomeActivity$a.a);
      this.Y = new ArrayList();
      this.k0 = be.i.b(HomeActivity$m.a);
      this.m0 = 1;
      this.o0 = be.i.b(new HomeActivity$e(this));
      this.p0 = be.i.b(new HomeActivity$d(this));
      this.q0 = new HomeActivity$p(this);
      this.r0 = new HomeActivity$o(this);
      this.s0 = be.i.b(new HomeActivity$n(this));
      this.t0 = new HomeActivity$h(this);
   }

   private final void J6(boolean var1) {
      int var2 = R$id.mGridTab;
      LayoutParams var3 = ((VerticalGridView)this.t6(var2)).getLayoutParams();
      if (!var1 && var3.width != this.T6()) {
         var3.width = this.T6();
         ((VerticalGridView)this.t6(var2)).setLayoutParams(var3);
         this.t6(R$id.mGridTabBg).setVisibility(0);
      } else if (var1 && var3.width != this.S6()) {
         var3.width = this.S6();
         ((VerticalGridView)this.t6(var2)).setLayoutParams(var3);
         this.t6(R$id.mGridTabBg).setVisibility(8);
      }
   }

   private final void K6(View var1) {
      db.l.a var2 = db.l.P0;
      if (!var2.a()) {
         if (q1.a() && !var2.b(db.l.c.t)) {
            l var3 = new l();
            var3.ea(var1);
            var3.ca(db.l.b.f);
            var3.aa(R$layout.layout_guide_global_search);
            var3.ba(AutoSizeUtils.dp2px(this, 3.0F), -AutoSizeUtils.dp2px(this, 13.0F));
            var1.postDelayed(new j(var3, this), 100L);
         }
      }
   }

   private static final void L6(l var0, HomeActivity var1) {
      ne.k.f(var0, "$guideDialog");
      ne.k.f(var1, "this$0");
      if (!var0.s7()) {
         try {
            o var3 = var1.d4();
            ne.k.e(var3, "supportFragmentManager");
            var0.E9(var3, "GuideDialog");
         } catch (Exception var2) {
         }

         db.l.P0.d(db.l.c.t, true);
      }
   }

   private final void M6() {
      if (this.h0 && this.i0 != null && ((ViewPager2)this.t6(R$id.mViewPager)).getCurrentItem() == 0) {
         i var2 = this.i0;
         if (var2 != null) {
            o var1 = this.d4();
            ne.k.e(var1, "supportFragmentManager");
            var2.E9(var1, "CommonTipDialog");
         }

         this.h0 = false;
         this.i0 = null;
      } else {
         this.i0 = null;
      }
   }

   private final void N6() {
      this.U6().dismiss();
      NotificationBar var1 = (NotificationBar)this.t6(R$id.mNotificationBar);
      if (var1 != null) {
         var1.n();
      }
   }

   private final CompositeDisposable mBag = new CompositeDisposable();

   /** Package-private: lets inner classes register a subscription for teardown. */
   void h0(Disposable var1) {
      this.mBag.add(var1);
   }

   private static final void Q6(HomeActivity var0, f5.i var1) {
      ne.k.f(var0, "this$0");
      ne.k.f(var1, "task");
      if (var1.n()) {
         com.google.firebase.iid.l var2 = (com.google.firebase.iid.l)var1.j();
         String var4;
         if (var2 != null) {
            var4 = var2.b();
         } else {
            var4 = null;
         }

         com.google.firebase.iid.l var3 = (com.google.firebase.iid.l)var1.j();
         if (var3 != null) {
            var3.a();
         }

         k2.b.q(var4);
         var0.v7();
      }
   }

   private final boolean R6(int var1) {
      androidx.recyclerview.widget.RecyclerView.p var3 = ((VerticalGridView)this.t6(R$id.mGridTab)).getLayoutManager();
      if (var3 != null) {
         View var4 = var3.findViewByPosition(var1);
         if (var4 != null) {
            return var4.hasFocus();
         }
      }

      return false;
   }

   private final int S6() {
      return ((Number)this.p0.getValue()).intValue();
   }

   private final int T6() {
      return ((Number)this.o0.getValue()).intValue();
   }

   private final ArrayList V6() {
      return (ArrayList)this.G.getValue();
   }

   private static final Integer X6() {
      return new UmengPushDao().queryMessageUnReadSize();
   }

   private static final void Y6(me.l var0, Object var1) {
      ne.k.f(var0, "$tmp0");
      var0.f(var1);
   }

   private static final void Z6(me.l var0, Object var1) {
      ne.k.f(var0, "$tmp0");
      var0.f(var1);
   }

   private final void a7() {
      this.O.wa(new HomeActivity$i(this));
   }

   private final void b7() {
      NotificationBar var1 = (NotificationBar)this.t6(R$id.mNotificationBar);
      if (var1 != null) {
         var1.setOnGuideCallback(new HomeActivity$j(this));
      }
   }

   private final void c7() {
      x var2 = new x(this.S4());
      this.I = var2;
      var2.k(this.V6());
      int var1 = R$id.mGridTab;
      ((VerticalGridView)this.t6(var1)).setAdapter(this.I);
      ((VerticalGridView)this.t6(var1)).setHasFixedSize(true);
      ((VerticalGridView)this.t6(var1)).setOnUnhandledKeyListener(new a9.i(this));
   }

   private static final boolean d7(HomeActivity var0, KeyEvent var1) {
      ne.k.f(var0, "this$0");
      int var2 = var1.getKeyCode();
      boolean var3 = false;
      if (var2 == 22 && ((VerticalGridView)var0.t6(R$id.mGridTab)).getFocusedChild() != null) {
         u8.h var4 = var0.J;
         boolean var7 = var3;
         if (var4 != null) {
            var7 = var3;
            if (var4.c(((ViewPager2)var0.t6(R$id.mViewPager)).getCurrentItem())) {
               var7 = true;
            }
         }

         if (var7) {
            x var5 = var0.I;
            if (var5 != null) {
               var5.m(true);
            }

            var0.J6(true);
            u8.h var6 = var0.J;
            if (var6 != null) {
               var6.e(((ViewPager2)var0.t6(R$id.mViewPager)).getCurrentItem());
            }
         }

         return true;
      } else {
         return false;
      }
   }

   private final void e7() {
      Iterator var3 = this.V6().iterator();

      while (var3.hasNext()) {
         String var2 = ((TabBean)var3.next()).getTitleStr();
         if (ne.k.a(var2, this.getResources().getString(R$string.home_category_live))) {
            this.L.add(fa.d.a.I());
         } else if (ne.k.a(var2, this.getResources().getString(R$string.home_category_featured))) {
            this.L.add(fa.d.a.G());
         } else if (ne.k.a(var2, this.getResources().getString(R$string.home_category_movies))) {
            this.L.add(fa.d.a.J());
         } else if (ne.k.a(var2, this.getResources().getString(R$string.home_category_series))) {
            this.L.add(fa.d.a.K());
         } else if (ne.k.a(var2, this.getResources().getString(R$string.home_category_kids))) {
            this.L.add(fa.d.a.H());
         } else if (ne.k.a(var2, this.getResources().getString(R$string.home_category_anime))) {
            this.L.add(fa.d.a.E());
         } else if (ne.k.a(var2, this.getResources().getString(R$string.home_category_showtime))) {
            this.L.add(fa.d.a.F());
         }
      }

      HomeActivity$l var10 = new HomeActivity$l(this);
      HomeActivity$k var5 = new HomeActivity$k(this);
      u8.h var4 = new u8.h(this);
      this.J = var4;
      var4.g(var10, var5);
      u8.h var6 = this.J;
      if (var6 != null) {
         var6.f(this.K, this.V6(), this.L, this.O);
      }

      int var1 = R$id.mViewPager;
      View var7 = ((ViewPager2)this.t6(var1)).getChildAt(0);
      ne.k.d(var7, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
      RecyclerView var8 = (RecyclerView)var7;
      var8.setClipToPadding(false);
      var8.setClipChildren(false);
      ((ViewPager2)this.t6(var1)).setUserInputEnabled(false);
      ((ViewPager2)this.t6(var1)).setAdapter(this.J);
      ((ViewPager2)this.t6(var1)).setOrientation(1);
      // Keep only the visible feature page alive: adjacent pages hold players
      // and large bitmap grids on a 1.5-3 GB TV box.
      ((ViewPager2)this.t6(var1)).setOffscreenPageLimit(1);
      ViewPager2 var9 = (ViewPager2)this.t6(var1);
      ne.k.e(var9, "mViewPager");
      r1.a(var9);
      u2.e.c("i");
      ((ViewPager2)this.t6(var1)).setCurrentItem(0);
      ((AdvertiseLayout)this.t6(R$id.adLayout)).setColumnUrl(xa.l.a.b(((TabBean)this.V6().get(0)).getTitleStr(), this.S4()));
      ((ViewPager2)this.t6(var1)).registerOnPageChangeCallback(this.r0);
      ((VerticalGridView)this.t6(R$id.mGridTab)).post(new a9.d(this));
   }

   private static final void f7(HomeActivity var0) {
      ne.k.f(var0, "this$0");
      if (!var0.O.sa()) {
         ((VerticalGridView)var0.t6(R$id.mGridTab)).requestFocus();
      }
   }

   private final void g7() {
   }

   private final void h7(String var1) {
      if (!ne.k.a(cc.l0.a.e(var1, "yyyy-MM-dd"), k2.c.i("yyyy-MM-dd"))) {
         l1 var3 = l1.a;
         Context var4 = this.S4();
         String var2 = this.S4().getString(com.module.R$string.to_set_system_time);
         ne.k.e(var2, "context.getString(com.mo…tring.to_set_system_time)");
         var3.b(var4, var2, 0, 17);
      }
   }

   private static final boolean i7(HomeActivity var0) {
      ne.k.f(var0, "this$0");
      u2.e.c("h");
      long var1 = System.currentTimeMillis();
      var0.F5();
      ((p)var0.r5()).M4();
      long var3 = System.currentTimeMillis();
      if (i2.a.a.a().V()) {
         t1 var6 = t1.a;
         if (var6.f() != null) {
            AwakenVoiceAssistEvent var5 = var6.f();
            ne.k.c(var5);
            var0.t5(var5);
            var6.i(null);
         }
      }

      u2.e.d("j", var3 - var1);
      return false;
   }

   private final void j7() {
      if (VERSION.SDK_INT == 30) {
         u9.c.h(new g());
      }
   }

   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private static final void k7() {
      int var1;
      try {
         var1 = cc.a.a.c().size();
      } catch (Exception var4) {
         var4.printStackTrace();
         return;
      }

      for (int var0 = 0; var0 < var1; var0++) {
         try {
            cc.a var2 = cc.a.a;
            if (var0 != var2.c().size() - 1) {
               ((Activity)var2.c().get(var0)).finish();
            }
         } catch (Exception var3) {
            var3.printStackTrace();
            break;
         }
      }
   }

   private final void l7(boolean var1) {
      NotificationBar var4 = (NotificationBar)this.t6(R$id.mNotificationBar);
      byte var3 = 0;
      byte var2;
      if (var1) {
         var2 = 0;
      } else {
         var2 = 8;
      }

      var4.setVisibility(var2);
      NotificationBarRootView var6 = (NotificationBarRootView)this.t6(R$id.mViewLogo);
      if (var1) {
         var2 = var3;
      } else {
         var2 = 8;
      }

      var6.setVisibility(var2);
   }

   private final void n7() {
      k2.d var2 = k2.d.a;
      if (var2.c(1)) {
         int var1 = R$id.mIvLogoCover;
         ((ImageView)this.t6(var1)).setImageResource(R$mipmap.icon_cover_halloween);
         ((ImageView)this.t6(var1)).setVisibility(0);
      } else if (var2.c(2)) {
         int var3 = R$id.mIvLogoCover;
         ((ImageView)this.t6(var3)).setImageResource(R$mipmap.icon_cover_christmas);
         ((ImageView)this.t6(var3)).setVisibility(0);
      } else if (var2.c(3)) {
         int var4 = R$id.mIvLogoCover;
         ((ImageView)this.t6(var4)).setImageResource(R$mipmap.icon_cover_newyear);
         ((ImageView)this.t6(var4)).setVisibility(0);
      } else {
         ((ImageView)this.t6(R$id.mIvLogoCover)).setVisibility(8);
      }
   }

   private final void o7() {
      if (!this.isFinishing()) {
         ha.a var1 = new ha.a();
         String var2 = this.getString(R$string.login_failed);
         ne.k.e(var2, "getString(R.string.login_failed)");
         String var3 = this.getString(R$string.account_disenable, new Object[]{xa.w.a.F()});
         ne.k.e(var3, "getString(R.string.accou…EmailUtil.getSyncEmail())");
         var1.I9(var2, var3);
         o var4 = this.d4();
         ne.k.e(var4, "supportFragmentManager");
         var1.E9(var4, "AccountDisenableDialog");
      }
   }

   private final void p7(ShowErrorMsgEvent var1) {
      String var5 = var1.getErrorCode();
      if (!ne.k.a(var5, "portal100024")) {
         if (!ne.k.a(var5, "portal100054")) {
            if (!ne.k.a(var5, "portal100000")) {
               if (ne.k.a(var5, "aaa100022")) {
                  cc.m0.a.a();
                  l2.c var6 = (l2.c)mc.i.e(l2.c.class);
                  if (var6 != null) {
                     o var11 = this.d4();
                     ne.k.e(var11, "supportFragmentManager");
                     var6.k(var11, new HomeActivity$w(this));
                  }
               } else {
                  boolean var4 = ne.k.a(var5, "aaa100082");
                  boolean var3 = true;
                  if (!var4
                     && !ne.k.a(var5, "portal100054")
                     && !ne.k.a(var5, "aaa100004")
                     && !ne.k.a(var5, "aaa100017")
                     && !ne.k.a(var5, "aaa100018")
                     && !ne.k.a(var5, "portal100024")
                     && (cc.m0.a.v() != null || !vb.a.a.i() || ne.k.a(var5, "EA17") || ne.k.a(var5, "portal200001"))) {
                     if (ne.k.a(var5, "EA16")) {
                        b1 var8 = b1.a;
                        o var13 = this.d4();
                        ne.k.e(var13, "supportFragmentManager");
                        var8.k(var13);
                     } else if (!ne.k.a(var5, "EA17") && !ne.k.a(var5, "portal200001")) {
                        if (ne.k.a(var5, "aaa100004") || ne.k.a(var5, "aaa100019") || ne.k.a(var5, "aaa100040")) {
                           this.o7();
                        } else if (ne.k.a(var5, "aaa100094")) {
                           ((p)this.r5()).r5();
                        } else if (!ne.k.a(var5, "EA7") && !ne.k.a(var5, "EA9")) {
                           this.U5(var5, false, var1.getUri(), "", "", "", "");
                           z0.h.q.a().t();
                        } else {
                           x0 var10 = x0.a;
                           var10.C(xa.g0.t.a(), zb.a.b.a(), true, "", var5, var5, "", "", "", "", "");
                           var10.F(this.S4());
                           var10.E(this.t0);
                        }
                     } else {
                        if (this.B5()) {
                           ((p)this.r5()).X4();
                        }

                        if (!this.g0) {
                           this.g0 = true;
                           t8.a var14 = t8.a.a;
                           o var9 = this.d4();
                           ne.k.e(var9, "supportFragmentManager");
                           var14.v(var9);
                        }
                     }
                  } else {
                     boolean var2 = var3;
                     if (!ne.k.a(var5, "aaa100017")) {
                        var2 = var3;
                        if (!ne.k.a(var5, "aaa100018")) {
                           if (ne.k.a(var5, "portal100024")) {
                              var2 = var3;
                           } else {
                              var2 = false;
                           }
                        }
                     }

                     if (var2) {
                        b1 var7 = b1.a;
                        o var12 = this.d4();
                        ne.k.e(var12, "supportFragmentManager");
                        var7.c(var12, new HomeActivity$x(this));
                     } else {
                        r7(this, false, false, 2, null);
                     }
                  }
               }
            }
         }
      }
   }

   private final void q7(boolean var1, boolean var2) {
      va.a var4 = (va.a)mc.i.e(va.a.class);
      if (var4 != null) {
         o var3 = this.d4();
         ne.k.e(var3, "supportFragmentManager");
         var4.b(var3, var1, "", new HomeActivity$c0(var2));
      }
   }

   private final void s7() {
      if (!this.U6().isShowing()) {
         this.U6().A();
      } else {
         this.N6();
      }
   }

   private final void t7() {
      b1 var4 = b1.a;
      o var5 = this.d4();
      ne.k.e(var5, "supportFragmentManager");
      String var2 = this.S4().getString(R$string.play_not_link_email);
      ne.k.e(var2, "context.getString(R.string.play_not_link_email)");
      String var3 = this.S4().getString(R$string.account_binding);
      ne.k.e(var3, "context.getString(R.string.account_binding)");
      String var1 = this.S4().getString(R$string.account_login);
      ne.k.e(var1, "context.getString(R.string.account_login)");
      this.i0 = var4.d(var5, var2, var3, var1, false, new HomeActivity$f0(this), true, "", true);
   }

   private final void u7() {
      String var3 = this.getString(R$string.auth_tip_no_access_play);
      ne.k.e(var3, "getString(R.string.auth_tip_no_access_play)");
      b1 var1 = b1.a;
      o var2 = this.d4();
      ne.k.e(var2, "supportFragmentManager");
      String var4 = this.getString(R$string.tip_handle_later);
      ne.k.e(var4, "getString(R.string.tip_handle_later)");
      var1.d(var2, var3, "", var4, true, new HomeActivity$g0(), true, "", true);
   }

   private final void v7() {
      String var2 = k2.b.d();
      ne.k.e(var2, "getDeviceToken()");
      boolean var1;
      if (var2.length() == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      if (!var1) {
         // subscribe(Observer) returns void; tb.a keeps the Disposable.
         HomeActivity$h0 var2x = new HomeActivity$h0(this);
         bc.f.e.a().z0().subscribe(var2x);
         this.mBag.add(var2x.a());
      }
   }

   private static final void w7(HomeActivity var0) {
      ne.k.f(var0, "this$0");
      ((NoticeTextView)var0.t6(R$id.mTextNotice)).o();
   }

   @Override
   public void A1() {
      this.K5();
   }

   @Override
   protected boolean A5() {
      return true;
   }

   @Override
   public void B(String var1) {
      ne.k.f(var1, "error");
      this.U5(var1, false, "/heartbeat", "", "", "", "");
   }

   @Override
   public int G3() {
      return this.m0;
   }

   @Override
   public void O0() {
      m var1 = this.Z;
      if (var1 != null) {
         ne.k.c(var1);
         var1.p9();
      }

      m0 var2 = cc.m0.a;
      long var3 = ((Number)i1.b.b().f(var2.m() + fa.d.a.n(), 0L)).longValue();
      SimpleDateFormat var5 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
      GetAuthInfoResult var6 = vb.a.a.h();
      GetAuthInfoResultData var7 = var6 != null ? var6.getData() : null;
      ne.k.c(var7);
      Date var8;
      try {
         var8 = var5.parse(var7.getNowTime());
      } catch (java.text.ParseException var13) {
         return;
      }
      Long var9 = var8 != null ? Long.valueOf(var8.getTime()) : null;
      if (var9 != null && i2.a.a.a().z() && var2.E() && var9.longValue() - var3 > 604800000L) {
         m var10 = new m();
         this.Z = var10;
         ne.k.c(var10);
         var10.L9(new HomeActivity$u(this));
         m var11 = this.Z;
         if (var11 != null) {
            o var12 = this.d4();
            ne.k.e(var12, "supportFragmentManager");
            var11.E9(var12, "CouponDialog");
         }
      }
   }

   public final void O6(boolean var1) {
      int var2 = R$id.mGridTab;
      ((VerticalGridView)this.t6(var2)).setFocusable(var1);
      ((NotificationBar)this.t6(R$id.mNotificationBar)).k(var1);
      this.O.ca(var1);
      if (var1) {
         ((VerticalGridView)this.t6(var2)).setDescendantFocusability(262144);
         androidx.recyclerview.widget.RecyclerView.p var3 = ((VerticalGridView)this.t6(var2)).getLayoutManager();
         View var4;
         if (var3 != null) {
            var4 = var3.findViewByPosition(0);
         } else {
            var4 = null;
         }

         if (var4 != null) {
            var4.setSelected(true);
         }
      } else {
         ((VerticalGridView)this.t6(var2)).setDescendantFocusability(393216);
      }
   }

   @Override
   public void R() {
      va.a var1 = (va.a)mc.i.e(va.a.class);
      if (var1 != null) {
         o var2 = this.d4();
         ne.k.e(var2, "supportFragmentManager");
         var1.b(var2, true, "", HomeActivity$d0.a);
      }
   }

   @Override
   public void R1() {
      new s0(this).show();
   }

   @Override
   public void U() {
      int var1 = R$id.adLayout;
      if ((AdvertiseLayout)this.t6(var1) != null) {
         TextView var2 = new TextView(this);
         var2.setTextColor(this.getResources().getColor(R$color.color_main));
         var2.setTextSize(0, zd.b.g(30));
         com.zhy.autolayout.AutoFrameLayout.a var3 = new com.zhy.autolayout.AutoFrameLayout.a(-2, -2);
         var3.gravity = 85;
         var3.rightMargin = zd.b.j(60);
         var3.bottomMargin = zd.b.j(60);
         ((AdvertiseLayout)this.t6(var1)).setTag(var2);
         ((AdvertiseLayout)this.t6(var1)).addView(var2, var3);
      }
   }

   public final wd.k U6() {
      return (wd.k)this.s0.getValue();
   }

   @Override
   public void W1(AdInfo var1) {
      ne.k.f(var1, "adInfo");
      if (!this.l0 || !s1.l1.b()) {
         new k.a(this.S4()).a(com.main.R$layout.dialog_ad_festival, null, new HomeActivity$y(this, var1));
      }
   }

   public p W6() {
      return new p(this, this);
   }

   @ye.m
   public final void adLoadCompleteMessage(AdLoadCompleteEvent var1) {
      ne.k.f(var1, "event");
      ((AdvertiseLayout)this.t6(R$id.adLayout)).c();
      ((p)this.r5()).f6();
   }

   @Override
   public void d0(GetAuthInfoResult var1) {
      ne.k.f(var1, "result");
      GetAuthInfoResultData var3 = var1.getData();
      Object var5 = null;
      String var19;
      if (var3 != null) {
         var19 = var3.getNowTime();
      } else {
         var19 = null;
      }

      this.h7(String.valueOf(var19));
      u2.e.c("k");
      var3 = var1.getData();
      ne.k.c(var3);
      this.V = var3;
      m0 var6 = cc.m0.a;
      if (var6.J()) {
         GetAuthInfoResultData var4 = this.V;
         var3 = var4;
         if (var4 == null) {
            ne.k.r("freeData");
            var3 = null;
         }

         if (ne.k.a(var3.getGetFreeAuthFlag(), "yes")) {
            var4 = this.V;
            var3 = var4;
            if (var4 == null) {
               ne.k.r("freeData");
               var3 = null;
            }

            if (ne.k.a(var3.getUserIdentity(), "1")) {
               var4 = this.V;
               var3 = var4;
               if (var4 == null) {
                  ne.k.r("freeData");
                  var3 = null;
               }

               if (ne.k.a(var3.getHasPay(), "0")) {
                  var4 = this.V;
                  var3 = var4;
                  if (var4 == null) {
                     ne.k.r("freeData");
                     var3 = null;
                  }

                  if (ne.k.a(var3.getHasFreeAuth(), "0")) {
                     if (!i2.a.a.a().E()) {
                        ((p)this.r5()).s5();
                     } else {
                        ha.x0 var17 = new ha.x0();
                        o var30 = this.d4();
                        ne.k.e(var30, "supportFragmentManager");
                        var17.E9(var30, "NewUserFirstDialog");
                     }

                     return;
                  }
               }
            }
         }
      }

      b1 var25 = b1.a;
      o var34 = this.d4();
      ne.k.e(var34, "supportFragmentManager");
      var25.a(var34, "CommonTipDialog");
      NotificationBar var26 = (NotificationBar)this.t6(R$id.mNotificationBar);
      if (var26 != null) {
         var26.F();
      }

      this.g7();
      if (var6.J()) {
         GetAuthInfoResultData var35 = var1.getData();
         if (var6.B()) {
            this.t7();
         } else {
            GetAuthInfoResultData var8 = var1.getData();
            String var9;
            if (var8 != null) {
               var9 = var8.getTips();
            } else {
               var9 = null;
            }

            if (rb.a.g(var9) && !((p)this.r5()).d6()) {
               String var10;
               if (var35 != null) {
                  var10 = var35.getRenewFlag();
               } else {
                  var10 = null;
               }

               if (ne.k.a(var10, "2")) {
                  String var7 = this.S4().getString(com.swlauthnew.R$string.authmanager_purchase);
                  jc.a var11 = this.N;
                  if (var11 != null) {
                     var11.q();
                  }

                  String var12;
                  if (var35 != null) {
                     var12 = var35.getType();
                  } else {
                     var12 = null;
                  }

                  String var27;
                  if (var35 != null) {
                     var27 = var35.getTips();
                  } else {
                     var27 = null;
                  }

                  int var2;
                  if (var35 != null) {
                     var2 = var35.getRemainingDays();
                  } else {
                     var2 = 0;
                  }

                  UserInfo var36 = var6.v();
                  String var37;
                  if (var36 != null) {
                     var37 = var36.getUserId();
                  } else {
                     var37 = null;
                  }

                  this.N = new jc.a(this, var12, var27, var2, var37, var7);
                  ((p)this.r5()).l6(true);
               } else {
                  String var13;
                  if (var35 != null) {
                     var13 = var35.getShowType();
                  } else {
                     var13 = null;
                  }

                  if (ne.k.a(var13, "1")) {
                     String var40 = this.S4().getString(com.vod.R$string.have_activation_code_new);
                     jc.a var14 = this.N;
                     if (var14 != null) {
                        var14.q();
                     }

                     String var15;
                     if (var35 != null) {
                        var15 = var35.getType();
                     } else {
                        var15 = null;
                     }

                     String var28;
                     if (var35 != null) {
                        var28 = var35.getTips();
                     } else {
                        var28 = null;
                     }

                     int var18;
                     if (var35 != null) {
                        var18 = var35.getRemainingDays();
                     } else {
                        var18 = 0;
                     }

                     UserInfo var38 = var6.v();
                     String var39;
                     if (var38 != null) {
                        var39 = var38.getUserId();
                     } else {
                        var39 = null;
                     }

                     this.N = new jc.a(this, var15, var28, var18, var39, var40);
                     ((p)this.r5()).l6(true);
                  }
               }
            }
         }
      }

      UserInfo var29 = var6.v();
      String var16 = (String)var5;
      if (var29 != null) {
         var16 = var29.getAccountType();
      }

      if (ne.k.a(var16, "2") && !i2.a.a.a().w()) {
         this.u7();
      }
   }

   @Override
   public void d2(List var1) {
      if (var1 != null) {
         Iterator var3 = var1.iterator();

         for (int var2 = 0; var3.hasNext(); var2++) {
            CouponCodeList var4 = (CouponCodeList)var3.next();
            if (var2 < 0) {
               ce.j.j();
            }

            var4 = var4;
            this.Y.add(((CouponCodeList)var1.get(var2)).getId());
         }
      }
   }

   @Override
   public boolean dispatchKeyEvent(KeyEvent var1) {
      ne.k.f(var1, "event");
      if (var1.isLongPress()) {
         this.n0 = var1.getKeyCode();
      }

      if (var1.getKeyCode() != this.n0 && var1.getAction() == 0) {
         this.n0 = var1.getKeyCode();
         dd.d.c(String.valueOf(var1.getKeyCode()), "start");
      } else if (var1.getAction() == 1) {
         this.n0 = 0;
         dd.d.c(String.valueOf(var1.getKeyCode()), "stop");
      }

      return super.dispatchKeyEvent(var1);
   }

   @Override
   public void e() {
      qc.c var2 = mc.i.d("http://module_login/ForcePasswordChangeActivity").t(262144);
      Context var1 = this.S4();
      ne.k.c(var1);
      var2.n(var1, null);
   }

   @Override
   public void f1(long var1, long var3) {
      AdvertiseLayout var6 = (AdvertiseLayout)this.t6(R$id.adLayout);
      TextView var5 = null;
      Object var9;
      if (var6 != null) {
         var9 = var6.getTag();
      } else {
         var9 = null;
      }

      if (var9 instanceof TextView) {
         var5 = (TextView)var9;
      }

      var1 = 100 * var1 / var3;
      String var7 = this.S4().getString(com.mobile.autoupdate.R$string.download_ing_notify);
      ne.k.e(var7, "context.getString(com.mo…ring.download_ing_notify)");
      ne.x var10 = ne.x.a;
      String var11 = String.format("%s%d%%", Arrays.copyOf(new Object[]{var7, var1}, 2));
      ne.k.e(var11, "format(format, *args)");
      if (var5 != null) {
         var5.setText(Html.fromHtml(var11));
      }
   }

   @Override
   public void f3(AdInfo var1) {
      ne.k.f(var1, "adInfo");
      if (!this.l0 || !s1.l1.b()) {
         ha.b var2 = new ha.b(this.S4());
         var2.c(var1);
         var2.show();
      }
   }

   @Override
   protected void g5() {
      cc.l.a.b("setModuleBridging");
      this.m0 = this.getIntent().getIntExtra("formPageKey", 1);
      x var1 = this.I;
      if (var1 != null) {
         var1.l(this.q0);
      }

      this.a7();
      this.e7();
      ((p)this.r5()).f6();
      NotificationBar var2 = (NotificationBar)this.t6(R$id.mNotificationBar);
      if (var2 != null) {
         var2.setOnIconClickListener(new HomeActivity$c(this));
      }

      o9.a.e().h(this);
   }

   @ye.m
   public final void handleExchangeSuccess(g2.b var1) {
      ne.k.f(var1, "event");
      if (cc.m0.a.v() != null) {
         ((p)this.r5()).m2();
         ((p)this.r5()).R5();
      }
   }

   @ye.m(threadMode = ThreadMode.MAIN)
   public final void handleMessageUpdateEvent(MsgUnReadSizeUpdateEvent var1) {
      ne.k.f(var1, "event");
      this.mBag.add(Observable.fromCallable(new a9.a()).compose(u2.f.b()).subscribe(new a9.b(new HomeActivity$f(this)), new a9.c(HomeActivity$g.a)));
   }

   @Override
   public void k3() {
      this.O.ya();
   }

   @Override
   public void l(List var1, String var2, boolean var3) {
      ne.k.f(var1, "deviceList");
      ne.k.f(var2, "tempToken");
      if (var3) {
         v var7 = this.j0;
         if (var7 != null) {
            var7.Q9(var1);
         }
      } else {
         ha.v.a var5 = ha.v.P0;
         Context var4 = this.S4();
         ne.k.c(var4);
         v var6 = var5.a(var4, var1, var2, false);
         var6.V9(new HomeActivity$v(this, var6));
         this.j0 = var6;
      }
   }

   @Override
   public void m0(String var1) {
      vb.a var4 = vb.a.a;
      GetAuthInfoResult var2 = var4.h();
      Object var3 = null;
      if (var2 != null) {
         var2 = var4.h();
         GetAuthInfoResultData var11;
         if (var2 != null) {
            var11 = var2.getData();
         } else {
            var11 = null;
         }

         ne.k.c(var11);
         this.V = var11;
      }

      m0 var5 = cc.m0.a;
      if (var5.J()) {
         GetAuthInfoResultData var20 = this.V;
         GetAuthInfoResultData var12 = var20;
         if (var20 == null) {
            ne.k.r("freeData");
            var12 = null;
         }

         if (ne.k.a(var12.getGetFreeAuthFlag(), "yes")) {
            GetAuthInfoResultData var21 = this.V;
            GetAuthInfoResultData var13 = var21;
            if (var21 == null) {
               ne.k.r("freeData");
               var13 = null;
            }

            if (ne.k.a(var13.getUserIdentity(), "1")) {
               GetAuthInfoResultData var22 = this.V;
               GetAuthInfoResultData var14 = var22;
               if (var22 == null) {
                  ne.k.r("freeData");
                  var14 = null;
               }

               if (ne.k.a(var14.getHasPay(), "0")) {
                  GetAuthInfoResultData var23 = this.V;
                  GetAuthInfoResultData var15 = var23;
                  if (var23 == null) {
                     ne.k.r("freeData");
                     var15 = null;
                  }

                  if (ne.k.a(var15.getHasFreeAuth(), "0")) {
                     if (!i2.a.a.a().E()) {
                        ((p)this.r5()).s5();
                     } else {
                        ha.x0 var19 = new ha.x0();
                        o var9 = this.d4();
                        ne.k.e(var9, "supportFragmentManager");
                        var19.E9(var9, "NewUserFirstDialog");
                     }

                     return;
                  }
               }
            }
         }
      }

      i2.a var16 = i2.a.a;
      if (var16.a().H()) {
         b1 var24 = b1.a;
         o var6 = this.d4();
         ne.k.e(var6, "supportFragmentManager");
         var24.a(var6, "CommonTipDialog");
         this.i0 = null;
         NotificationBar var7 = (NotificationBar)this.t6(R$id.mNotificationBar);
         if (var7 != null) {
            var7.F();
         }

         this.g7();
         UserInfo var25 = var5.v();
         var1 = (String)var3;
         if (var25 != null) {
            var1 = var25.getAccountType();
         }

         if (ne.k.a(var1, "2") && !var16.a().w()) {
            this.u7();
            return;
         }

         if (var5.J() && var5.B()) {
            this.t7();
         }
      } else {
         UserInfo var17 = var5.v();
         if (var17 != null) {
            var17.setHasPay("0");
         }

         String var18 = var1;
         if (var1 == null) {
            var18 = "";
         }

         this.U5(var18, false, "apk", "", "", "", "");
      }
   }

   public final void m7(boolean var1) {
      this.O6(var1 ^ true);
      this.l7(var1 ^ true);
      VerticalGridView var3 = (VerticalGridView)this.t6(R$id.mGridTab);
      int var2;
      if (var1) {
         var2 = 8;
      } else {
         var2 = 0;
      }

      label25: {
         var3.setVisibility(var2);
         if (var1) {
            var2 = R$id.mGridTabBg;
            if (this.t6(var2).getVisibility() == 0) {
               this.t6(var2).setVisibility(4);
               break label25;
            }
         }

         if (!var1) {
            var2 = R$id.mGridTabBg;
            if (this.t6(var2).getVisibility() == 4) {
               this.t6(var2).setVisibility(0);
            }
         }
      }

      if (var1) {
         android.widget.FrameLayout.LayoutParams var8 = new android.widget.FrameLayout.LayoutParams(-1, -1);
         var2 = R$id.mViewPager;
         ((ViewPager2)this.t6(var2)).setLayoutParams(var8);
         ((ViewPager2)this.t6(var2)).setPadding(0, 0, 0, 0);
      } else {
         android.widget.FrameLayout.LayoutParams var9 = new android.widget.FrameLayout.LayoutParams(-1, -1);
         var9.topMargin = AutoSizeUtils.dp2px(this, 80.0F);
         var2 = R$id.mViewPager;
         ((ViewPager2)this.t6(var2)).setLayoutParams(var9);
         ((ViewPager2)this.t6(var2)).setPadding(0, AutoSizeUtils.dp2px(this, 13.0F), 0, 0);
      }
   }

   @Override
   public void o0() {
      new k0(this.S4(), new HomeActivity$z(this), new HomeActivity$a0(this), new HomeActivity$b0(this)).show();
   }

   @Override
   public void onBackPressed() {
      if (this.U6().isShowing()) {
         this.N6();
      } else {
         this.K5();
      }
   }

   @Override
   protected void onCreate(Bundle var1) {
      fa.b.c(this.getApplicationContext());
      if (var1 != null) {
         var1.remove("android:support:fragments");
      }

      u2.e.c("f");
      long var2 = System.currentTimeMillis();
      super.onCreate(var1);
      ab.d.a.j(this);
      this.c7();
      this.b7();
      u2.e.d("g", System.currentTimeMillis() - var2);
      Looper.myQueue().addIdleHandler(new a9.f(this));
      this.j7();
      u2.h.d(this);
   }

   @Override
   protected void onDestroy() {
      this.mBag.clear();
      ab.d.a.h();
      o9.a.e().l(this);
      NoticeManagerNew.getInstance().closeNotice();
      jc.a var1 = this.N;
      if (var1 != null) {
         var1.q();
      }

      x0.a.x(true);
      o3.e.f.a(this).h();
      c0.b(this);
      super.onDestroy();
   }

   @ye.m(sticky = true, threadMode = ThreadMode.MAIN)
   public final void onEventShowErrorMsg(ShowErrorMsgEvent var1) {
      ne.k.f(var1, "event");
      ye.c.d().t(var1);
      xa.w.a.v(new HomeActivity$r(this, var1), null, null);
   }

   @ye.m(threadMode = ThreadMode.MAIN)
   public final void onEventTimeChanged(TimeChangedEvent var1) {
      ne.k.f(var1, "event");
      NotificationBar var2 = (NotificationBar)this.t6(R$id.mNotificationBar);
      if (var2 != null) {
         var2.setTime(var1.getTimeInfo());
      }
   }

   @ye.m(threadMode = ThreadMode.MAIN)
   public final void onEventUsbChanged(UsbChangedEvent var1) {
      ne.k.f(var1, "event");
      NotificationBar var2 = (NotificationBar)this.t6(R$id.mNotificationBar);
      if (var2 != null) {
         var2.E();
      }
   }

   @Override
   public boolean onKeyDown(int var1, KeyEvent var2) {
      ne.k.f(var2, "event");
      StringBuilder var7 = new StringBuilder();
      var7.append("c");
      var7.append(var1);
      u2.e.e(2, var7.toString());
      boolean var3 = true;
      boolean var5;
      if (var1 == 82 && var2.getAction() == 0) {
         jc.a var13 = this.N;
         boolean var6;
         if (var13 != null) {
            var6 = var13.u();
         } else {
            var6 = false;
         }

         var5 = var6;
         if (var6) {
            return true;
         }
      } else {
         var5 = false;
      }

      boolean var11;
      label85: {
         if (var1 != 19) {
            if (var1 != 20) {
               var11 = var5;
               break label85;
            }

            if (((NotificationBar)this.t6(R$id.mNotificationBar)).getFocusedChild() != null) {
               x var14 = this.I;
               if (var14 != null) {
                  var14.m(false);
               }

               this.J6(false);
               ((VerticalGridView)this.t6(R$id.mGridTab)).requestFocus();
            } else {
               int var4 = R$id.mGridTab;
               var11 = var5;
               if (((VerticalGridView)this.t6(var4)).getFocusedChild() == null) {
                  break label85;
               }

               var11 = var5;
               if (((VerticalGridView)this.t6(var4)).getSelectedPosition() != ((VerticalGridView)this.t6(var4)).getChildCount() - 1) {
                  break label85;
               }
            }
         } else {
            int var8 = R$id.mGridTab;
            var11 = var5;
            if (((VerticalGridView)this.t6(var8)).getFocusedChild() == null) {
               break label85;
            }

            var11 = var5;
            if (((VerticalGridView)this.t6(var8)).getSelectedPosition() != 0) {
               break label85;
            }

            x var15 = this.I;
            if (var15 != null) {
               var15.m(true);
            }

            this.J6(true);
            if (!this.R6(0) && !this.R6(1)) {
               ((NotificationBar)this.t6(R$id.mNotificationBar)).t();
            } else {
               ((NotificationBar)this.t6(R$id.mNotificationBar)).m();
            }
         }

         var11 = true;
      }

      var5 = var11;
      if (!var11) {
         var5 = var11;
         if (this.O.sa()) {
            var5 = this.O.onKeyDown(var1, var2);
         }
      }

      var11 = var5;
      if (!var5) {
         int var9 = R$id.mViewPager;
         var11 = var5;
         if (((ViewPager2)this.t6(var9)).getCurrentItem() < this.L.size()) {
            label62: {
               u8.h var16 = this.J;
               if (var16 != null) {
                  aa.b var17 = var16.d(((ViewPager2)this.t6(var9)).getCurrentItem());
                  if (var17 != null && var17.b5()) {
                     break label62;
                  }
               }

               var3 = false;
            }

            var11 = var5;
            if (var3) {
               u8.h var18 = this.J;
               ne.k.c(var18);
               aa.b var19 = var18.d(((ViewPager2)this.t6(var9)).getCurrentItem());
               ne.k.c(var19);
               var11 = var19.onKeyDown(var1, var2);
            }
         }
      }

      if (!var11) {
         var11 = super.onKeyDown(var1, var2);
      }

      return var11;
   }

   public boolean onKeyUp(int var1, KeyEvent var2) {
      ne.k.f(var2, "event");
      boolean var3;
      if (this.O.sa()) {
         var3 = this.O.ta(var1, var2);
      } else {
         var3 = false;
      }

      return var3 ? var3 : super.onKeyUp(var1, var2);
   }

   @Override
   protected void onRestart() {
      super.onRestart();
      this.E = false;
   }

   private android.media.AudioManager mAudioManager;
   private android.media.AudioManager.OnAudioFocusChangeListener mAudioFocusListener;
   private boolean mHasAudioFocus;

   private final void requestAudioFocus() {
      if (this.mHasAudioFocus) {
         return;
      }
      if (this.mAudioManager == null) {
         this.mAudioManager = (android.media.AudioManager)this.getSystemService("audio");
      }
      if (this.mAudioFocusListener == null) {
         this.mAudioFocusListener = new android.media.AudioManager.OnAudioFocusChangeListener() {
            @Override
            public void onAudioFocusChange(int var1) {
               if (var1 == android.media.AudioManager.AUDIOFOCUS_LOSS) {
                  HomeActivity.this.mHasAudioFocus = false;
                  // Existing live-player subscriber: stops the stream.
                  ye.c.d().m(new com.module.event.StopLiveStreamEvent());
               }
            }
         };
      }
      if (this.mAudioManager != null) {
         this.mHasAudioFocus = this.mAudioManager.requestAudioFocus(this.mAudioFocusListener, android.media.AudioManager.STREAM_MUSIC, android.media.AudioManager.AUDIOFOCUS_GAIN) == android.media.AudioManager.AUDIOFOCUS_REQUEST_GRANTED;
      }
   }

   private final void abandonAudioFocus() {
      if (this.mAudioManager != null && this.mAudioFocusListener != null && this.mHasAudioFocus) {
         this.mAudioManager.abandonAudioFocus(this.mAudioFocusListener);
      }
      this.mHasAudioFocus = false;
   }

   @Override
   protected void onResume() {
      super.onResume();
      this.requestAudioFocus();
      ye.c.d().m(new MsgUnReadSizeUpdateEvent());
      if (VERSION.SDK_INT >= 28) {
         jc.a var1 = this.N;
         if (var1 != null) {
            var1.o();
         }
      }

      this.n7();
      c8.c0.a.t(this);
   }

   @Override
   protected void onPause() {
      this.abandonAudioFocus();
      super.onPause();
   }

   @Override
   protected void onStop() {
      super.onStop();
      this.E = true;
   }

   @Override
   public void onSuccess() {
      int var1 = R$id.adLayout;
      AdvertiseLayout var2 = (AdvertiseLayout)this.t6(var1);
      Object var4;
      if (var2 != null) {
         var4 = var2.getTag();
      } else {
         var4 = null;
      }

      TextView var5;
      if (var4 instanceof TextView) {
         var5 = (TextView)var4;
      } else {
         var5 = null;
      }

      if (var5 != null) {
         AdvertiseLayout var3 = (AdvertiseLayout)this.t6(var1);
         if (var3 != null) {
            var3.removeView(var5);
         }
      }

      AdvertiseLayout var6 = (AdvertiseLayout)this.t6(var1);
      if (var6 != null) {
         var6.setTag(null);
      }

      u9.c.b(this.S4(), u9.c.d(this.S4(), y9.d.d.b()), this.E);
   }

   @ye.m(threadMode = ThreadMode.MAIN)
   public final void playSearchLiveChannel(PlayVoiceSearchLiveEvent var1) {
      ne.k.f(var1, "event");
      if (c8.f.a.C() && !rb.a.d(var1.getChannelCode())) {
         xa.y.a.c(this, LiveVoiceSearchActivity.class, Boolean.TRUE, new HomeActivity$s(var1));
         t1.a.e();
         ye.c.d().m(new StopWhenPlayVoiceLiveEvent());
      }
   }

   @ye.m(sticky = true, threadMode = ThreadMode.MAIN)
   public final void refreshTableMessage(RefreshTableTitleEvent var1) {
      ne.k.f(var1, "event");
      x var4 = this.I;
      boolean var3 = false;
      boolean var2 = var3;
      if (var4 != null) {
         var2 = var3;
         if (!var4.d()) {
            var2 = true;
         }
      }

      if (var2) {
         var4 = this.I;
         if (var4 != null) {
            var4.notifyDataSetChanged();
         }
      }

      ye.c.d().t(var1);
   }

   @ye.m
   public final void refreshUerInfoDisplayMessage(RefreshUerInfoDisplayEvent var1) {
      ne.k.f(var1, "event");
      NotificationBar var2 = (NotificationBar)this.t6(R$id.mNotificationBar);
      if (var2 != null) {
         var2.F();
      }

      if (var1.getUserIdentityChanged()) {
         ye.c.d().m(new ChangeUserAccountSuccessEvent());
         b1 var3 = b1.a;
         o var4 = this.d4();
         ne.k.e(var4, "supportFragmentManager");
         var3.a(var4, "CommonTipDialog");
      }
   }

   @ye.m
   public final void showJoinMembershipMessage(ShowJoinMembershipEvent var1) {
      ne.k.f(var1, "event");
      this.h0 = true;
      this.M6();
   }

   @Override
   public void t5(AwakenVoiceAssistEvent var1) {
      ne.k.f(var1, "event");
      if (((ViewPager2)this.t6(R$id.mViewPager)).getCurrentItem() == this.F) {
         t var2 = this.O;
         if (var2 != null) {
            var2.ea(var1);
         }
      }
   }

   public View t6(int var1) {
      Map var4 = this.u0;
      View var3 = (View)var4.get(var1);
      View var2 = var3;
      if (var3 == null) {
         var2 = this.findViewById(var1);
         if (var2 != null) {
            var4.put(var1, var2);
         } else {
            var2 = null;
         }
      }

      return var2;
   }

   @Override
   public void u0(Exception var1) {
      int var2 = R$id.adLayout;
      AdvertiseLayout var4 = (AdvertiseLayout)this.t6(var2);
      Object var5;
      if (var4 != null) {
         var5 = var4.getTag();
      } else {
         var5 = null;
      }

      TextView var6;
      if (var5 instanceof TextView) {
         var6 = (TextView)var5;
      } else {
         var6 = null;
      }

      if (var6 != null) {
         AdvertiseLayout var3 = (AdvertiseLayout)this.t6(var2);
         if (var3 != null) {
            var3.removeView(var6);
         }
      }

      AdvertiseLayout var7 = (AdvertiseLayout)this.t6(var2);
      if (var7 != null) {
         var7.setTag(null);
      }
   }

   @ye.m
   public final void updateCouponReceiveStatus(UpdateCouponReceiveStatus var1) {
      ne.k.f(var1, "event");
      NotificationBar var2 = (NotificationBar)this.t6(R$id.mNotificationBar);
      if (var2 != null) {
         var2.D();
      }
   }

   @Override
   public void v(boolean var1) {
      if (var1) {
         v var2 = this.j0;
         if (var2 != null) {
            var2.p9();
         }
      }

      b1 var6 = b1.a;
      o var5 = this.d4();
      ne.k.e(var5, "supportFragmentManager");
      String var3 = this.S4().getString(com.module.R$string.login_invaild_text);
      String var7 = var3;
      if (var3 == null) {
         var7 = "";
      }

      String var4 = this.S4().getString(com.module.R$string.commmon_refresh_text);
      var3 = var4;
      if (var4 == null) {
         var3 = "";
      }

      var6.i(var5, var7, "", var3, true, new HomeActivity$e0(this), false, "", true);
   }

   @Override
   public void y0() {
      this.runOnUiThread(new a9.e(this));
   }

   @Override
   public void y2(int var1) {
      new n0(var1, this.S4(), new HomeActivity$t(this)).show();
   }

   @Override
   public void z(String var1) {
      ne.k.f(var1, "areaFlag");
      int var2 = var1.length() > 0 ? 1 : 0;
      if (var2 != 0) {
         int var3 = R$id.mTextAreaFlag;
         ((TextView)this.t6(var3)).setVisibility(0);
         ((TextView)this.t6(var3)).setText(var1);
      } else {
         ((TextView)this.t6(R$id.mTextAreaFlag)).setVisibility(8);
      }
   }

   @Override
   public void z0(String var1, List var2) {
      ne.k.f(var1, "msg");
      int var3 = var1.hashCode();
      if (var3 != -1867169789) {
         if (var3 != -1787829842) {
            if (var3 == -1281977283 && var1.equals("failed")) {
               if (cc.m0.a.r() > 2) {
                  var1 = this.getResources().getString(com.module.R$string.coupons_retrieve_failed_again);
                  ne.k.e(var1, "resources.getString(com.…ns_retrieve_failed_again)");
                  Toast.makeText(this.S4(), var1, 1).show();
               } else {
                  var1 = this.getResources().getString(com.module.R$string.coupons_retrieve_failed);
                  ne.k.e(var1, "resources.getString(com.….coupons_retrieve_failed)");
                  Toast.makeText(this.S4(), var1, 0).show();
               }
            }
         } else if (var1.equals("noQualification")) {
            var1 = this.getResources().getString(com.module.R$string.coupons_activity_expired);
            ne.k.e(var1, "resources.getString(com.…coupons_activity_expired)");
            m0 var12 = cc.m0.a;
            var12.b();
            var12.d0(0);
            var12.W(false);
            NotificationBar var13 = (NotificationBar)this.t6(R$id.mNotificationBar);
            if (var13 != null) {
               var13.D();
            }

            Toast.makeText(this.S4(), var1, 0).show();
            m var8 = this.Z;
            ne.k.c(var8);
            var8.o9();
            this.Z = null;
         }
      } else if (var1.equals("success")) {
         l1 var4 = l1.a;
         Context var9 = this.S4();
         String var14 = this.S4().getResources().getString(com.module.R$string.home_coupon_receive);
         ne.k.e(var14, "context.resources.getStr…ring.home_coupon_receive)");
         var4.b(var9, var14, 0, 17);
         m0 var10 = cc.m0.a;
         var10.W(false);
         var10.b();
         var10.d0(0);
         var1 = u2.d.a().toJson(this.Y);
         NotificationBar var15 = (NotificationBar)this.t6(R$id.mNotificationBar);
         if (var15 != null) {
            var15.D();
         }

         m var16 = this.Z;
         ne.k.c(var16);
         var16.o9();
         this.Z = null;
         mc.i.d("http://module_mine/UserCenterActivity").u("SELECTED_POSITION", 1).w("couponIdList", var1).u("SELECTED_FRAGMENT_POSITION", 1).n(this.S4(), null);
      }
   }

   @Override
   public void z2(int var1) {
      p0 var3 = new p0(var1);
      o var2 = this.d4();
      ne.k.e(var2, "supportFragmentManager");
      var3.E9(var2, "FreeGiftNoBindingDialog");
   }

   @Override
   protected int z5() {
      return com.main.R$layout.activity_home;
   }

   // Synthetic accessors present in the original dex; the decompiled inner
   // classes are top-level sources and call these exact names.
   public static final u8.h A6(HomeActivity var0) {
      return var0.J;
   }

   public static final int B6(HomeActivity var0) {
      return var0.M;
   }

   public static final x C6(HomeActivity var0) {
      return var0.I;
   }

   public static final ArrayList D6(HomeActivity var0) {
      return var0.V6();
   }

   public static final void E6(HomeActivity var0, boolean var1) {
      var0.l0 = var1;
   }

   public static final void F6(HomeActivity var0, int var1) {
      var0.M = var1;
   }

   public static final void G6(HomeActivity var0, ShowErrorMsgEvent var1) {
      var0.p7(var1);
   }

   public static final void H6(HomeActivity var0, boolean var1, boolean var2) {
      var0.q7(var1, var2);
   }

   public static final void I6(HomeActivity var0) {
      var0.s7();
   }

   public static final void w6(HomeActivity var0, boolean var1) {
      var0.J6(var1);
   }

   public static final void x6(HomeActivity var0, View var1) {
      var0.K6(var1);
   }

   public static final ha.v y6(HomeActivity var0) {
      return var0.j0;
   }

   public static final t z6(HomeActivity var0) {
      return var0.O;
   }

   static void r7(HomeActivity var0, boolean var1, boolean var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = false;
      }
      var0.q7(var1, var2);
   }

   public static void e6(HomeActivity var0, f5.i var1) {
      Q6(var0, var1);
   }

   public static boolean g6(HomeActivity var0, KeyEvent var1) {
      return d7(var0, var1);
   }

   public static boolean h6(HomeActivity var0) {
      return i7(var0);
   }

   public static void i6(me.l var0, Object var1) {
      Y6(var0, var1);
   }

   public static void j6() {
      k7();
   }

   public static Integer l6() {
      return X6();
   }

   public static void p6(HomeActivity var0) {
      w7(var0);
   }

   public static void q6(db.l var0, HomeActivity var1) {
      L6(var0, var1);
   }

   public static void r6(HomeActivity var0) {
      f7(var0);
   }

   public static void s6(me.l var0, Object var1) {
      Z6(var0, var1);
   }

   @Override
   public ca.a s5() {
      return this.W6();
   }
}
