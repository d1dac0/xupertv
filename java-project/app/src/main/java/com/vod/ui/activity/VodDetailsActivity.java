package com.vod.ui.activity;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import be.h;
import be.i;
import com.core.sysopt.mark.vod.detail.VodDetailRootView;
import com.download.bean.DownloadModel;
import com.download.util.AutoDownloadObserver;
import com.download.util.AutoDownloadObserver;
import com.lzy.okgo.model.Progress;
import com.module.bean.Album;
import com.module.childlock.view.MarqueTextView;
import com.module.event.AutoPlayNextEpisodeEvent;
import com.module.event.AwakenVoiceAssistEvent;
import com.module.event.FinishVodDetailEvent;
import com.module.event.StopWhenPlayVoiceLiveEvent;
import com.module.event.SubtitleSelectEvent;
import com.module.event.UpdateSubscribeEvent;
import com.module.event.UpdateVodFavEvent;
import com.module.view.LoadingView;
import com.request.result.AddSubscribeData;
import com.request.result.AssetData;
import com.request.result.FavIdDataItem;
import com.request.result.FavoriteList;
import com.request.result.SearchByContentResultData;
import com.vod.R$color;
import com.vod.R$drawable;
import com.vod.R$id;
import com.vod.R$layout;
import com.vod.R$string;
import com.vod.view.VodDetailBottomScrollView;
import com.vod.view.VodDetailLeftPanel;
import com.vod.view.VodDetailMenuPanel;
import com.vod.view.VodPlayerWindow;
import com.zhy.autolayout.AutoFrameLayout;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.Serializable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import me.l;
import nd.n;
import nd.o;
import ne.k;
import o3.g;
import org.greenrobot.eventbus.ThreadMode;
import p3.d;
import pd.v;
import sd.l1;
import sd.m1;
import sd.n1;
import sd.o1;
import sd.q1;
import sd.r1;
import sd.s1;
import sd.t1;
import u2.f;

import xa.p1;
import xa.y;
import ye.m;

public final class VodDetailsActivity extends com.module.basemvp.a implements o {
   public static final VodDetailsActivity$a q0 = new VodDetailsActivity$a();
   static boolean r0;
   private final String E;
   public String F;
   public String G;
   public int H;
   public String I;
   AssetData J;
   public boolean K;
   public boolean L;
   public String M;
   public String N;
   public String O;
   private final CompositeDisposable mBag = new CompositeDisposable();
   private final Runnable mNoticeHider = new Runnable() {
      @Override
      public void run() {
         J6(VodDetailsActivity.this);
      }
   };
   private Disposable V;
   int W;
   int X;
   int Y;
   public boolean Z;
   public long g0;
   public int h0;
   public String i0;
   public String j0;
   private int k0;
   private String l0;
   public boolean m0;
   private final h n0;
   Disposable o0;
   public Map p0;

   public VodDetailsActivity() {
      super();
      this.p0 = new LinkedHashMap();
      this.E = "VodDetailsActivity";
      this.F = "";
      this.G = "";
      this.I = "";
      this.M = "";
      this.N = "";
      this.O = "";
      this.Y = 1;
      this.g0 = -1L;
      this.h0 = -1;
      this.i0 = "";
      this.j0 = "";
      this.l0 = "";
      this.n0 = be.i.b(new VodDetailsActivity$c(this));
   }

   public static final int A6(VodDetailsActivity var0) {
      return var0.W;
   }

   public static final Disposable B6(VodDetailsActivity var0) {
      return var0.o0;
   }

   public static final int C6(VodDetailsActivity var0) {
      return var0.Y;
   }

   public static final int D6(VodDetailsActivity var0) {
      return var0.X;
   }

   public static final void E6(VodDetailsActivity var0) {
      var0.W6();
   }

   public static final void F6(VodDetailsActivity var0, boolean var1) {
      var0.b7(var1);
   }

   public static final void G6(boolean var0) {
      r0 = var0;
   }

   public static final void H6(VodDetailsActivity var0, String var1) {
      var0.i7(var1);
   }

   public static final void I6(VodDetailsActivity var0) {
      var0.o7();
   }

   public static final void t6(VodDetailsActivity var0) {
      var0.L6();
   }

   public static final void w6(VodDetailsActivity var0) {
      var0.M6();
   }

