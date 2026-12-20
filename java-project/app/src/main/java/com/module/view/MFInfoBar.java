package com.module.view;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.FrameLayout.LayoutParams;
import androidx.fragment.app.o;
import cc.m0;
import com.adimage.view.PauseAdView;
import com.advertlib.bean.AdInfo;
import com.module.R$drawable;
import com.module.R$id;
import com.module.R$layout;
import com.module.R$mipmap;
import com.module.R$string;
import com.module.bean.VodQualityBean;
import com.module.playsetting.view.PlaySettingView;
import com.module.playsetting.view.PlaySettingView.b;
import com.module.previewseekbar.PreviewSeekBar;
import com.module.ui.activity.WebActivity;
import com.module.ui.activity.WebActivity.a;
import com.module.view.net.NetSpeedTextView;
import com.request.result.AssetData;
import com.request.result.PosterList;
import com.request.result.SimpleProgramList;
import com.request.result.UserInfo;
import com.youth.banner.Banner;
import com.youth.banner.Transformer;
import com.zhy.autolayout.AutoFrameLayout;
import com.zhy.autolayout.AutoLinearLayout;
import com.zhy.autolayout.AutoRelativeLayout;
import db.a0;
import db.c0;
import db.d0;
import db.e0;
import db.f0;
import db.g0;
import db.h0;
import db.i0;
import db.j0;
import db.k0;
import db.l0;
import db.r;
import db.s;
import db.t;
import db.u;
import db.v;
import db.w;
import db.x;
import db.y;
import db.z;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import k2.l;
import p0.m;
import p0.q;
import xa.b0;
import xa.m1;
import xa.o0;

public final class MFInfoBar extends AutoFrameLayout {
   private final CompositeDisposable A = new CompositeDisposable();
   private Disposable currentSubscription;
   private String B;
   private ArrayList C;
   private Banner D;
   private boolean E;
   private AnimatorSet F;
   private final com.module.view.b G;
   public Map H;
   private final String a;
   private final int b;
   private boolean c;
   private String d;
   private boolean e;
   private Boolean f;
   private PlaySettingView.b g;
   private MFInfoBar$b h;
   private Integer i;
   private CharSequence j;
   private List k;
   private final be.h l;
   private Boolean m;
   private int n;
   private List o;
   private int p;
   private ObjectAnimator q;
   private final long r;
   private AssetData s;
   private int t;
   private int u;
   private boolean v;
   private MFInfoBar$c w;
   private AdInfo x;
   private PauseAdView y;
   private boolean z;
   private static xa.o0.a stageEnum;

   static final PauseAdView B(MFInfoBar var0) {
      return var0.y;
   }

   static final MFInfoBar$c D(MFInfoBar var0) {
      return var0.w;
   }

   static final void F(MFInfoBar var0, boolean var1) {
      var0.z = var1;
   }

   static final void G(MFInfoBar var0, String var1) {
      var0.F0(var1);
   }

   static final void H(MFInfoBar var0) {
      var0.I0();
   }

   static final void I(MFInfoBar var0) {
      var0.K0();
   }

   public MFInfoBar(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.H = new LinkedHashMap();
      this.a = MFInfoBar.class.getSimpleName();
      this.b = 10001;
      this.l = be.i.b(new com.module.view.c(this));
      if (this.isInEditMode()) {
         LayoutInflater.from(this.getContext()).inflate(R$layout.layout_mf_infobar, this, true);
         this.c = true;
         this.c0();
         this.Y();
         this.J();
      } else {
         new k.a(this.getContext()).a(R$layout.layout_mf_infobar, this, (view, i, group) -> A(this, view, i, group));
      }

      this.r = 10000L;
      this.B = "";
      this.C = new ArrayList();
      Looper var3 = Looper.myLooper();
      com.module.view.b var4;
      if (var3 != null) {
         var4 = new com.module.view.b(var3, this);
      } else {
         var4 = null;
      }

      this.G = var4;
   }

   private static final void A(MFInfoBar var0, View var1, int var2, ViewGroup var3) {
      ne.k.f(var0, "this$0");
      ne.k.f(var1, "view");
      var3 = (ViewGroup)var1;
      int var4 = var3.getChildCount();

      for (int var16 = 0; var16 < var4; var16++) {
         var1 = var3.getChildAt(0);
         var3.removeViewAt(0);
         var0.addView(var1);
      }

      var0.c = true;
      var0.c0();
      var0.Y();
      var0.J();
      String var6 = var0.d;
      if (var6 != null) {
         var0.setLocalMode(var6);
         var0.d = null;
      }

      AssetData var7 = var0.s;
      if (var7 != null) {
         var0.u0(var7, var0.t, var0.B, false);
      }

      if (ne.k.a(var0.f, Boolean.TRUE)) {
         var0.A0();
      }

      PlaySettingView.b var8 = var0.g;
      if (var8 != null) {
         var0.setSettingFunctionListener(var8);
      }

      MFInfoBar$b var9 = var0.h;
      if (var9 != null) {
         var0.setOnPlayMenuCallback(var9);
      }

      Integer var10 = var0.i;
      if (var10 != null) {
         var0.setTotalTime(var10.intValue());
      }

      CharSequence var11 = var0.j;
      if (var11 != null) {
         var0.setPlayNotice(var11);
      }

      List var12 = var0.k;
      if (var12 != null) {
         Iterator var13 = var12.iterator();

         while (var13.hasNext()) {
            var0.setStatus(((Number)var13.next()).intValue());
         }
      }

      Boolean var14 = var0.m;
      if (var14 != null) {
         var0.setPlayerData(var14);
      }

      if (rb.a.h(var0.o)) {
         List var15 = var0.o;
         if (var15 != null) {
            var0.setQualityData(var15);
         }

         var0.setQualitySelection(var0.n);
      }
   }

   private static final void B0(MFInfoBar var0) {
      ne.k.f(var0, "this$0");
      var0.z0();
   }