   public static final void x6(VodDetailsActivity var0) {
      var0.N6();
   }

   public static final AssetData y6(VodDetailsActivity var0) {
      return var0.J;
   }

   public static final boolean z6() {
      return r0;
   }

   private static final void J6(VodDetailsActivity var0) {
      ne.k.f(var0, "this$0");
      int var1 = R$id.mLayoutNotice;
      if ((AutoFrameLayout)var0.s6(var1) != null) {
         ((AutoFrameLayout)var0.s6(var1)).setVisibility(8);
      }
   }

   private final void K6() {
      if (cc.a.a.c().size() == 1) {
         mc.i.d("http://module_main/HomeActivity").u("formPageKey", 2).t(67108864).n(this, null);
      }
   }

   final void L6() {
      if (this.J != null) {
         if (o3.g.h.a().q()) {
            if (!this.R6().isShowing()) {
               d var1 = this.R6();
               AssetData var2 = this.J;
               ne.k.c(var2);
               var1.m(var2, this.G);
               this.R6().show();
            }
         } else {
            p1.i(this.o5(), this.getString(R$string.download_please_insert_storage));
         }
      }
   }

   final void M6() {
      AssetData var1 = this.J;
      if (var1 != null) {
         String var5;
         if (var1 != null) {
            var5 = var1.getHasFavorite();
         } else {
            var5 = null;
         }

         if (ne.k.a(var5, "1")) {
            n var2 = (n)this.r5();
            var1 = this.J;
            ne.k.c(var1);
            var2.e3(var1.getFavoriteId());
         } else {
            n var3 = (n)this.r5();
            String var4 = this.G;
            var1 = this.J;
            ne.k.c(var1);
            String var9 = var1.getName();
            String var8 = var9;
            if (var9 == null) {
               var8 = "";
            }

            AssetData var10 = this.J;
            ne.k.c(var10);
            var3.X(var4, var8, var10.getContentId(), this.K);
         }
      }
   }

   final void N6() {
      AssetData var1 = this.J;
      if (var1 != null) {
         String var4;
         if (var1 != null) {
            var4 = var1.getHasSubscribe();
         } else {
            var4 = null;
         }

         if (!ne.k.a(var4, "1")) {
            n var5 = (n)this.r5();
            String var3 = this.G;
            AssetData var2 = this.J;
            ne.k.c(var2);
            var5.b2(var3, var2.getContentId());
         } else {
            n var7 = (n)this.r5();
            var1 = this.J;
            ne.k.c(var1);
            var7.W1(var1.getSubscribeId());
         }
      }
   }

   private final void O6() {
      this.mBag.clear();
   }

   private final void Q6(Intent var1) {
      if (!super.B) {
         String var5 = var1.getStringExtra("extra_content_id");
         String var4 = "";
         String var3 = var5;
         if (var5 == null) {
            var3 = "";
         }

         this.F = var3;
         var5 = var1.getStringExtra("extra_type");
         var3 = var5;
         if (var5 == null) {
            var3 = "";
         }

         this.G = var3;
         this.H = var1.getIntExtra("extra_column_id", 0);
         var5 = var1.getStringExtra("extra_play_type");
         var3 = var5;
         if (var5 == null) {
            var3 = "";
         }

         this.I = var3;
         this.K = var1.getBooleanExtra("extra_restrict", false);
         this.L = var1.getBooleanExtra("extra_free", false);
         var5 = var1.getStringExtra("extra_umeng_event_key");
         var3 = var5;
         if (var5 == null) {
            var3 = "";
         }

         this.M = var3;
         var5 = var1.getStringExtra("extra_umeng_event_category");
         var3 = var5;
         if (var5 == null) {
            var3 = "";
         }

         this.N = var3;
         var5 = var1.getStringExtra("extra_play_entrance");
         var3 = var5;
         if (var5 == null) {
            var3 = "";
         }

         this.O = var3;
         boolean var2 = var1.getBooleanExtra("extra_voice", false);
         this.Z = var2;
         if (var2) {
            this.g0 = var1.getLongExtra("extra_startTime", -1L);
            this.h0 = var1.getIntExtra("extra_itemPosition", -1);
            var5 = var1.getStringExtra("extra_searchWord");
            var3 = var5;
            if (var5 == null) {
               var3 = "";
            }

            this.i0 = var3;
            String var6 = var1.getStringExtra("extra_title");
            if (var6 == null) {
               var6 = var4;
            }

            this.j0 = var6;
         }
      }

      ((VodDetailLeftPanel)this.s6(R$id.llMeun)).setContentId(this.F);
      if (this.Z) {
         xa.i.a.d(this.i0, this.j0, this.h0, this.O, this.g0);
      }
   }

   private final d R6() {
      return (d)this.n0.getValue();
   }

   private final void T6() {
      VodPlayerWindow var3;
      String var4;
      label11: {
         ((VodDetailRootView)this.s6(R$id.mRlRoot)).setBackgroundDrawable(u2.c.a(this, R$color.color_0b0b0b));
         var3 = (VodPlayerWindow)this.s6(R$id.mPlayerWindow);
         var4 = this.O;
         if (var4 != null) {
            String var2 = var4.toLowerCase();
            ne.k.e(var2, "this as java.lang.String).toLowerCase()");
            var4 = var2;
            if (var2 != null) {
               break label11;
            }
         }

         var4 = "";
      }

      var3.setPlayEntrance(var4);
   }

   private final void U6() {
      if (!((VodDetailLeftPanel)this.s6(R$id.llMeun)).n()) {
         ((VodPlayerWindow)this.s6(R$id.mPlayerWindow)).requestFocus(33);
      }
   }

   private static final void V6(VodDetailsActivity var0, ObservableEmitter var1) {
      ne.k.f(var0, "this$0");
      ne.k.f(var1, "it");
      l2.g var2 = (l2.g)mc.i.e(l2.g.class);
      Album var3;
      if (var2 != null) {
         var3 = var2.g(var0.F, fa.d.a.x0());
      } else {
         var3 = null;
      }

      if (var3 != null) {
         l2.g var4 = (l2.g)mc.i.e(l2.g.class);
         if (var4 != null) {
            var4.b(fa.d.a.x0(), var0.F);
         }
      }
   }

   final void W6() {
      this.V = Observable.create(e -> V6(this, e))
         .subscribeOn(Schedulers.io())
         .observeOn(AndroidSchedulers.mainThread())
         .subscribe(o -> Z6(new VodDetailsActivity$d(this), o));
      this.mBag.add(this.V);
   }

   private final void X6(AssetData var1) {
      List var2;
      if (var1 != null) {
         var2 = var1.getSimpleProgramList();
      } else {
         var2 = null;
      }

      if (rb.a.h(var2)) {
         ((VodDetailBottomScrollView)this.s6(R$id.mScrollView)).u0(this.W, true);
      } else {
         ((VodDetailBottomScrollView)this.s6(R$id.mScrollView)).u0(0, true);
      }

      ((VodPlayerWindow)this.s6(R$id.mPlayerWindow)).p(var1, this.m0);
      this.g7(var1);
   }

   private static final void Y6(VodDetailsActivity var0, ObservableEmitter var1) {
      ne.k.f(var0, "this$0");
      ne.k.f(var1, "it");
      l2.g var3 = (l2.g)mc.i.e(l2.g.class);
      Album var4;
      if (var3 != null) {
         var4 = var3.g(var0.F, fa.d.a.x0());
      } else {
         var4 = null;
      }

      if (var4 != null) {
         ((VodPlayerWindow)var0.s6(R$id.mPlayerWindow)).setHistoryAlbum(var4);
         var0.W = var4.getPostiveplayIndex();
         var0.X = var4.getTotalNum();
         int var2;
         if (!TextUtils.isEmpty(var4.getPlayIndexTitle()) && TextUtils.isDigitsOnly(var4.getPlayIndexTitle())) {
            String var5 = var4.getPlayIndexTitle();
            ne.k.e(var5, "album.playIndexTitle");
            var2 = Integer.parseInt(var5);
         } else {
            var2 = var0.W + 1;
         }

         var0.Y = var2;
      } else {
         var0.W = 0;
         var0.X = 0;
         var0.Y = 1;
      }

      var1.onNext("");
      var1.onComplete();
   }

   private static final void Z6(l var0, Object var1) {
      ne.k.f(var0, "$tmp0");
      var0.f(var1);
   }