   private final void C0() {
      int var1 = R$id.mTvPlayStatus;
      ((TextView)this.z(var1)).setVisibility(8);
      ((TextView)this.z(var1)).setText("");
      ((ImageView)this.z(R$id.mIvLoading)).setVisibility(0);
      ((NetSpeedTextView)this.z(R$id.mTvLoadingSpeed)).setVisibility(0);
      this.L0();
   }

   private final void D0(AdInfo var1) {
      m var3 = p0.m.a;
      Context var4 = this.getContext();
      ne.k.e(var4, "context");
      PauseAdView var2 = this.y;
      ImageView var5;
      if (var2 != null) {
         var5 = var2.getAdView();
      } else {
         var5 = null;
      }

      ne.k.c(var5);
      var3.j0(var4, var5, n0.a.a.e(), var1, null, new MFInfoBar$k(this, var1), Integer.MIN_VALUE, false, 0);
      var2 = this.y;
      if (var2 != null) {
         var2.setOnClickListener((view) -> E0(var1, this, view));
      }
   }

   private static final void E0(AdInfo var0, MFInfoBar var1, View var2) {
      ne.k.f(var0, "$adInfo");
      ne.k.f(var1, "this$0");
      String var3 = var0.getAction();
      String var7 = var3;
      if (var3 == null) {
         var7 = "";
      }

      if (ue.k.t(var7, "toInviteFriends", false)) {
         m1.a.q("3");
         WebActivity.a var4 = WebActivity.H;
         Context var6 = var1.getContext();
         ne.k.e(var6, "context");
         var4.a(var6, var7);
      } else {
         String var8 = v0.b.a(var0);
         Context var10 = var1.getContext();
         ne.k.e(var10, "context");
         if (b0.d(var8, var10)) {
            q var9 = p0.q.a;
            Context var5 = var1.getContext();
            ne.k.e(var5, "context");
            var9.h(var5, m0.a.w(), n0.a.a.e(), var0);
         }
      }
   }