   private final void a7(AssetData var1) {
      this.J = var1;
      this.X6(var1);
      ((VodDetailLeftPanel)this.s6(R$id.llMeun)).p(var1, this.G);
      boolean var3 = super.B;
      boolean var2 = false;
      if (!var3) {
         this.m0 = this.getIntent().getBooleanExtra("extra_ts", false);
      }

      if (this.m0 || ne.k.a(var1.getContentType(), "1")) {
         var2 = true;
      }

      this.m0 = var2;
      ((VodDetailMenuPanel)this.s6(R$id.mLayoutButtons)).v(var1, this.G, this.K, this.m0);
      this.h7();
   }

   final void b7(boolean var1) {
      ((VodDetailLeftPanel)this.s6(R$id.llMeun)).setChildFocusable(var1);
      int var2 = R$id.mScrollView;
      ((VodDetailBottomScrollView)this.s6(var2)).setChildFocusable(var1);
      if (var1) {
         int var3 = R$id.mLayoutButtons;
         ((VodDetailMenuPanel)this.s6(var3)).setDescendantFocusability(262144);
         ((VodDetailMenuPanel)this.s6(var3)).setFocusable(true);
         ((VodDetailBottomScrollView)this.s6(var2)).setFocusable(true);
      } else {
         int var4 = R$id.mLayoutButtons;
         ((VodDetailMenuPanel)this.s6(var4)).setDescendantFocusability(393216);
         ((VodDetailMenuPanel)this.s6(var4)).setFocusable(false);
         ((VodDetailBottomScrollView)this.s6(var2)).setFocusable(false);
      }
   }

   private final void c7() {
      int var2 = R$id.mPlayerWindow;
      ((VodPlayerWindow)this.s6(var2)).setOnFocusChangeListener((v, hasFocus) -> d7(this, v, hasFocus));
      int var1 = R$id.llMeun;
      ((VodDetailLeftPanel)this.s6(var1)).setChildClickListener(new VodDetailsActivity$e(this));
      ((VodDetailMenuPanel)this.s6(R$id.mLayoutButtons)).setChildClickListener(new VodDetailsActivity$f(this));
      ((VodPlayerWindow)this.s6(var2)).setFullScreenListener(new VodDetailsActivity$g(this));
      var2 = R$id.mScrollView;
      ((VodDetailBottomScrollView)this.s6(var2)).setStartNewVodAtyListener(new VodDetailsActivity$h(this));
      ((VodDetailBottomScrollView)this.s6(var2)).setSelectSeaonListener(new VodDetailsActivity$i(this));
      ((VodDetailLeftPanel)this.s6(var1)).setGenreOnItemClickListener(new VodDetailsActivity$j(this));
      this.R6().setOnDismissListener(dialog -> e7(this, dialog));
   }

   private static final void d7(VodDetailsActivity var0, View var1, boolean var2) {
      ne.k.f(var0, "this$0");
      int var3 = R$id.mPlayerWindow;
      if (!((VodPlayerWindow)var0.s6(var3)).j()) {
         ((VodPlayerWindow)var0.s6(var3)).setBackgroundResource(R$drawable.sel_player_window);
      }
   }

   private static final void e7(VodDetailsActivity var0, DialogInterface var1) {
      ne.k.f(var0, "this$0");
      var0.k7();
   }

   private final void g7(AssetData var1) {
      ((VodDetailBottomScrollView)this.s6(R$id.mScrollView)).w0(var1, this.G, this.F, new VodDetailsActivity$k(this));
   }

   private final void h7() {
      if (ne.k.a(this.G, "1") && this.m0) {
         ((MarqueTextView)this.s6(R$id.mTvTs)).setVisibility(0);
      }
   }

   final void i7(String var1) {
      if (this.J != null) {
         xa.y.a.c(this.S4(), ActorDetailsActivity.class, null, new VodDetailsActivity$l(var1, this));
      }
   }

   private final void k7() {
      if (i2.a.a.a().b0()) {
         Map var2 = g3.e.a().c();
         Disposable var1 = this.o0;
         if (var1 != null) {
            var1.dispose();
         }

         this.o0 = Observable.create(e -> l7(var2, this, e)).compose(u2.f.b())
            .subscribe(o -> m7(new VodDetailsActivity$m(this), o), t -> n7(VodDetailsActivity$n.a, t));
         this.mBag.add(this.o0);
      }
   }

   private static final void l7(Map var0, VodDetailsActivity var1, ObservableEmitter var2) {
      ne.k.f(var1, "this$0");
      ne.k.f(var2, "it");
      ne.k.e(var0, "taskMap");
      Iterator var4 = var0.entrySet().iterator();

      while (var4.hasNext()) {
         g3.c var5 = (g3.c)((Entry)var4.next()).getValue();
         Serializable var3 = null;
         Progress var6;
         if (var5 != null) {
            var6 = var5.a;
         } else {
            var6 = null;
         }

         if (var6 != null) {
            var3 = var6.extra1;
         }

         if (var3 != null && var3 instanceof DownloadModel) {
            if (ne.k.a(var1.G, "0") && ne.k.a(((DownloadModel)var3).getSeriesContentId(), var1.F)) {
               var2.onNext(Boolean.TRUE);
               var2.onComplete();
               return;
            }

            if (ne.k.a(var1.G, "1") && ne.k.a(((DownloadModel)var3).getContentId(), var1.F)) {
               var2.onNext(Boolean.TRUE);
               var2.onComplete();
               return;
            }
         }
      }

      var2.onNext(Boolean.FALSE);
      var2.onComplete();
   }

   private static final void m7(l var0, Object var1) {
      ne.k.f(var0, "$tmp0");
      var0.f(var1);
   }

   private static final void n7(l var0, Object var1) {
      ne.k.f(var0, "$tmp0");
      var0.f(var1);
   }

   final void o7() {
      int var1 = ((VodPlayerWindow)this.s6(R$id.mPlayerWindow)).getPlayIndex();
      int var2 = R$id.mScrollView;
      if (var1 != ((VodDetailBottomScrollView)this.s6(var2)).getPlayIndex()) {
         VodDetailBottomScrollView var3 = (VodDetailBottomScrollView)this.s6(var2);
         ne.k.e(var3, "mScrollView");
         var3.u0(var1, false);
      }
   }

   @Override
   public void D(String var1) {
      ne.k.f(var1, "errCode");
      p1.h(this, this.getString(R$string.subscribe_failed));
   }

   public final void P6() {
      VodPlayerWindow var1 = (VodPlayerWindow)this.s6(R$id.mPlayerWindow);
      if (var1 != null) {
         var1.a();
      }
   }

   @Override
   public void S1(AddSubscribeData var1) {
      ye.c.d().m(new UpdateSubscribeEvent());
      AssetData var3 = this.J;
      if (var3 != null) {
         int var2;
         if (var1 != null) {
            var2 = var1.getSubscribeId();
         } else {
            var2 = 0;
         }

         var3.setSubscribeId(var2);
      }

      AssetData var5 = this.J;
      if (var5 != null) {
         var5.setHasSubscribe("1");
      }

      ((VodDetailMenuPanel)this.s6(R$id.mLayoutButtons)).setSubscribeState(true);
      int var7 = R$id.mLayoutNotice;
      ((AutoFrameLayout)this.s6(var7)).setVisibility(0);
      ((AutoFrameLayout)this.s6(var7)).postDelayed(this.mNoticeHider, 5000L);
      xa.m1 var4 = xa.m1.a;
      String var8 = xa.m1.c.a.g();
      AssetData var6 = this.J;
      ne.k.c(var6);
      var4.g(var8, var6);
   }

   public n S6() {
      return new v(this, this);
   }

   @Override
   public ca.a s5() {
      return this.S6();
   }

   @Override
   public void a1(String var1) {
      ne.k.f(var1, "errCode");
      if (!ne.k.a("portal100006", var1) && !ne.k.a("portal100008", var1)) {
         this.U5(var1, true, "/getItemData", "vod", this.F, "", "");
      } else {
         p1.h(this.S4(), this.getString(R$string.no_item_data));
         this.mBag.add(Observable.create(e -> V6(this, e)).subscribeOn(Schedulers.io())
            .subscribe(o -> {}, t -> u2.e.e(4, "VodDetailsActivity bare subscribe: " + t)));
      }
   }

   @Override
   public void b0(String var1) {
      ne.k.f(var1, "errCode");
      p1.h(this, this.getString(R$string.rm_subscribe_failed));
   }

   @Override
   public void c() {
      ((LoadingView)this.s6(R$id.mLoadingView)).setVisibility(0);
   }

   @Override
   public void d() {
      ((LoadingView)this.s6(R$id.mLoadingView)).setVisibility(8);
   }