   private final void F0(String var1) {
      MFInfoBar$l var2 = new MFInfoBar$l(this);
      this.A.add(Observable.fromCallable(() -> G0(var1)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((obj) -> H0(var2, obj)));
   }

   private static final Bitmap G0(String var0) {
      ne.k.f(var0, "$jumpUrl");
      return k2.l.a(var0, zd.b.j(166));
   }

   private static final void H0(me.l var0, Object var1) {
      ne.k.f(var0, "$tmp0");
      var0.f(var1);
   }

   private final void I0() {
      com.module.view.b var1 = this.G;
      if (var1 != null) {
         var1.removeMessages(this.b);
      }

      db.l var3 = new db.l();
      ImageView var2 = (ImageView)this.z(R$id.mIvArrowDown);
      ne.k.e(var2, "mIvArrowDown");
      var3.ea(var2);
      var3.ca(db.l.b.c);
      var3.aa(R$layout.layout_guide_vod_infobar_down);
      String var4 = this.getContext().getString(R$string.dialog_guide_vod_player_options);
      ne.k.e(var4, "context.getString(R.stri…guide_vod_player_options)");
      var3.Z9(var4);
      String var5 = this.getContext().getString(R$string.dialog_guide_next);
      ne.k.e(var5, "context.getString(R.string.dialog_guide_next)");
      var3.Y9(var5);
      var3.ba(zd.b.j(-45), zd.b.g(20));
      var3.da(new MFInfoBar$m(this));
      Context var6 = this.getContext();
      ne.k.d(var6, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
      o var7 = ((androidx.fragment.app.e)var6).d4();
      ne.k.e(var7, "context as FragmentActiv…y).supportFragmentManager");
      var3.E9(var7, "GuideDialog");
      db.l.P0.d(db.l.c.f, true);
   }

   private final void J() {
      ab.d var1 = ab.d.a;
      NetSpeedTextView var2 = (NetSpeedTextView)this.z(R$id.mTvNetSpeed);
      ne.k.e(var2, "mTvNetSpeed");
      var1.e(var2);
      var2 = (NetSpeedTextView)this.z(R$id.mTvLoadingSpeed);
      ne.k.e(var2, "mTvLoadingSpeed");
      var1.e(var2);
   }

   private final void K() {
      AnimatorSet var3 = this.F;
      boolean var2 = false;
      boolean var1 = var2;
      if (var3 != null) {
         var1 = var2;
         if (var3.isRunning()) {
            var1 = true;
         }
      }

      if (var1) {
         var3 = this.F;
         if (var3 != null) {
            var3.cancel();
         }
      }
   }

   private final void K0() {
      this.s0();
      int var1 = R$id.mSeekBar;
      ((ThumbnailSeekBar)this.z(var1)).requestFocus();
      if (!this.x0()) {
         ((ThumbnailSeekBar)this.z(var1)).h();
      }
   }

   private final void L() {
      ObjectAnimator var1 = this.q;
      if (var1 != null) {
         ne.k.c(var1);
         if (var1.isRunning()) {
            var1 = this.q;
            ne.k.c(var1);
            var1.cancel();
         }

         this.q = null;
      }
   }

   private final void L0() {
      if (this.q == null) {
         ObjectAnimator var1 = ObjectAnimator.ofFloat((ImageView)this.z(R$id.mIvLoading), "rotation", new float[]{0.0F, 360.0F});
         var1.setDuration(1500L);
         var1.setRepeatCount(-1);
         var1.setRepeatMode(1);
         var1.setInterpolator(new LinearInterpolator());
         this.q = var1;
      }

      ObjectAnimator var2 = this.q;
      ne.k.c(var2);
      if (!var2.isRunning()) {
         var2 = this.q;
         ne.k.c(var2);
         var2.start();
      }
   }

   private final void O() {
      if (this.y == null) {
         Context var1 = this.getContext();
         ne.k.e(var1, "context");
         PauseAdView var2 = new PauseAdView(var1, null, 0);
         this.y = var2;
         var2.c();
         PauseAdView var3 = this.y;
         if (var3 != null) {
            var3.setFocusable(false);
         }

         PauseAdView var4 = this.y;
         if (var4 != null) {
            var4.setVisibility(8);
         }

         LayoutParams var5 = new LayoutParams(zd.b.j(700), zd.b.j(600));
         var5.gravity = 17;
         this.addView(this.y, 0, var5);
      }
   }

   private final void Q(AssetData var1, int var2) {
      if (this.currentSubscription != null) {
         this.A.remove(this.currentSubscription);
         this.currentSubscription.dispose();
      }

      this.C.clear();
      MFInfoBar$d var4 = new MFInfoBar$d(this);
      this.currentSubscription = Observable.create((emitter) -> R(this, var1, var2, emitter))
         .subscribeOn(Schedulers.computation())
         .subscribe((obj) -> S(var4, obj), (obj) -> T(MFInfoBar$e.a, obj));
      this.A.add(this.currentSubscription);
   }

   private static final void R(MFInfoBar var0, AssetData var1, int var2, ObservableEmitter var3) {
      ne.k.f(var0, "this$0");
      ne.k.f(var1, "$assetData");
      ne.k.f(var3, "it");
      if (ne.k.a(var0.B, "0")) {
         List var4 = var1.getSimpleProgramList();
         if (var4 != null) {
            SimpleProgramList var13 = (SimpleProgramList)var4.get(var2);
            if (var13 != null) {
               var4 = var13.getPosterList();
               if (var4 != null) {
                  for (PosterList var5 : (List<PosterList>) var4) {
                     if (ne.k.a(var5.getFileType(), stageEnum.j.b())) {
                        boolean var10;
                        if (var5.getFileUrl().length() > 0) {
                           var10 = true;
                        } else {
                           var10 = false;
                        }

                        if (var10) {
                           var0.C.add(var5.getFileUrl());
                        }
                     }
                  }
               }
            }
         }

         if (var0.C.isEmpty()) {
            List var6 = var1.getPosterList();
            if (var6 != null) {
               for (PosterList var16 : (List<PosterList>) var6) {
                  if (ne.k.a(var16.getFileType(), stageEnum.j.b())) {
                     boolean var11;
                     if (var16.getFileUrl().length() > 0) {
                        var11 = true;
                     } else {
                        var11 = false;
                     }

                     if (var11) {
                        var0.C.add(var16.getFileUrl());
                     }
                  }
               }
            }
         }
      } else {
         List var8 = var1.getPosterList();
         if (var8 != null) {
            for (PosterList var9 : (List<PosterList>) var8) {
               if (ne.k.a(var9.getFileType(), stageEnum.j.b())) {
                  boolean var12;
                  if (var9.getFileUrl().length() > 0) {
                     var12 = true;
                  } else {
                     var12 = false;
                  }

                  if (var12) {
                     var0.C.add(var9.getFileUrl());
                  }
               }
            }
         }
      }

      var3.onNext(0);
   }

   private static final void S(me.l var0, Object var1) {
      ne.k.f(var0, "$tmp0");
      var0.f(var1);
   }

   private static final void T(me.l var0, Object var1) {
      ne.k.f(var0, "$tmp0");
      var0.f(var1);
   }

   private final void Y() {
      MFInfoBar$g var1 = new MFInfoBar$g(this);
      this.A.add(Observable.just("thumbnail_not_support_time").map((obj) -> Z(MFInfoBar$f.a, obj)).compose(u2.f.b()).subscribe((obj) -> a0(var1, obj), (obj) -> b0(MFInfoBar$h.a, obj)));
      this.t0();
   }

   private static final Boolean Z(me.l var0, Object var1) {
      ne.k.f(var0, "$tmp0");
      return (Boolean)var0.f(var1);
   }

   private static final void a0(me.l var0, Object var1) {
      ne.k.f(var0, "$tmp0");
      var0.f(var1);
   }

   private static final void b0(me.l var0, Object var1) {
      ne.k.f(var0, "$tmp0");
      var0.f(var1);
   }

   private final void c0() {
      ((ThumbnailSeekBar)this.z(R$id.mSeekBar)).b(new MFInfoBar$i(this));
      this.M();
      ((PlaySettingView)this.z(R$id.mPlaySettingView)).setPageType(1);
      ((AutoLinearLayout)this.z(R$id.mAllKeyExit)).setOnTouchListener((view, ev) -> d0(this, view, ev));
      ((AutoLinearLayout)this.z(R$id.mAllKeyOk)).setOnTouchListener((view, ev) -> e0(this, view, ev));
      ((AutoLinearLayout)this.z(R$id.mAllKeyLeft)).setOnTouchListener((view, ev) -> f0(this, view, ev));
      ((AutoLinearLayout)this.z(R$id.mAllKeyRight)).setOnTouchListener((view, ev) -> g0(this, view, ev));
      ((AutoLinearLayout)this.z(R$id.mAllKeyInfo)).setOnTouchListener((view, ev) -> h0(this, view, ev));
      ((AutoRelativeLayout)this.z(R$id.mRlInfoBar)).setOnTouchListener((view, ev) -> i0(this, view, ev));
      ((ImageView)this.z(R$id.mIvArrowDown)).setOnTouchListener((view, ev) -> j0(this, view, ev));
   }

   private static final boolean d0(MFInfoBar var0, View var1, MotionEvent var2) {
      ne.k.f(var0, "this$0");
      if (var2.getAction() == 1) {
         var0.U();
      }

      return true;
   }

   private static final boolean e0(MFInfoBar var0, View var1, MotionEvent var2) {
      ne.k.f(var0, "this$0");
      if (var2.getAction() == 1) {
         MFInfoBar$b var3 = var0.h;
         if (var3 != null) {
            var3.G3();
         }
      }

      return true;
   }

   private static final boolean f0(MFInfoBar var0, View var1, MotionEvent var2) {
      ne.k.f(var0, "this$0");
      if (var2.getAction() == 1) {
         KeyEvent var7 = var0.n0(0, 21);
         int var4 = R$id.mSeekBar;
         ThumbnailSeekBar var5 = (ThumbnailSeekBar)var0.z(var4);
         int var3 = R$id.mPreviewSeekBar;
         ((PreviewSeekBar)var5.d(var3)).onKeyDown(21, var7);
         KeyEvent var6 = var0.n0(1, 21);
         ((PreviewSeekBar)((ThumbnailSeekBar)var0.z(var4)).d(var3)).onKeyUp(21, var6);
      }

      return true;
   }

   private static final boolean g0(MFInfoBar var0, View var1, MotionEvent var2) {
      ne.k.f(var0, "this$0");
      if (var2.getAction() == 1) {
         KeyEvent var7 = var0.n0(0, 22);
         int var4 = R$id.mSeekBar;
         ThumbnailSeekBar var5 = (ThumbnailSeekBar)var0.z(var4);
         int var3 = R$id.mPreviewSeekBar;
         ((PreviewSeekBar)var5.d(var3)).onKeyDown(22, var7);
         KeyEvent var6 = var0.n0(1, 22);
         ((PreviewSeekBar)((ThumbnailSeekBar)var0.z(var4)).d(var3)).onKeyUp(22, var6);
      }

      return true;
   }

   private final pa.d getMPlayItem() {
      return (pa.d)this.l.getValue();
   }

   private static final boolean h0(MFInfoBar var0, View var1, MotionEvent var2) {
      ne.k.f(var0, "this$0");
      if (var2.getAction() == 1) {
         var0.U();
      }

      return true;
   }

   private static final boolean i0(MFInfoBar var0, View var1, MotionEvent var2) {
      ne.k.f(var0, "this$0");
      if (var2.getAction() == 1) {
         var0.U();
         var0.setSettingVisibility(false);
      }

      return true;
   }

   private static final boolean j0(MFInfoBar var0, View var1, MotionEvent var2) {
      ne.k.f(var0, "this$0");
      if (var2.getAction() == 1) {
         var0.setSettingVisibility(true);
      }

      return true;
   }

   private final KeyEvent n0(int var1, int var2) {
      long var3 = System.currentTimeMillis();
      return new KeyEvent(var3, var3, var1, var2, 0);
   }

   private final AdInfo o0() {
      String var3;
      Context var4;
      String var5;
      m var6;
      m0 var7;
      String var8;
      label57: {
         var6 = p0.m.a;
         var4 = this.getContext();
         ne.k.e(var4, "context");
         var5 = n0.a.a.e();
         var7 = m0.a;
         UserInfo var1 = var7.v();
         var3 = "1";
         if (var1 != null) {
            String var2 = var1.getUserIdentity();
            var8 = var2;
            if (var2 != null) {
               break label57;
            }
         }

         var8 = "1";
      }

      UserInfo var18 = var7.v();
      String var11 = var3;
      if (var18 != null) {
         var11 = var18.getHasPay();
         if (var11 == null) {
            var11 = var3;
         }
      }

      List var12 = var6.H(var4, var5, "picture", var8, false, var11);
      if (rb.a.h(var12)) {
         ArrayList var9 = new ArrayList();
         var3 = (String)j2.a.a.a(y9.d.d.a(), k2.g.a.l(), "");
         if (ne.k.a(var3, "2")) {
            ne.k.c(var12);

            for (AdInfo var17 : (List<AdInfo>) var12) {
               if (ne.k.a("no", var17.is_dealer()) || ne.k.a("default", var17.is_dealer())) {
                  var9.add(var17);
               }
            }
         } else if (ne.k.a(var3, "0")) {
            ne.k.c(var12);

            for (AdInfo var16 : (List<AdInfo>) var12) {
               if (ne.k.a("yes", var16.is_dealer()) || ne.k.a("default", var16.is_dealer())) {
                  var9.add(var16);
               }
            }
         }

         if (var9.isEmpty() ^ true) {
            AdInfo var10 = (AdInfo)var9.get(new Random().nextInt(var9.size()));
            p0.m.a.V(var10);
            return var10;
         }
      }

      return null;
   }

   private final void q0() {
      if (this.c) {
         ab.d var1 = ab.d.a;
         NetSpeedTextView var2 = (NetSpeedTextView)this.z(R$id.mTvNetSpeed);
         ne.k.e(var2, "mTvNetSpeed");
         var1.n(var2);
         var2 = (NetSpeedTextView)this.z(R$id.mTvLoadingSpeed);
         ne.k.e(var2, "mTvLoadingSpeed");
         var1.n(var2);
      }
   }

   private final void r0() {
      this.K();
      int var1 = R$id.mIvArrowDown;
      ObjectAnimator var4 = ObjectAnimator.ofFloat((ImageView)this.z(var1), "translationY", new float[]{-10.0F, 0.0F});
      ObjectAnimator var2 = ObjectAnimator.ofFloat((ImageView)this.z(var1), "alpha", new float[]{1.0F, 0.5F});
      var4.setRepeatCount(-1);
      var4.setRepeatMode(1);
      var4.setRepeatCount(-1);
      var4.setRepeatMode(1);
      AnimatorSet var3 = new AnimatorSet();
      this.F = var3;
      var3.playTogether(new Animator[]{var4, var2});
      AnimatorSet var5 = this.F;
      if (var5 != null) {
         var5.setDuration(1200L);
      }

      AnimatorSet var6 = this.F;
      if (var6 != null) {
         var6.start();
      }
   }

   private final void setSelectionData(ArrayList<SimpleProgramList> var1) {
      pa.g var2 = new pa.g();
      var2.b(var1);
      ((PlaySettingView)this.z(R$id.mPlaySettingView)).m(var2, 0);
   }

   private static final void setSettingFocus$lambda$25(MFInfoBar var0) {
      ne.k.f(var0, "this$0");
      ((PlaySettingView)var0.z(R$id.mPlaySettingView)).requestFocus();
   }

   private static final void setSettingVisibility$lambda$24(MFInfoBar var0) {
      ne.k.f(var0, "this$0");
      ((PlaySettingView)var0.z(R$id.mPlaySettingView)).requestFocus();
   }

   private static final void setStatus$lambda$26(MFInfoBar var0) {
      ne.k.f(var0, "this$0");
      ((TextView)var0.z(R$id.mTvSwitchPlayerStatus)).setVisibility(8);
   }

   private final void t0() {
      pa.c var1 = new pa.c();
      String var2 = this.getContext().getString(R$string.vod_menu_audio_settings);
      ne.k.e(var2, "context.getString(R.stri….vod_menu_audio_settings)");
      var1.b(ce.j.c(var2));
      ((PlaySettingView)this.z(R$id.mPlaySettingView)).m(var1, 2);
   }

   private final void y0(boolean var1) {
      com.module.view.b var2 = this.G;
      if (var2 != null) {
         var2.removeMessages(this.b);
      }

      db.l var4 = new db.l();
      ImageView var3 = (ImageView)this.z(R$id.mIvArrowDown);
      ne.k.e(var3, "mIvArrowDown");
      var4.ea(var3);
      var4.ca(db.l.b.c);
      var4.aa(R$layout.layout_guide_vod_infobar_down);
      var4.ba(zd.b.j(-45), zd.b.g(20));
      var4.da(new MFInfoBar$j(var1, this));
      if (var1) {
         String var5 = this.getContext().getString(R$string.dialog_guide_vod_more_function_new);
         ne.k.e(var5, "context.getString(R.stri…de_vod_more_function_new)");
         var4.Z9(var5);
         String var6 = this.getContext().getString(R$string.dialog_guide_next);
         ne.k.e(var6, "context.getString(R.string.dialog_guide_next)");
         var4.Y9(var6);
      }

      Context var7 = this.getContext();
      ne.k.d(var7, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
      o var8 = ((androidx.fragment.app.e)var7).d4();
      ne.k.e(var8, "context as FragmentActiv…y).supportFragmentManager");
      var4.E9(var8, "GuideDialog");
      db.l.P0.d(db.l.c.e, true);
   }

   private final void z0() {
      if (!this.E) {
         db.l.c var1 = db.l.c.f;
         db.l.a var2 = db.l.P0;
         if (!var2.b(var1)) {
            if (this.l0()) {
               this.y0(true);
            }
         } else if (!var2.b(db.l.c.k) && this.l0()) {
            this.K0();
         }
      }
   }

   public final void A0() {
      if (!this.c) {
         this.f = Boolean.TRUE;
      } else if (this.e) {
         int var1 = R$id.mRlInfoBar;
         ((AutoRelativeLayout)this.z(var1)).setVisibility(0);
         ((AutoLinearLayout)this.z(R$id.mLlNetStatus)).setVisibility(0);
         ((ThumbnailSeekBar)this.z(R$id.mSeekBar)).requestFocus();
         AutoRelativeLayout var2 = (AutoRelativeLayout)this.z(var1);
         if (var2 != null) {
            var2.post(() -> B0(this));
         }

         this.r0();
         this.s0();
      }
   }

   public final void J0() {
      if (this.C.size() > 0) {
         this.X();
         Banner var3 = new Banner(this.getContext());
         this.D = var3;
         ne.k.c(var3);
         var3 = var3.setImages(this.C).setBannerAnimation(Transformer.Accordion).setBannerStyle(0).setImageLoader(new MFInfoBar$a()).setDelayTime(3000);
         int var1 = this.C.size();
         boolean var2 = true;
         if (var1 == 1) {
            var2 = false;
         }

         var3.isAutoPlay(var2).start();
         var3 = this.D;
         ne.k.c(var3);
         var3.setFocusable(false);
         this.addView(this.D, 0);
      }
   }

   public final void M() {
   }

   public final void M0(int var1, boolean var2) {
      if (var2) {
         this.X();
      }

      this.t = var1;
      if (this.c) {
         int var3 = R$id.mSeekBar;
         ((ThumbnailSeekBar)this.z(var3)).setProgress(0L);
         ((ThumbnailSeekBar)this.z(var3)).setMax(0L);
         AssetData var5 = this.s;
         if (var5 != null) {
            this.Q(var5, var1);
            List var6 = var5.getSimpleProgramList();
            byte var4 = 0;
            if (var6 != null) {
               var3 = var6.size();
            } else {
               var3 = 0;
            }

            String var9;
            label27: {
               if (var3 > 1) {
                  var6 = var5.getSimpleProgramList();
                  var3 = var4;
                  if (var6 != null) {
                     var3 = var6.size();
                  }

                  if (var1 < var3) {
                     StringBuilder var12 = new StringBuilder();
                     var12.append(k2.h.c(var5.getName(), var5.getAlias()));
                     var12.append(' ');
                     List var10 = var5.getSimpleProgramList();
                     ne.k.c(var10);
                     var12.append(((SimpleProgramList)var10.get(var1)).getSeriesNumber());
                     var9 = var12.toString();
                     break label27;
                  }
               }

               var9 = k2.h.c(var5.getName(), var5.getAlias());
            }

            ((TextView)this.z(R$id.mTvName)).setText(var9);
         }

         ((PlaySettingView)this.z(R$id.mPlaySettingView)).setPlaySelection(var1);
      }
   }

   public final void N() {
      PauseAdView var1 = this.y;
      if (var1 != null) {
         var1.performClick();
      }
   }

   public final void O0(long var1, long var3) {
      if (this.c) {
         int var5 = this.u;
         if (var5 != 7 && var5 != 6 && var1 >= 0L) {
            ((ThumbnailSeekBar)this.z(R$id.mSeekBar)).setProgress(var1);
         }

         var5 = R$id.mSeekBar;
         if (((ThumbnailSeekBar)this.z(var5)).getMax() == 0) {
            ((ThumbnailSeekBar)this.z(var5)).setMax(var3);
         }
      }
   }

   public final void P(boolean var1) {
      this.e = var1;
      if (this.c) {
         if (this.u == 2) {
            this.setAdVisible(var1);
         }

         if (!var1) {
            int var2 = R$id.mTvSwitchPlayerStatus;
            if (((TextView)this.z(var2)).getVisibility() == 0) {
               ((TextView)this.z(var2)).setVisibility(8);
            }
         }
      }
   }

   public final void U() {
      if (!this.c) {
         this.f = Boolean.FALSE;
      } else {
         int var1 = R$id.mSeekBar;
         ((ThumbnailSeekBar)this.z(var1)).e();
         ((AutoRelativeLayout)this.z(R$id.mRlInfoBar)).setVisibility(8);
         ((AutoLinearLayout)this.z(R$id.mLlNetStatus)).setVisibility(8);
         ((ThumbnailSeekBar)this.z(var1)).clearFocus();
         this.K();
         com.module.view.b var2 = this.G;
         if (var2 != null) {
            var2.removeMessages(this.b);
         }
      }
   }

   public final void V() {
      if (this.c) {
         int var1 = R$id.mTvPlayStatus;
         ((TextView)this.z(var1)).setVisibility(8);
         ((TextView)this.z(var1)).setText("");
         ((ImageView)this.z(R$id.mIvLoading)).setVisibility(8);
         ((NetSpeedTextView)this.z(R$id.mTvLoadingSpeed)).setVisibility(8);
         this.L();
      }
   }

   public final void W() {
      if (this.c) {
         if (this.x != null) {
            m1.a.a(((xa.m1.a) null).a.b(), this.getProgramTitle());
         }

         PauseAdView var2 = this.y;
         if (var2 != null) {
            var2.setVisibility(8);
         }

         var2 = this.y;
         if (var2 != null && var2.getParent() != null) {
            this.removeView(this.y);
         }

         this.y = null;
         this.x = null;
         int var1 = R$id.mIvPlayStatus;
         ((ImageView)this.z(var1)).setTranslationX(0.0F);
         ((ImageView)this.z(var1)).setTranslationY(0.0F);
      }
   }

   public final void X() {
      Banner var1 = this.D;
      if (var1 != null) {
         this.removeView(var1);
      }
   }

   public final String getProgramTitle() {
      TextView var1 = (TextView)this.z(R$id.mTvName);
      if (var1 != null) {
         CharSequence var3 = var1.getText();
         if (var3 != null) {
            String var2 = var3.toString();
            String var4 = var2;
            if (var2 != null) {
               return var4;
            }
         }
      }

      return "";
   }

   public final int getState() {
      if (!this.c) {
         List var1 = this.k;
         if (var1 != null) {
            ne.k.c(var1);
            if (var1.size() > 0) {
               var1 = this.k;
               Integer var3;
               if (var1 != null) {
                  ne.k.c(var1);
                  var3 = (Integer)var1.get(var1.size() - 1);
               } else {
                  var3 = null;
               }

               ne.k.c(var3);
               return var3;
            }
         }
      }

      return this.u;
   }

   public final boolean k0() {
      PauseAdView var3 = this.y;
      boolean var2 = false;
      boolean var1 = var2;
      if (var3 != null) {
         var1 = var2;
         if (var3.getVisibility() == 0) {
            var1 = true;
         }
      }

      return var1;
   }

   public final boolean l0() {
      AutoRelativeLayout var3 = (AutoRelativeLayout)this.z(R$id.mRlInfoBar);
      boolean var2 = false;
      boolean var1 = var2;
      if (var3 != null) {
         var1 = var2;
         if (var3.getVisibility() == 0) {
            var1 = true;
         }
      }

      return var1;
   }

   public final boolean m0() {
      PlaySettingView var3 = (PlaySettingView)this.z(R$id.mPlaySettingView);
      boolean var2 = false;
      boolean var1 = var2;
      if (var3 != null) {
         var1 = var2;
         if (var3.getVisibility() == 0) {
            var1 = true;
         }
      }

      return var1;
   }

   protected void onDetachedFromWindow() {
      this.A.clear();
      com.module.view.b var1 = this.G;
      if (var1 != null) {
         var1.removeMessages(this.b);
      }

      this.q0();
      super.onDetachedFromWindow();
   }

   public final boolean p0() {
      TextView var3 = (TextView)this.z(R$id.mTvPlayNotice);
      boolean var2 = false;
      boolean var1 = var2;
      if (var3 != null) {
         var1 = var2;
         if (var3.getVisibility() == 0) {
            var1 = true;
         }
      }

      return var1;
   }

   public final void s0() {
      if (this.c) {
         com.module.view.b var1 = this.G;
         if (var1 != null) {
            var1.removeMessages(this.b);
         }

         var1 = this.G;
         if (var1 != null) {
            var1.sendEmptyMessageDelayed(this.b, this.r);
         }
      }
   }

   public final void setAdVisible(boolean var1) {
      if (this.c) {
         if (var1 && this.e) {
            AdInfo var5 = this.o0();
            if (var5 != null) {
               this.O();
               PauseAdView var4 = this.y;
               boolean var3 = false;
               boolean var2 = var3;
               if (var4 != null) {
                  var2 = var3;
                  if (var4.getVisibility() == 0) {
                     var2 = true;
                  }
               }

               if (!var2) {
                  this.x = var5;
                  this.D0(var5);
               }
            }
         } else if (this.y != null) {
            this.W();
         }
      }
   }

   public final void setHasPreview(Boolean var1) {
      if (var1 != null) {
         ThumbnailSeekBar var2 = (ThumbnailSeekBar)this.z(R$id.mSeekBar);
         if (var2 != null) {
            var2.setHasPreview(var1);
         }
      }
   }

   public final void setLoadingNext(boolean var1) {
      this.v = var1;
   }

   public final void setLocalMode(String var1) {
      ne.k.f(var1, "fileName");
      this.E = true;
      if (!this.c) {
         this.d = var1;
      } else {
         this.e = true;
         ((TextView)this.z(R$id.mTvName)).setText(var1);
         this.q0();
         ((NetSpeedTextView)this.z(R$id.mTvNetSpeed)).setText("");
         ((ThumbnailSeekBar)this.z(R$id.mSeekBar)).setHasPreview(false);
      }
   }

   public final void setOnPlayMenuCallback(MFInfoBar$b var1) {
      ne.k.f(var1, "callback");
      this.h = var1;
   }

   public final void setOnSeekBarSeekListener(MFInfoBar$c var1) {
      ne.k.f(var1, "listener");
      this.w = var1;
   }

   public final void setPlayNotice(CharSequence var1) {
      ne.k.f(var1, "text");
      if (!this.c) {
         this.j = var1;
      } else {
         this.V();
         boolean var2;
         if (var1.length() > 0) {
            var2 = true;
         } else {
            var2 = false;
         }

         if (var2) {
            ((TextView)this.z(R$id.mTvPlayNotice)).setVisibility(0);
         } else {
            ((TextView)this.z(R$id.mTvPlayNotice)).setVisibility(8);
         }

         ((TextView)this.z(R$id.mTvPlayNotice)).setText(var1);
      }
   }

   public final void setPlayerData(boolean var1) {
      this.m = var1;
      if (this.c) {
         if (var1) {
            ((PlaySettingView)this.z(R$id.mPlaySettingView)).m(this.getMPlayItem(), 5);
         } else {
            ((PlaySettingView)this.z(R$id.mPlaySettingView)).l(5);
         }

         this.m = null;
      }
   }

   public final void setQualityData(List<VodQualityBean> var1) {
      ne.k.f(var1, "list");
      pa.e var2 = new pa.e();
      var2.b(var1);
      this.o = var1;
      if (this.c) {
         ((PlaySettingView)this.z(R$id.mPlaySettingView)).m(var2, 3);
         this.o = null;
      }
   }

   public final void setQualitySelection(int var1) {
      this.n = var1;
      if (this.c) {
         ((PlaySettingView)this.z(R$id.mPlaySettingView)).setQualitySelection(var1);
      }
   }

   public final void setSecondaryProgress(int var1) {
      if (this.c) {
         ((ThumbnailSeekBar)this.z(R$id.mSeekBar)).setSecondProgress(var1);
      }
   }

   public final void setSettingFunctionListener(PlaySettingView.b var1) {
      ne.k.f(var1, "listener");
      this.g = var1;
      if (this.c) {
         ((PlaySettingView)this.z(R$id.mPlaySettingView)).setSettingFunctionListener(var1);
      }
   }

   public final void setSettingVisibility(boolean var1) {
      if (this.c) {
         if (var1) {
            this.U();
            int var2 = R$id.mPlaySettingView;
            ((PlaySettingView)this.z(var2)).g();
            ((PlaySettingView)this.z(var2)).setVisibility(0);
            ((PlaySettingView)this.z(var2)).postDelayed(() -> setSettingVisibility$lambda$24(this), 150L);
            this.s0();
         } else {
            int var3 = R$id.mPlaySettingView;
            ((PlaySettingView)this.z(var3)).h();
            ((PlaySettingView)this.z(var3)).setVisibility(8);
            ((PlaySettingView)this.z(var3)).clearFocus();
         }
      }
   }

   public final void setStatus(int var1) {
      if (!this.c) {
         if (this.k == null) {
            this.k = new ArrayList();
         }

         List var20 = this.k;
         if (var20 != null) {
            var20.add(var1);
         }
      } else {
         switch (var1) {
            case -2:
               this.V();
               ((ImageView)this.z(R$id.mIvPlayStatus)).setVisibility(8);
               int var18 = R$id.mTvPlayStatus;
               ((TextView)this.z(var18)).setVisibility(0);
               TextView var19 = (TextView)this.z(var18);
               StringBuilder var21 = new StringBuilder();
               var21.append(this.getContext().getString(R$string.vod_play_no_source_available, new Object[]{xa.w.a.G()}));
               var21.append("\n (");
               var21.append(m0.a.m());
               var21.append(')');
               var19.setText(var21.toString());
               break;
            case -1:
               this.V();
               ((ImageView)this.z(R$id.mIvPlayStatus)).setVisibility(8);
               ((TextView)this.z(R$id.mTvPlayStatus)).setVisibility(0);
               break;
            case 0:
               this.V();
               ((ImageView)this.z(R$id.mIvPlayStatus)).setVisibility(8);
               int var15 = R$id.mTvPlayStatus;
               ((TextView)this.z(var15)).setVisibility(0);
               TextView var5 = (TextView)this.z(var15);
               Context var4;
               if (this.v) {
                  var4 = this.getContext();
                  var15 = R$string.next_epg;
               } else {
                  var4 = this.getContext();
                  var15 = R$string.loading;
               }

               var5.setText(var4.getString(var15));
               var15 = R$id.mSeekBar;
               ((ThumbnailSeekBar)this.z(var15)).e();
               ((ThumbnailSeekBar)this.z(var15)).setEnabled(false);
               break;
            case 1:
               if (((TextView)this.z(R$id.mTvPlayNotice)).getVisibility() != 0) {
                  ((ImageView)this.z(R$id.mIvPlayStatus)).setVisibility(8);
                  this.C0();
               }
               break;
            case 2:
               this.V();
               if (this.e) {
                  ((ImageView)this.z(R$id.mIvPlayStatus)).setImageResource(R$mipmap.icon_status_pause);
               } else {
                  ((ImageView)this.z(R$id.mIvPlayStatus)).setImageResource(R$mipmap.icon_status_pause_not_fullscreen);
               }

               ((ImageView)this.z(R$id.mIvPlayStatus)).setVisibility(0);
               int var14 = this.u;
               if (var14 != 2 && var14 != 7 && var14 != 6) {
                  this.setAdVisible(true);
                  ((ThumbnailSeekBar)this.z(R$id.mSeekBar)).e();
               }
               break;
            case 3:
               ((TextView)this.z(R$id.mTvPlayStatus)).setVisibility(8);
               ((ImageView)this.z(R$id.mIvPlayStatus)).setVisibility(8);
               this.V();
               this.setAdVisible(false);
               break;
            case 4:
               this.V();
               ((ImageView)this.z(R$id.mIvPlayStatus)).setVisibility(8);
               int var11 = R$id.mTvPlayStatus;
               ((TextView)this.z(var11)).setVisibility(0);
               ((TextView)this.z(var11)).setText(this.getContext().getString(R$string.load_complete));
               var11 = R$id.mSeekBar;
               ((ThumbnailSeekBar)this.z(var11)).setEnabled(true);
               if (this.l0()) {
                  ((ThumbnailSeekBar)this.z(var11)).requestFocus();
               }

               this.v = false;
               int var3 = R$id.mTvSwitchPlayerStatus;
               if (((TextView)this.z(var3)).getVisibility() == 0) {
                  var11 = this.p;
                  if (var11 != 10) {
                     if (var11 == 11) {
                        ((TextView)this.z(var3)).setText(this.getContext().getString(R$string.vod_switch_quality_success));
                     }
                  } else {
                     ((TextView)this.z(var3)).setText(this.getContext().getString(R$string.vod_menu_switch_player_success));
                  }

                  ((TextView)this.z(var3)).postDelayed(() -> setStatus$lambda$26(this), 3000L);
               }
            case 5:
            default:
               break;
            case 6:
               this.V();
               int var10 = R$id.mIvPlayStatus;
               ((ImageView)this.z(var10)).setImageResource(R$mipmap.icon_status_backward);
               ((ImageView)this.z(var10)).setVisibility(0);
               break;
            case 7:
               this.V();
               int var9 = R$id.mIvPlayStatus;
               ((ImageView)this.z(var9)).setImageResource(R$mipmap.icon_status_forward);
               ((ImageView)this.z(var9)).setVisibility(0);
               break;
            case 8:
               this.V();
               int var8 = R$id.mTvPlayStatus;
               ((TextView)this.z(var8)).setVisibility(0);
               ((TextView)this.z(var8)).setText(this.getContext().getString(R$string.loading));
               break;
            case 9:
               this.V();
               int var7 = R$id.mTvPlayStatus;
               ((TextView)this.z(var7)).setVisibility(8);
               ((TextView)this.z(var7)).setText("");
               break;
            case 10:
               this.C0();
               ((NetSpeedTextView)this.z(R$id.mTvLoadingSpeed)).setVisibility(8);
               int var6 = R$id.mTvSwitchPlayerStatus;
               ((TextView)this.z(var6)).setVisibility(0);
               ((TextView)this.z(var6)).setText(this.getContext().getString(R$string.vod_menu_switching_player));
               ((ThumbnailSeekBar)this.z(R$id.mSeekBar)).setEnabled(false);
               this.p = 10;
               break;
            case 11:
               this.C0();
               ((NetSpeedTextView)this.z(R$id.mTvLoadingSpeed)).setVisibility(8);
               int var2 = R$id.mTvSwitchPlayerStatus;
               ((TextView)this.z(var2)).setVisibility(0);
               ((TextView)this.z(var2)).setText(this.getContext().getString(R$string.vod_tips_switch_quality));
               ((ThumbnailSeekBar)this.z(R$id.mSeekBar)).setEnabled(false);
               this.p = 11;
         }

         this.u = var1;
      }
   }

   public final void setTotalTime(int var1) {
      if (!this.c) {
         this.i = var1;
      } else {
         if (var1 > 0) {
            ((ThumbnailSeekBar)this.z(R$id.mSeekBar)).setMax(var1);
         } else {
            ((ThumbnailSeekBar)this.z(R$id.mSeekBar)).setMax(0L);
         }
      }
   }

   public final void u0(AssetData var1, int var2, String var3, boolean var4) {
      ne.k.f(var1, "assetData");
      ne.k.f(var3, "type");
      this.s = var1;
      this.t = var2;
      this.B = var3;
      SelectionView.t.b(var2);
      this.M0(var2, var4);
      if (this.c) {
         Drawable var12 = u2.c.a(this.getContext(), R$drawable.bg_placehoder);
         o0 var9 = o0.a;
         AssetData var5 = this.s;
         ne.k.c(var5);
         List var6 = var5.getPosterList();
         o0.a var7 = stageEnum.d;
         ImageView var13 = (ImageView)this.z(R$id.mIvPoster);
         Context var8 = this.getContext();
         ne.k.e(var8, "context");
         ne.k.e(var12, "placeholder");
         var9.o(var6, var7, var13, var8, var12, 0);
         var1 = this.s;
         if (var1 != null) {
            List var11 = var1.getSimpleProgramList();
            if (var11 != null && var11.size() > 1) {
               this.setSelectionData((ArrayList<SimpleProgramList>)var11);
            }
         }
      }
   }

   public final void w0() {
      PlaySettingView var1 = (PlaySettingView)this.z(R$id.mPlaySettingView);
      if (var1 != null) {
         var1.post(() -> setSettingFocus$lambda$25(this));
      }
   }

   public final boolean x0() {
      return false;
   }

   public View z(int var1) {
      Map var4 = this.H;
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

   public static void v0(MFInfoBar p0, AssetData p1, int p2, String p3, boolean p4, int p5, Object p6) {
      if ((p5 & 8) != 0) {
         p4 = true;
      }
      p0.u0(p1, p2, p3, p4);
   }

   public static void N0(MFInfoBar p0, int p1, boolean p2, int p3, Object p4) {
      if ((p3 & 2) != 0) {
         p2 = true;
      }
      p0.M0(p1, p2);
   }
}