   @Override
   public boolean dispatchKeyEvent(KeyEvent var1) {
      ne.k.f(var1, "event");
      if (var1.isLongPress()) {
         this.k0 = var1.getKeyCode();
      }

      if (var1.getKeyCode() != this.k0 && var1.getAction() == 0) {
         this.k0 = var1.getKeyCode();
         dd.d.c(String.valueOf(var1.getKeyCode()), "start");
      } else if (var1.getAction() == 1) {
         this.k0 = 0;
         dd.d.c(String.valueOf(var1.getKeyCode()), "stop");
      }

      return super.dispatchKeyEvent(var1);
   }

   @Override
   public void e3() {
      ye.c.d().m(new UpdateSubscribeEvent());
      AssetData var1 = this.J;
      if (var1 != null) {
         var1.setHasSubscribe("0");
      }

      ((VodDetailMenuPanel)this.s6(R$id.mLayoutButtons)).setSubscribeState(false);
   }

   public final void f7(boolean var1) {
      VodDetailMenuPanel var2 = (VodDetailMenuPanel)this.s6(R$id.mLayoutButtons);
      if (var2 != null) {
         var2.setShowQuality(var1);
      }
   }

   @Override
   protected void g5() {
      u2.e.e(9, "j");
      Intent var1 = this.getIntent();
      ne.k.e(var1, "intent");
      this.Q6(var1);
      this.T6();
      this.c7();
      this.f7(true);
      ((VodPlayerWindow)this.s6(R$id.mPlayerWindow)).requestFocus();
      AutoDownloadObserver.a var2 = AutoDownloadObserver.a;
      androidx.lifecycle.c var3 = this.f6();
      ne.k.e(var3, "lifecycle");
      var2.c(var3);
      u2.e.e(10, "k");
   }

   @Override
   public void h() {
      this.c();
      za.f.a.r(new VodDetailsActivity$b(this));
   }

   public final void j7() {
      VodPlayerWindow var1 = (VodPlayerWindow)this.s6(R$id.mPlayerWindow);
      if (var1 != null) {
         var1.s();
      }
   }

   @Override
   public void l0(SearchByContentResultData var1) {
      ne.k.f(var1, "result");
      VodDetailBottomScrollView var2 = (VodDetailBottomScrollView)this.s6(R$id.mScrollView);
      List var3 = var1.getAssetList();
      if (!ne.y.j(var3)) {
         var3 = null;
      }

      var2.y0(var3, this.H, this.K);
   }

   @Override
   public void n(List var1) {
      ne.k.f(var1, "favId");
      ye.c.d().m(new UpdateVodFavEvent());
      AssetData var2 = this.J;
      if (var2 != null) {
         var2.setHasFavorite("1");
      }

      ((VodDetailMenuPanel)this.s6(R$id.mLayoutButtons)).setFavoriteState(true);
      if (var1.size() > 0) {
         var2 = this.J;
         if (var2 != null) {
            var2.setFavoriteId(((FavIdDataItem)var1.get(0)).getFavoriteId());
         }
      }

      xa.m1 var6 = xa.m1.a;
      String var4 = xa.m1.c.a.a();
      AssetData var3 = this.J;
      ne.k.c(var3);
      var6.c(var4, var3);
   }

   @Override
   protected void onCreate(Bundle var1) {
      if (var1 != null) {
         var1.remove("android:support:fragments");
      }

      super.onCreate(var1);
   }

   @Override
   protected void onDestroy() {
      this.O6();
      AutoFrameLayout var1 = (AutoFrameLayout)this.s6(R$id.mLayoutNotice);
      if (var1 != null) {
         var1.removeCallbacks(this.mNoticeHider);
      }

      super.onDestroy();
   }

   @m
   public final void onEventAutoPlayNextEpisodeEvent(AutoPlayNextEpisodeEvent var1) {
      ne.k.f(var1, "event");
      this.o7();
   }

   @m
   public final void onEventFinish(FinishVodDetailEvent var1) {
      ne.k.f(var1, "event");
      ((VodPlayerWindow)this.s6(R$id.mPlayerWindow)).s();
      this.finish();
   }

   @m
   public final void onEventSubtitleSelect(SubtitleSelectEvent var1) {
      ne.k.f(var1, "event");
   }

   @Override
   public boolean onKeyDown(int var1, KeyEvent var2) {
      StringBuilder var6 = new StringBuilder();
      var6.append('e');
      var6.append(var1);
      u2.e.e(4, var6.toString());
      boolean var5 = true;
      boolean var4 = false;
      boolean var3 = var2 != null && var2.getAction() == 0;

      if (var3) {
         label45: {
            if (var1 != 4) {
               if (var1 != 19) {
                  if (var1 == 20
                     && ((VodDetailMenuPanel)this.s6(R$id.mLayoutButtons)).getFocusedChild() != null
                     && ((VodDetailBottomScrollView)this.s6(R$id.mScrollView)).p0()) {
                     var4 = var5;
                     break label45;
                  }
               } else {
                  Boolean var8 = ((VodDetailBottomScrollView)this.s6(R$id.mScrollView)).o0();
                  if (var8 != null) {
                     var4 = var5;
                     if (!var8) {
                        ((VodDetailMenuPanel)this.s6(R$id.mLayoutButtons)).u(33);
                        var4 = var5;
                     }
                     break label45;
                  }

                  int var7 = R$id.mLayoutButtons;
                  if (((VodDetailMenuPanel)this.s6(var7)).getFocusedChild() != null) {
                     if (((VodDetailMenuPanel)this.s6(var7)).s()) {
                        this.U6();
                        var4 = var5;
                        break label45;
                     }

                     ((VodPlayerWindow)this.s6(R$id.mPlayerWindow)).requestFocus(33);
                  }
               }
            } else if (!((VodPlayerWindow)this.s6(R$id.mPlayerWindow)).j()) {
               this.j7();
               this.K6();
               this.finish();
               var4 = var5;
               break label45;
            }

            var4 = false;
         }

         if (!var4 && this.J != null) {
            var4 = ((VodPlayerWindow)this.s6(R$id.mPlayerWindow)).k(var1, var2);
         }
      }

      return var4;
   }

   @Override
   protected void onResume() {
      super.onResume();
      this.k7();
   }

   @Override
   public void p(FavoriteList var1) {
      ye.c.d().m(new UpdateVodFavEvent());
      AssetData var2 = this.J;
      if (var2 != null) {
         var2.setHasFavorite("0");
      }

      ((VodDetailMenuPanel)this.s6(R$id.mLayoutButtons)).setFavoriteState(false);
   }

   @Override
   public void s(String var1) {
      ne.k.f(var1, "errCode");
      if (ne.k.a(var1, "portal100061")) {
         StringBuilder var2 = new StringBuilder();
         var2.append(this.getString(com.module.R$string.error_code_user_type));
         var2.append("11");
         var2.append(this.getString(com.module.R$string.user_ef11));
         p1.i(this, var2.toString());
      } else {
         p1.h(this, this.getString(R$string.favorite_failed));
      }
   }

   @Override
   public void s3(AssetData var1) {
      ne.k.f(var1, "assetData");
      u2.e.e(11, "l");
      this.a7(var1);
      ((VodDetailLeftPanel)this.s6(R$id.llMeun)).setNewSelect(var1);
      this.R6().m(var1, this.G);
      u2.e.e(12, "m");
   }

   public View s6(int var1) {
      Map var4 = this.p0;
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
   public void setContentView(int var1) {
      u2.e.e(8, "i");
      super.setContentView(var1);
   }

   @m(threadMode = ThreadMode.MAIN)
   public final void stopWhenPlayVoiceLive(StopWhenPlayVoiceLiveEvent var1) {
      ne.k.f(var1, "event");
      ((VodPlayerWindow)this.s6(R$id.mPlayerWindow)).s();
   }

   @Override
   public void t5(AwakenVoiceAssistEvent var1) {
      ne.k.f(var1, "event");
      if (var1.getCommad() == 1) {
         ((VodPlayerWindow)this.s6(R$id.mPlayerWindow)).c(var1);
      }
   }

   @Override
   public void u(String var1) {
      ne.k.f(var1, "errCode");
      p1.h(this, this.getString(R$string.rm_favorite_failed));
   }

   @Override
   public void u1(String var1) {
      ne.k.f(var1, "errCode");
      ((VodDetailBottomScrollView)this.s6(R$id.mScrollView)).y0(null, this.H, this.K);
   }

   @Override
   protected int z5() {
      return R$layout.activity_voddetails;
   }
}
