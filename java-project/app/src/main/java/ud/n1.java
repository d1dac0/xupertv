package ud;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.FrameLayout.LayoutParams;
import cc.h0;
import com.advertlib.bean.AdInfoWrapper;
import com.lzy.okgo.model.Progress;
import com.module.bean.Album;
import com.module.bean.AudioInfoBean;
import com.module.bean.AudioInfoUtil;
import com.module.bean.DefinitionBean;
import com.module.bean.Link;
import com.module.bean.QualityBean;
import com.module.bean.QualityBeanKt;
import com.module.bean.RecordAudioInfoBean;
import com.module.bean.RecordSubtitleInfoBean;
import com.module.bean.SourceBean;
import com.module.bean.VodQualityBean;
import com.module.event.AutoPlayNextEpisodeEvent;
import com.module.event.AwakenVoiceAssistEvent;
import com.module.event.StopVodPlayEvent;
import com.module.playsetting.view.PlaySettingView;
import com.module.view.MFInfoBar;
import com.module.view.MFInfoBar$b;
import com.module.view.SelectionView;
import com.request.bean.SubTitleFileList;
import com.request.bean.SubTitleItemData;
import com.request.bean.SubtitleDownloadErrorEvent;
import com.request.bean.SubtitleDownloadFinishEvent;
import com.request.result.AssetData;
import com.request.result.GetAuthInfoResult;
import com.request.result.GetAuthInfoResultData;
import com.request.result.LicenseData;
import com.request.result.MovieList;
import com.request.result.SimpleProgramList;
import com.request.result.StartPlayVODResultData;
import com.request.result.StartPlayVODResultDataItem;
import com.request.result.TotalMovieListItem;
import com.request.result.UserInfo;
import com.titan.ranger.Status;
import com.titan.ranger.bean.Media;
import com.titan.ranger.bean.Program;
import com.titans.entity.RangerPlayTag;
import com.vod.R$color;
import com.vod.R$id;
import com.vod.R$layout;
import com.vod.R$mipmap;
import com.vod.R$string;
import com.vod.ui.activity.VodDetailsActivity;
import com.zhy.autolayout.AutoFrameLayout;
import com.zhy.autolayout.AutoFrameLayout;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import n0.a;
import p0.m;
import java.util.concurrent.TimeUnit;
import o3.g;
import org.greenrobot.eventbus.ThreadMode;
import xa.p1;

public final class n1 extends ba.d<qd.e0> implements od.g, PlaySettingView.b, MFInfoBar$b, bd.a {
   private AssetData A0;
   private StartPlayVODResultData A1;
   private SimpleProgramList B0;
   private String B1;
   private int C0;
   private Disposable C1;
   private String D0;
   private HashMap D1;
   private String E0;
   private List E1;
   private String F0;
   private QualityBean F1;
   private int G0;
   private List G1;
   private boolean H0;
   private Album H1;
   private boolean I0;
   private String I1;
   private String J0;
   private boolean J1;
   private String K0;
   private boolean K1;
   private String L0;
   private final be.h L1;
   private boolean M0;
   private Disposable M1;
   private ImageView N0;
   private boolean N1;
   private boolean O0;
   private final n1$f O1;
   private String P0;
   private db.w0 P1;
   private List Q0;
   private n1$e Q1;
   private boolean R0;
   public Map R1;
   private boolean S0;
   private boolean T0;
   private int U0;
   private Disposable V0;
   private int W0;
   private boolean X0;
   private int Y0;
   private String Z0;
   private String a1;
   private boolean b1;
   private int c1;
   private int d1;
   private String e1;
   private boolean f1;
   private boolean g1;
   private boolean h1;
   private boolean i1;
   private Program j1;
   private Disposable k1;
   private Program l1;
   private List m1;
   private int n1;
   private boolean o1;
   private int p1;
   private int q1;
   private String r1;
   private String s1;
   private final be.h t1;
   private td.d u1;
   private eb.g v1;
   private td.h w1;
   private boolean x1;
   private final String y0;
   private Progress y1;
   private boolean z0;
   private ed.d z1;

   public n1() {
      super();
      this.R1 = new LinkedHashMap();
      this.y0 = "VodPlayerFragment";
      this.z0 = true;
      this.D0 = "";
      this.E0 = "";
      this.F0 = "";
      this.J0 = "";
      this.K0 = "";
      this.L0 = "";
      this.P0 = "";
      this.Q0 = new ArrayList();
      this.Z0 = "";
      this.a1 = "";
      this.c1 = 1;
      this.e1 = "user";
      this.h1 = true;
      this.o1 = true;
      this.p1 = -1;
      this.q1 = -1;
      this.r1 = "";
      this.s1 = "";
      this.t1 = be.i.b(n1$h.a);
      this.B1 = "";
      this.D1 = new HashMap();
      this.E1 = new ArrayList();
      this.F1 = QualityBeanKt.getQUALITY_FHD();
      this.J1 = true;
      this.L1 = be.i.b(n1$g.a);
      this.O1 = new n1$f(this);
      this.Q1 = new n1$e(this);
   }

   private static final boolean Ac(me.l var0, Object var1) {
      ne.k.f(var0, "$tmp0");
      return (Boolean)var0.f(var1);
   }

   private final void Bc() {
      ed.d var2 = this.z1;
      ed.d var1 = var2;
      if (var2 == null) {
         ne.k.r("mVideoView");
         var1 = null;
      }

      var1.u();
      ((MFInfoBar)this.ua(R$id.mInfoBar)).setStatus(2);
      this.Yb().g();
   }

   private final void Bd(List var1, String var2) {
      if (var1 != null && var1.size() > 0) {
         oa.n.f.a(0);
         String var7 = (String)xa.i1.b.d().f("key_setting_subtitle", i2.a.a.a().m());
         Iterator var8 = var1.iterator();

         SubTitleItemData var4;
         while (true) {
            boolean var3 = var8.hasNext();
            var4 = null;
            if (!var3) {
               break;
            }

            SubTitleItemData var5 = (SubTitleItemData)var8.next();
            String var6 = var5.getLanguage();
            String var9 = var6;
            if (var6 == null) {
               var9 = "";
            }

            if (KtUtil.contains(var7, var9, false)) {
               var4 = var5;
               break;
            }
         }

         if (var4 != null) {
            var1.remove(var4);
            var1.add(0, var4);
         }

         bc.l2 var10 = this.Xb();
         Context var11 = this.M8();
         ne.k.e(var11, "requireContext()");
         var10.i(var11, var2, var1, be.t.a(Boolean.FALSE, ""));
      }
   }

   private final void Cd(StartPlayVODResultData var1, int var2) {
      Disposable var3 = this.M1;
      if (var3 != null) {
         ne.k.c(var3);
         if (!var3.isDisposed()) {
            var3 = this.M1;
            if (var3 != null) {
               var3.dispose();
            }
         }
      }

      Observable var5 = Observable.intervalRange(0L, 45L, 0L, 2L, TimeUnit.SECONDS).filter(new t0(n1$b0.a));
      ne.k.e(var5, "intervalRange(0, 45, 0, …bFinish\n                }");
      rb.a.a(var5, this.N3()).compose(u2.f.a()).subscribe(new n1$c0(this, var1, var2));
   }

   private static final boolean Dd(me.l var0, Object var1) {
      ne.k.f(var0, "$tmp0");
      return (Boolean)var0.f(var1);
   }

   private final void Ec(Program var1) {
      String var9;
      if (this.J6() != null && !this.t7()) {
         String var3;
         m var4;
         Context var5;
         n1$q var6;
         cc.m0 var7;
         label25: {
            this.l1 = var1;
            var4 = m.a;
            var5 = this.M8();
            ne.k.e(var5, "requireContext()");
            var3 = a.a.g();
            var6 = new n1$q(this, var1);
            var7 = cc.m0.a;
            UserInfo var8 = var7.v();
            if (var8 != null) {
               String var2 = var8.getUserIdentity();
               var9 = var2;
               if (var2 != null) {
                  break label25;
               }
            }

            var9 = "1";
         }

         String var11;
         label20: {
            UserInfo var10 = var7.v();
            if (var10 != null) {
               var11 = var10.getHasPay();
               if (var11 != null) {
                  break label20;
               }
            }

            var11 = "1";
         }

         var4.C(var5, var3, var6, var9, false, var11);
      }
   }

   private final void Ed(Program var1, boolean var2, boolean var3) {
      String var4 = this.Z0;
      if (ne.k.a(var1.getName(), var4)) {
         this.N1 = false;
         Observable.fromCallable(new m1(this, var1)).compose(u2.f.b()).subscribe(new a0(new n1$d0(this, var2, var3, var1)), new b0(n1$e0.a));
      }
   }

   private final void Fc(HashMap var1, String var2, boolean var3) {
      com.module.basemvp.a var22;
      String var24;
      String var16;
      if (!var1.isEmpty()) {
         cc.h0 var5 = cc.h0.a;
         h0.a var7 = ((cc.h0.a) null).c;
         List var6 = var5.i(var7);
         List var21 = var5.j(var7);
         int var4;
         if (var6 != null && !var6.isEmpty()) {
            var4 = 0;
         } else {
            var4 = 1;
         }

         if (var4 != 0) {
            var4 = cc.s.a.a();
            if (var4 == 0) {
               var4 = 20900;
            }

            label40: {
               androidx.fragment.app.e var13 = this.C6();
               ne.k.d(var13, "null cannot be cast to non-null type com.module.basemvp.BaseMVPActivity<*>");
               var22 = (com.module.basemvp.a)var13;
               xa.x var17 = xa.x.a;
               Context var14 = this.M8();
               ne.k.e(var14, "requireContext()");
               var24 = var17.b(var14, String.valueOf(var4), false);
               AssetData var15 = this.A0;
               if (var15 != null) {
                  var16 = var15.getContentId();
                  if (var16 != null) {
                     break label40;
                  }
               }

               var16 = "";
            }

            label35: {
               AssetData var18 = this.A0;
               if (var18 != null) {
                  var2 = var18.getName();
                  if (var2 != null) {
                     break label35;
                  }
               }

               var2 = "";
            }

            var22.Z5(var4, false, null, var24, "apk", "vod", var16, var2, "", "", (Integer)null);
            this.T0 = false;
            this.R0 = true;
            this.S0 = true;
         } else {
            ne.u var25 = new ne.u();
            ne.u var8 = new ne.u();
            ne.u var10 = new ne.u();
            ne.u var12 = new ne.u();
            ArrayList var11 = new ArrayList();
            ne.u var9 = new ne.u();
            var9.a = new ArrayList();
            this.Q0.clear();
            Disposable var23 = this.C1;
            if (var23 != null) {
               var23.dispose();
            }

            this.C1 = Observable.create(new h1(var1, var10, var12, this, var11, var8, var25, var21))
               .compose(u2.f.a())
               .subscribe(new i1(new n1$r(var9, var12, this, var11, var2)), new j1(n1$s.a), new k1());
         }
      }
   }

   private static final Boolean Gd(n1 var0, Program var1) {
      ne.k.f(var0, "this$0");
      ne.k.f(var1, "$result");
      return Nb(var0, var1, 0, 2, null);
   }

   private static final void Hc(HashMap var0, ne.u var1, ne.u var2, n1 var3, ArrayList var4, ne.u var5, ne.u var6, List var7, ObservableEmitter var8) {
      ne.k.f(var0, "$map");
      ne.k.f(var1, "$sourceBeanList");
      ne.k.f(var2, "$playVODResultDataItem");
      ne.k.f(var3, "this$0");
      ne.k.f(var4, "$mediaList");
      ne.k.f(var5, "$audioInfoBeanList");
      ne.k.f(var6, "$audioTag");
      ne.k.f(var7, "$cdnTagList");
      ne.k.f(var8, "it");
      Iterator var23 = var0.entrySet().iterator();

      while (var23.hasNext()) {
         Entry var12 = (Entry)var23.next();
         String var19 = (String)var12.getKey();
         TotalMovieListItem var20 = (TotalMovieListItem)var12.getValue();
         var1.a = new ArrayList();
         var2.a = var20;
         String var14 = var20.getQuality();
         String var26 = "";
         String var13 = var14;
         if (var14 == null) {
            var13 = "";
         }

         List var30 = var20.getMovieList();
         ne.k.c(var30);

         for (MovieList var18 : (List<MovieList>) var30) {
            List var31 = var18.getLicenseList();
            boolean var9;
            if (var31 != null && !var31.isEmpty()) {
               var9 = false;
            } else {
               var9 = true;
            }

            boolean var10 = var9 ^ true;
            boolean var11 = ne.k.a(var3.F1.getQualityValue(), var19);
            String var16 = null;
            String var24;
            Iterator var27;
            if (var11) {
               var14 = var18.getAudioInfo();
               List var34;
               if (var14 != null) {
                  var34 = KtUtil.split(var14, new String[]{","}, false, 0);
               } else {
                  var34 = null;
               }

               var5.a = new ArrayList();
               if (var34 != null && !var34.isEmpty()) {
                  var9 = false;
               } else {
                  var9 = true;
               }

               String var15 = "unkown";
               if (!var9 && !TextUtils.isEmpty(var18.getAudioInfo())) {
                  String var17 = var18.getAudioInfo();
                  if (var17 != null) {
                     var15 = var17;
                  }

                  var6.a = var15;

                  for (String var48 : (List<String>) var34) {
                     List var22 = (List)var5.a;
                     var14 = var18.getContentId();
                     if (var14 == null) {
                        var14 = var26;
                     }

                     var22.add(new AudioInfoBean(var14, var13, var48, (Integer)null));
                  }

                  var14 = var26;
                  var27 = var23;
                  var24 = var14;
               } else {
                  Iterator var35 = var23;
                  var24 = var26;
                  var6.a = "unkown";
                  List var42 = (List)var5.a;
                  String var28 = var18.getContentId();
                  if (var28 == null) {
                     var28 = var24;
                  }

                  var42.add(new AudioInfoBean(var28, var13, "unkown", (Integer)null));
                  var27 = var35;
               }

               List var44 = (List)var1.a;
               var14 = var18.getContentId();
               if (var14 == null) {
                  var14 = var24;
               }

               var44.add(new SourceBean(var14, (String)var6.a, (List)var5.a, var10, 0));
            } else {
               Iterator var32 = var23;
               var24 = var26;
               var27 = var32;
            }

            if (var10) {
               List var39 = var18.getLicenseList();
               LicenseData var45 = null;
               if (var39 != null) {
                  var45 = (LicenseData)ce.j.t(var39, 0);
               }

               ne.k.c(var45);
               if (var7.contains(var45.getTag())) {
                  var14 = var18.getContentId();
                  if (var14 == null) {
                     var14 = var24;
                  }

                  String var51 = var45.getLicense();
                  String var46 = var18.getAudioInfo();
                  if (var46 == null) {
                     var46 = var24;
                  }

                  var16 = var20.getQuality();
                  if (var16 == null) {
                     var16 = var24;
                  }

                  String var49 = var18.getEncodeFormat();
                  if (var49 == null) {
                     var49 = var24;
                  }

                  String var50 = var18.getVideoFormat();
                  if (var50 == null) {
                     var50 = var24;
                  }

                  var4.add(new Media(var14, var51, var46, var16, var49, var50));
               }
            }

            var14 = var24;
            var23 = var27;
            var26 = var14;
         }

         if (rb.a.h((List)var1.a)) {
            List var29 = var3.Q0;
            if (var29 != null) {
               var29.add(new DefinitionBean(var19, (List)var1.a, 0));
            }
         }
      }

      var8.onNext(var4);
      var8.onComplete();
   }

   private static final void Hd(me.l var0, Object var1) {
      ne.k.f(var0, "$tmp0");
      var0.f(var1);
   }

   private static final void Ic(me.l var0, Object var1) {
      ne.k.f(var0, "$tmp0");
      var0.f(var1);
   }

   private static final void Id(me.l var0, Object var1) {
      ne.k.f(var0, "$tmp0");
      var0.f(var1);
   }

   private final void Jb(HashMap var1) {
      if (!var1.containsKey(this.F1.getQualityValue())) {
         if (ne.k.a(this.F1.getQualityValue(), "480p")) {
            if (var1.containsKey("720p")) {
               this.F1 = QualityBeanKt.getQUALITY_HD();
            } else if (var1.containsKey("1080p")) {
               this.F1 = QualityBeanKt.getQUALITY_FHD();
            }
         } else if (ne.k.a(this.F1.getQualityValue(), "720p")) {
            if (var1.containsKey("1080p")) {
               this.F1 = QualityBeanKt.getQUALITY_FHD();
            } else if (var1.containsKey("480p")) {
               this.F1 = QualityBeanKt.getQUALITY_SD();
            }
         } else if (ne.k.a(this.F1.getQualityValue(), "1080p")) {
            if (var1.containsKey("720p")) {
               this.F1 = QualityBeanKt.getQUALITY_HD();
            } else if (var1.containsKey("480p")) {
               this.F1 = QualityBeanKt.getQUALITY_SD();
            }
         }

         vd.b.a.b(this.F1.getQualityInt());
      }
   }

   private static final void Jc(me.l var0, Object var1) {
      ne.k.f(var0, "$tmp0");
      var0.f(var1);
   }

   private final void Kb() {
      Disposable var3 = this.V0;
      boolean var2 = false;
      boolean var1 = var2;
      if (var3 != null) {
         var1 = var2;
         if (!var3.isDisposed()) {
            var1 = true;
         }
      }

      if (var1) {
         var3 = this.V0;
         if (var3 != null) {
            var3.dispose();
         }
      }
   }

   private static final void Kc() {
   }

   private final boolean Kd(List var1, int var2) {
      String var12;
      VodQualityBean var8 = (VodQualityBean)var1.get(var2);
      boolean var5 = ne.k.a(var8.getQualityValue(), QualityBeanKt.getQUALITY_SD().getQualityValue());
      byte var3 = 0;
      if (var5
         ? !var8.isAuth()
         : (
            ne.k.a(var8.getQualityValue(), QualityBeanKt.getQUALITY_HD().getQualityValue())
               ? !var8.isAuth()
               : !ne.k.a(var8.getQualityValue(), QualityBeanKt.getQUALITY_FHD().getQualityValue()) || !var8.isAuth()
         )) {
         var5 = false;
      } else {
         var5 = true;
      }

      if (!var5) {
         if (!cc.m0.a.N()) {
            xa.p1.g(this.J6(), this.j7(R$string.play_not_vip));
         } else {
            xa.p1.h(this.J6(), this.j7(R$string.vod_detail_un_support_quality));
         }

         return var5;
      } else {
         if (!this.O0) {
            xa.p1.h(this.J6(), this.j7(R$string.vod_tips_switch_quality));
         }

         label83: {
            AssetData var6 = this.A0;
            if (var6 != null) {
               List var19 = var6.getSimpleProgramList();
               if (var19 != null) {
                  var2 = var19.size();
                  break label83;
               }
            }

            var2 = 0;
         }

         if (var2 > 0) {
            int var4 = this.G0;
            if (var4 >= 0 && var4 < var2) {
               Qc(this, false, 1, null);
               String var9 = var8.getQualityValue();
               QualityBean var10;
               if (ne.k.a(var9, QualityBeanKt.getQUALITY_SD().getQualityValue())) {
                  var10 = QualityBeanKt.getQUALITY_SD();
               } else if (ne.k.a(var9, QualityBeanKt.getQUALITY_HD().getQualityValue())) {
                  var10 = QualityBeanKt.getQUALITY_HD();
               } else {
                  var10 = QualityBeanKt.getQUALITY_FHD();
               }

               this.F1 = var10;
               vd.b.a.b(var10.getQualityInt());
               var4 = this.E1.size();

               for (int var14 = 0; var14 < var4; var14++) {
                  if (ne.k.a(((VodQualityBean)this.E1.get(var14)).getQualityValue(), this.F1.getQualityValue())) {
                     ((MFInfoBar)this.ua(R$id.mInfoBar)).setQualitySelection(var14);
                  }
               }

               var4 = this.Q0.size();

               for (int var15 = var3; var15 < var4; var15++) {
                  if (ne.k.a(((DefinitionBean)this.Q0.get(var15)).getQuality(), this.F1.getQualityValue())) {
                     this.U0 = var15;
                     break;
                  }
               }

               HashMap var7;
               label60: {
                  var7 = this.D1;
                  SimpleProgramList var11 = this.B0;
                  if (var11 != null) {
                     String var20 = var11.getContentId();
                     var12 = var20;
                     if (var20 != null) {
                        break label60;
                     }
                  }

                  var12 = "";
               }

               Gc(this, var7, var12, false, 4, null);
               return true;
            }
         }

         xa.p1.h(this.J6(), this.j7(R$string.vod_detail_un_support_quality));
         return false;
      }
   }

   private final void Lc() {
      this.b1 = false;
      ((TextView)this.ua(R$id.mTvPlayTip)).setVisibility(8);
      this.Rb();
   }

   private final boolean Mb(Program var1, int var2) {
      String var7;
      this.y1 = null;
      g.a var5 = o3.g.h;
      if (var5.a().q()) {
         int var3 = var2;
         if (var2 == -1) {
            RecordAudioInfoBean var4 = AudioInfoUtil.INSTANCE.getAduioRecord(this.a1);
            if (var4 != null) {
               var3 = var4.getSourceIndex();
            } else {
               var3 = -1;
            }
         }

         StringBuilder var6;
         label32: {
            var6 = new StringBuilder();
            if (var1 != null) {
               String var11 = var1.getName();
               var7 = var11;
               if (var11 != null) {
                  break label32;
               }
            }

            var7 = "";
         }

         var6.append(var7);
         var6.append('_');
         var6.append(var3);
         String var8 = var6.toString();
         Progress var12 = f3.c.u().p(var8);
         this.y1 = var12;
         boolean var10;
         if (var12 != null && var12.status == 5) {
            var10 = true;
         } else {
            var10 = false;
         }

         if (var10) {
            StringBuilder var9 = new StringBuilder();
            var9.append(var5.a().l());
            var9.append('/');
            var9.append(var12.filePath);
            if (new File(var9.toString()).exists()) {
               return true;
            }
         }
      }

      return false;
   }

   private final void Mc() {
      ((MFInfoBar)this.ua(R$id.mInfoBar)).setStatus(0);
      this.R0 = false;
      this.S0 = false;
      this.Wc();
      if (this.M0) {
         this.pd();
      }
   }

   private static final void Nd(n1 var0, String var1, List var2, ObservableEmitter var3) {
      label31: {
         ne.k.f(var0, "this$0");
         ne.k.f(var1, "$programId");
         ne.k.f(var3, "it");
         String var6 = var0.a1;
         if (ne.k.a(var0.E0, "1")) {
            boolean var4;
            if (var6 != null && var6.length() != 0) {
               var4 = false;
            } else {
               var4 = true;
            }

            if (var4) {
               break label31;
            }
         }

         var1 = var6;
      }

      l2.g var7 = (l2.g)mc.i.e(l2.g.class);
      Album var5;
      if (var7 != null) {
         var5 = var7.g(var1, fa.d.a.x0());
      } else {
         var5 = null;
      }

      if (var5 != null) {
         var0.H1 = var5;
      }

      var0.dc(var2);
   }

   private final void Ob(Program var1) {
      this.k1 = Observable.create(new d1(this)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new e1(new n1$a(this, var1)));
   }

   private final void Oc() {
      ed.d var2 = this.z1;
      ed.d var1 = var2;
      if (var2 == null) {
         ne.k.r("mVideoView");
         var1 = null;
      }

      var1.v();
      ((MFInfoBar)this.ua(R$id.mInfoBar)).setStatus(3);
      zd(this, 0, 1, null);
   }

   private static final void Od(me.l var0, Object var1) {
      ne.k.f(var0, "$tmp0");
      var0.f(var1);
   }

   private static final void Pb(n1 var0, ObservableEmitter var1) {
      ne.k.f(var0, "this$0");
      ne.k.f(var1, "it");
      l2.g var2 = (l2.g)mc.i.e(l2.g.class);
      Link var3;
      if (var2 != null) {
         var3 = var2.c(var0.Z0);
      } else {
         var3 = null;
      }

      Link var4 = var3;
      if (var3 == null) {
         var4 = new Link();
      }

      var1.onNext(var4);
      var1.onComplete();
   }

   private static final void Pd(me.l var0, Object var1) {
      ne.k.f(var0, "$tmp0");
      var0.f(var1);
   }

   private static final void Qb(me.l var0, Object var1) {
      ne.k.f(var0, "$tmp0");
      var0.f(var1);
   }

   private final void Qd(HashMap var1) {
      this.D1.clear();
      this.D1.putAll(var1);
   }

   private final void Rb() {
      this.T0 = false;
      boolean var3 = ne.k.a(this.E0, "0");
      String var4 = "";
      String var5;
      if (var3) {
         var5 = this.D0;
      } else {
         var5 = "";
      }

      int[] var6;
      if (ne.k.a(this.E0, "0")) {
         int var1 = this.c1;
         int[] var8;
         if (var1 <= 1 && this.G0 == 0) {
            var8 = new int[]{0, 1};
         } else {
            int var2 = this.Y0;
            if (var2 != 0 && var1 + 1 > var2) {
               var8 = new int[]{var1};
            } else {
               var8 = new int[]{var1, var1 + 1};
            }
         }

         String var7 = "1";
         var6 = var8;
         var4 = var7;
      } else {
         var6 = null;
      }

      this.A1 = null;
      this.l1 = null;
      ((qd.e0)this.w9()).Y0(this.C0, this.D0, var5, this.F0, 0, var4, var6);
   }

   private static final void Rc(AssetData param0, int param1, n1 param2, SimpleProgramList param3, int param4, ne.s param5) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
      //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
      //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
      //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
      //   at java.base/java.util.Objects.checkIndex(Objects.java:385)
      //   at java.base/java.util.ArrayList.remove(ArrayList.java:551)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.removeExceptionInstructionsEx(FinallyProcessor.java:1065)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.verifyFinallyEx(FinallyProcessor.java:566)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:90)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:185)
      //
      // Bytecode:
      // 000: aload 2
      // 001: ldc_w "this$0"
      // 004: invokestatic ne/k.f (Ljava/lang/Object;Ljava/lang/String;)V
      // 007: aload 5
      // 009: ldc_w "$recordTime"
      // 00c: invokestatic ne/k.f (Ljava/lang/Object;Ljava/lang/String;)V
      // 00f: aload 0
      // 010: ifnull 4e7
      // 013: iload 1
      // 014: sipush 5000
      // 017: if_icmple 4e7
      // 01a: ldc ud/n1
      // 01c: monitorenter
      // 01d: ldc_w l2/g
      // 020: bipush 0
      // 021: anewarray 1179
      // 024: invokestatic mc/i.e (Ljava/lang/Class;[Ljava/lang/Object;)Ljava/lang/Object;
      // 027: checkcast l2/g
      // 02a: astore 6
      // 02c: aconst_null
      // 02d: astore 8
      // 02f: aload 6
      // 031: ifnull 04a
      // 034: aload 6
      // 036: aload 0
      // 037: invokevirtual com/request/result/AssetData.getContentId ()Ljava/lang/String;
      // 03a: getstatic fa/d.a Lfa/d;
      // 03d: invokevirtual fa/d.x0 ()I
      // 040: invokeinterface l2/g.g (Ljava/lang/String;I)Lcom/module/bean/Album; 3
      // 045: astore 6
      // 047: goto 04d
      // 04a: aconst_null
      // 04b: astore 6
      // 04d: aload 6
      // 04f: astore 7
      // 051: aload 6
      // 053: ifnonnull 074
      // 056: new com/module/bean/Album
      // 059: astore 7
      // 05b: aload 7
      // 05d: invokespecial com/module/bean/Album.<init> ()V
      // 060: aload 7
      // 062: getstatic fa/d.a Lfa/d;
      // 065: invokevirtual fa/d.x0 ()I
      // 068: invokevirtual com/module/bean/Album.setTypeId (I)V
      // 06b: aload 7
      // 06d: aload 0
      // 06e: invokevirtual com/request/result/AssetData.getContentId ()Ljava/lang/String;
      // 071: invokevirtual com/module/bean/Album.setContentId (Ljava/lang/String;)V
      // 074: aload 7
      // 076: aload 0
      // 077: invokevirtual com/request/result/AssetData.getProgramType ()Ljava/lang/String;
      // 07a: invokevirtual com/module/bean/Album.setAlbumType (Ljava/lang/String;)V
      // 07d: aload 7
      // 07f: aload 2
      // 080: getfield ud/n1.E0 Ljava/lang/String;
      // 083: invokevirtual com/module/bean/Album.setShelveType (Ljava/lang/String;)V
      // 086: aload 7
      // 088: aload 0
      // 089: invokevirtual com/request/result/AssetData.getName ()Ljava/lang/String;
      // 08c: invokevirtual com/module/bean/Album.setAlbumTitle (Ljava/lang/String;)V
      // 08f: aload 7
      // 091: getstatic xa/o0.a Lxa/o0;
      // 094: aload 0
      // 095: invokevirtual com/request/result/AssetData.getPosterList ()Ljava/util/List;
      // 098: getstatic xa/o0$a.d Lxa/o0$a;
      // 09b: invokevirtual xa/o0.i (Ljava/util/List;Lxa/o0$a;)Ljava/lang/String;
      // 09e: invokevirtual com/module/bean/Album.setAlbumPic (Ljava/lang/String;)V
      // 0a1: aload 7
      // 0a3: aload 0
      // 0a4: invokevirtual com/request/result/AssetData.getScore ()F
      // 0a7: invokevirtual com/module/bean/Album.setMovieRate (F)V
      // 0aa: aload 3
      // 0ab: ifnull 0ba
      // 0ae: aload 3
      // 0af: invokevirtual com/request/result/SimpleProgramList.getSeriesNumber ()I
      // 0b2: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0b5: astore 6
      // 0b7: goto 0bd
      // 0ba: aconst_null
      // 0bb: astore 6
      // 0bd: aload 7
      // 0bf: aload 6
      // 0c1: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 0c4: invokevirtual com/module/bean/Album.setPlayIndexTitle (Ljava/lang/String;)V
      // 0c7: aload 7
      // 0c9: iload 4
      // 0cb: invokevirtual com/module/bean/Album.setPostiveplayIndex (I)V
      // 0ce: aload 0
      // 0cf: invokevirtual com/request/result/AssetData.getSimpleProgramList ()Ljava/util/List;
      // 0d2: astore 6
      // 0d4: aload 6
      // 0d6: ifnull 0e4
      // 0d9: aload 6
      // 0db: invokeinterface java/util/List.size ()I 1
      // 0e0: istore 1
      // 0e1: goto 0e6
      // 0e4: bipush 0
      // 0e5: istore 1
      // 0e6: aload 7
      // 0e8: iload 1
      // 0e9: invokevirtual com/module/bean/Album.setStreamNumber (I)V
      // 0ec: aload 7
      // 0ee: aload 0
      // 0ef: invokevirtual com/request/result/AssetData.getUpdateCount ()I
      // 0f2: invokevirtual com/module/bean/Album.setAlbumState (I)V
      // 0f5: aload 7
      // 0f7: aload 0
      // 0f8: invokevirtual com/request/result/AssetData.getVolumnCount ()I
      // 0fb: invokevirtual com/module/bean/Album.setTotalNum (I)V
      // 0fe: aload 7
      // 100: invokestatic xa/p1.d ()Ljava/lang/String;
      // 103: invokevirtual com/module/bean/Album.setTime (Ljava/lang/String;)V
      // 106: aload 7
      // 108: aload 0
      // 109: invokevirtual com/request/result/AssetData.getAlias ()Ljava/lang/String;
      // 10c: invokevirtual com/module/bean/Album.setAlias (Ljava/lang/String;)V
      // 10f: aload 0
      // 110: invokevirtual com/request/result/AssetData.getContentType ()Ljava/lang/String;
      // 113: astore 9
      // 115: aload 9
      // 117: astore 6
      // 119: aload 9
      // 11b: ifnonnull 122
      // 11e: ldc ""
      // 120: astore 6
      // 122: aload 7
      // 124: aload 6
      // 126: invokevirtual com/module/bean/Album.setContentType (Ljava/lang/String;)V
      // 129: getstatic com/module/bean/AudioInfoUtil.INSTANCE Lcom/module/bean/AudioInfoUtil;
      // 12c: astore 10
      // 12e: aload 2
      // 12f: getfield ud/n1.A0 Lcom/request/result/AssetData;
      // 132: astore 6
      // 134: aload 6
      // 136: ifnull 149
      // 139: aload 6
      // 13b: invokevirtual com/request/result/AssetData.getContentId ()Ljava/lang/String;
      // 13e: astore 9
      // 140: aload 9
      // 142: astore 6
      // 144: aload 9
      // 146: ifnonnull 14d
      // 149: ldc ""
      // 14b: astore 6
      // 14d: aload 10
      // 14f: aload 6
      // 151: invokevirtual com/module/bean/AudioInfoUtil.getSelectSwitch (Ljava/lang/String;)Ljava/lang/Boolean;
      // 154: astore 9
      // 156: aload 9
      // 158: astore 6
      // 15a: aload 9
      // 15c: ifnonnull 163
      // 15f: ldc ""
      // 161: astore 6
      // 163: aload 7
      // 165: aload 6
      // 167: invokevirtual java/lang/Object.toString ()Ljava/lang/String;
      // 16a: invokevirtual com/module/bean/Album.setSubLanguageSwitch (Ljava/lang/String;)V
      // 16d: aload 2
      // 16e: getfield ud/n1.A0 Lcom/request/result/AssetData;
      // 171: astore 6
      // 173: aload 6
      // 175: ifnull 188
      // 178: aload 6
      // 17a: invokevirtual com/request/result/AssetData.getContentId ()Ljava/lang/String;
      // 17d: astore 9
      // 17f: aload 9
      // 181: astore 6
      // 183: aload 9
      // 185: ifnonnull 18c
      // 188: ldc ""
      // 18a: astore 6
      // 18c: aload 10
      // 18e: aload 6
      // 190: invokevirtual com/module/bean/AudioInfoUtil.getSelectSubtitle (Ljava/lang/String;)Lcom/module/bean/RecordSubtitleInfoBean;
      // 193: astore 6
      // 195: aload 6
      // 197: ifnull 1a4
      // 19a: aload 6
      // 19c: invokevirtual com/module/bean/RecordSubtitleInfoBean.getSubTitleLanguage ()Ljava/lang/String;
      // 19f: astore 6
      // 1a1: goto 1a7
      // 1a4: aconst_null
      // 1a5: astore 6
      // 1a7: aload 7
      // 1a9: aload 6
      // 1ab: invokevirtual com/module/bean/Album.setSubLanguage (Ljava/lang/String;)V
      // 1ae: aload 2
      // 1af: getfield ud/n1.A0 Lcom/request/result/AssetData;
      // 1b2: astore 6
      // 1b4: aload 6
      // 1b6: ifnull 1c9
      // 1b9: aload 6
      // 1bb: invokevirtual com/request/result/AssetData.getContentId ()Ljava/lang/String;
      // 1be: astore 9
      // 1c0: aload 9
      // 1c2: astore 6
      // 1c4: aload 9
      // 1c6: ifnonnull 1cd
      // 1c9: ldc ""
      // 1cb: astore 6
      // 1cd: aload 10
      // 1cf: aload 6
      // 1d1: invokevirtual com/module/bean/AudioInfoUtil.getSelectSubtitle (Ljava/lang/String;)Lcom/module/bean/RecordSubtitleInfoBean;
      // 1d4: astore 6
      // 1d6: bipush -1
      // 1d7: istore 4
      // 1d9: aload 6
      // 1db: ifnull 1e7
      // 1de: aload 6
      // 1e0: invokevirtual com/module/bean/RecordSubtitleInfoBean.getSubtitleIndex ()I
      // 1e3: istore 1
      // 1e4: goto 1e9
      // 1e7: bipush -1
      // 1e8: istore 1
      // 1e9: aload 7
      // 1eb: iload 1
      // 1ec: invokevirtual com/module/bean/Album.setSubIndex (I)V
      // 1ef: aload 2
      // 1f0: getfield ud/n1.A0 Lcom/request/result/AssetData;
      // 1f3: astore 6
      // 1f5: aload 6
      // 1f7: ifnull 20a
      // 1fa: aload 6
      // 1fc: invokevirtual com/request/result/AssetData.getContentId ()Ljava/lang/String;
      // 1ff: astore 9
      // 201: aload 9
      // 203: astore 6
      // 205: aload 9
      // 207: ifnonnull 20e
      // 20a: ldc ""
      // 20c: astore 6
      // 20e: aload 10
      // 210: aload 6
      // 212: invokevirtual com/module/bean/AudioInfoUtil.getSubtitleSize (Ljava/lang/String;)Ljava/lang/Integer;
      // 215: astore 6
      // 217: aload 6
      // 219: ifnull 225
      // 21c: aload 6
      // 21e: invokevirtual java/lang/Integer.intValue ()I
      // 221: istore 1
      // 222: goto 227
      // 225: bipush -1
      // 226: istore 1
      // 227: aload 7
      // 229: iload 1
      // 22a: invokevirtual com/module/bean/Album.setSubSize (I)V
      // 22d: aload 2
      // 22e: getfield ud/n1.A0 Lcom/request/result/AssetData;
      // 231: astore 6
      // 233: aload 6
      // 235: ifnull 248
      // 238: aload 6
      // 23a: invokevirtual com/request/result/AssetData.getContentId ()Ljava/lang/String;
      // 23d: astore 9
      // 23f: aload 9
      // 241: astore 6
      // 243: aload 9
      // 245: ifnonnull 24c
      // 248: ldc ""
      // 24a: astore 6
      // 24c: aload 10
      // 24e: aload 6
      // 250: invokevirtual com/module/bean/AudioInfoUtil.getSubtitleColor (Ljava/lang/String;)Ljava/lang/Integer;
      // 253: astore 6
      // 255: iload 4
      // 257: istore 1
      // 258: aload 6
      // 25a: ifnull 263
      // 25d: aload 6
      // 25f: invokevirtual java/lang/Integer.intValue ()I
      // 262: istore 1
      // 263: aload 7
      // 265: iload 1
      // 266: invokevirtual com/module/bean/Album.setSubStyle (I)V
      // 269: aload 2
      // 26a: getfield ud/n1.A0 Lcom/request/result/AssetData;
      // 26d: astore 2
      // 26e: aload 2
      // 26f: ifnull 280
      // 272: aload 2
      // 273: invokevirtual com/request/result/AssetData.getContentId ()Ljava/lang/String;
      // 276: astore 6
      // 278: aload 6
      // 27a: astore 2
      // 27b: aload 6
      // 27d: ifnonnull 283
      // 280: ldc ""
      // 282: astore 2
      // 283: aload 10
      // 285: aload 2
      // 286: invokevirtual com/module/bean/AudioInfoUtil.getRealAudioMap (Ljava/lang/String;)Ljava/lang/String;
      // 289: astore 6
      // 28b: aload 6
      // 28d: astore 2
      // 28e: aload 6
      // 290: ifnonnull 296
      // 293: ldc ""
      // 295: astore 2
      // 296: aload 7
      // 298: aload 2
      // 299: invokevirtual com/module/bean/Album.setRealAudio (Ljava/lang/String;)V
      // 29c: ldc_w l2/g
      // 29f: bipush 0
      // 2a0: anewarray 1179
      // 2a3: invokestatic mc/i.e (Ljava/lang/Class;[Ljava/lang/Object;)Ljava/lang/Object;
      // 2a6: checkcast l2/g
      // 2a9: astore 2
      // 2aa: aload 2
      // 2ab: ifnull 2b6
      // 2ae: aload 2
      // 2af: aload 7
      // 2b1: invokeinterface l2/g.e (Lcom/module/bean/Album;)V 2
      // 2b6: ldc_w l2/g
      // 2b9: bipush 0
      // 2ba: anewarray 1179
      // 2bd: invokestatic mc/i.e (Ljava/lang/Class;[Ljava/lang/Object;)Ljava/lang/Object;
      // 2c0: checkcast l2/g
      // 2c3: astore 7
      // 2c5: aload 7
      // 2c7: ifnull 2eb
      // 2ca: aload 3
      // 2cb: ifnull 2dc
      // 2ce: aload 3
      // 2cf: invokevirtual com/request/result/SimpleProgramList.getContentId ()Ljava/lang/String;
      // 2d2: astore 6
      // 2d4: aload 6
      // 2d6: astore 2
      // 2d7: aload 6
      // 2d9: ifnonnull 2df
      // 2dc: ldc ""
      // 2de: astore 2
      // 2df: aload 7
      // 2e1: aload 2
      // 2e2: invokeinterface l2/g.c (Ljava/lang/String;)Lcom/module/bean/Link; 2
      // 2e7: astore 2
      // 2e8: goto 2ed
      // 2eb: aconst_null
      // 2ec: astore 2
      // 2ed: aload 2
      // 2ee: astore 6
      // 2f0: aload 2
      // 2f1: ifnonnull 319
      // 2f4: new com/module/bean/Link
      // 2f7: astore 6
      // 2f9: aload 6
      // 2fb: invokespecial com/module/bean/Link.<init> ()V
      // 2fe: aload 6
      // 300: aload 0
      // 301: invokevirtual com/request/result/AssetData.getContentId ()Ljava/lang/String;
      // 304: invokevirtual com/module/bean/Link.setProgramId (Ljava/lang/String;)V
      // 307: aload 8
      // 309: astore 0
      // 30a: aload 3
      // 30b: ifnull 313
      // 30e: aload 3
      // 30f: invokevirtual com/request/result/SimpleProgramList.getContentId ()Ljava/lang/String;
      // 312: astore 0
      // 313: aload 6
      // 315: aload 0
      // 316: invokevirtual com/module/bean/Link.setContentId (Ljava/lang/String;)V
      // 319: aload 6
      // 31b: aload 5
      // 31d: getfield ne/s.a I
      // 320: invokevirtual com/module/bean/Link.setRecordTime (I)V
      // 323: ldc_w l2/g
      // 326: bipush 0
      // 327: anewarray 1179
      // 32a: invokestatic mc/i.e (Ljava/lang/Class;[Ljava/lang/Object;)Ljava/lang/Object;
      // 32d: checkcast l2/g
      // 330: astore 0
      // 331: aload 0
      // 332: ifnull 33d
      // 335: aload 0
      // 336: aload 6
      // 338: invokeinterface l2/g.f (Lcom/module/bean/Link;)V 2
      // 33d: getstatic i2/a.a Li2/a;
      // 340: invokevirtual i2/a.a ()Li2/b;
      // 343: invokevirtual i2/b.y ()Z
      // 346: ifeq 4d7
      // 349: invokestatic k2/b.e ()Ljava/lang/String;
      // 34c: astore 0
      // 34d: aload 0
      // 34e: ldc_w "getEnglishAppName()"
      // 351: invokestatic ne/k.e (Ljava/lang/Object;Ljava/lang/String;)V
      // 354: aload 0
      // 355: ldc_w " "
      // 358: ldc ""
      // 35a: bipush 0
      // 35b: bipush 4
      // 35c: aconst_null
      // 35d: invokestatic ue/k.o (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;
      // 360: astore 2
      // 361: getstatic java/util/Locale.US Ljava/util/Locale;
      // 364: astore 0
      // 365: aload 0
      // 366: ldc_w "US"
      // 369: invokestatic ne/k.e (Ljava/lang/Object;Ljava/lang/String;)V
      // 36c: aload 2
      // 36d: aload 0
      // 36e: invokevirtual java/lang/String.toLowerCase (Ljava/util/Locale;)Ljava/lang/String;
      // 371: astore 6
      // 373: aload 6
      // 375: ldc_w "this as java.lang.String).toLowerCase(locale)"
      // 378: invokestatic ne/k.e (Ljava/lang/Object;Ljava/lang/String;)V
      // 37b: new java/lang/StringBuilder
      // 37e: astore 0
      // 37f: aload 0
      // 380: invokespecial java/lang/StringBuilder.<init> ()V
      // 383: aload 0
      // 384: invokestatic android/os/Environment.getExternalStorageDirectory ()Ljava/io/File;
      // 387: invokevirtual java/io/File.getAbsolutePath ()Ljava/lang/String;
      // 38a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 38d: pop
      // 38e: aload 0
      // 38f: ldc_w "/user_vod.db_"
      // 392: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 395: pop
      // 396: aload 0
      // 397: aload 6
      // 399: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 39c: pop
      // 39d: aload 0
      // 39e: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 3a1: astore 3
      // 3a2: getstatic y9/d.d Ly9/d$a;
      // 3a5: astore 5
      // 3a7: aload 5
      // 3a9: invokevirtual y9/d$a.a ()Landroid/content/Context;
      // 3ac: astore 7
      // 3ae: ldc_w l2/g
      // 3b1: bipush 0
      // 3b2: anewarray 1179
      // 3b5: invokestatic mc/i.e (Ljava/lang/Class;[Ljava/lang/Object;)Ljava/lang/Object;
      // 3b8: checkcast l2/g
      // 3bb: astore 0
      // 3bc: aload 0
      // 3bd: ifnull 3cd
      // 3c0: aload 0
      // 3c1: invokeinterface l2/g.a ()Ljava/lang/String; 1
      // 3c6: astore 2
      // 3c7: aload 2
      // 3c8: astore 0
      // 3c9: aload 2
      // 3ca: ifnonnull 3d0
      // 3cd: ldc ""
      // 3cf: astore 0
      // 3d0: aload 7
      // 3d2: aload 0
      // 3d3: invokevirtual android/content/Context.getDatabasePath (Ljava/lang/String;)Ljava/io/File;
      // 3d6: invokevirtual java/io/File.getPath ()Ljava/lang/String;
      // 3d9: astore 8
      // 3db: new java/lang/StringBuilder
      // 3de: astore 0
      // 3df: aload 0
      // 3e0: invokespecial java/lang/StringBuilder.<init> ()V
      // 3e3: aload 0
      // 3e4: invokestatic android/os/Environment.getExternalStorageDirectory ()Ljava/io/File;
      // 3e7: invokevirtual java/io/File.getAbsolutePath ()Ljava/lang/String;
      // 3ea: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 3ed: pop
      // 3ee: aload 0
      // 3ef: ldc_w "/user_vod.db-shm_"
      // 3f2: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 3f5: pop
      // 3f6: aload 0
      // 3f7: aload 6
      // 3f9: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 3fc: pop
      // 3fd: aload 0
      // 3fe: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 401: astore 0
      // 402: aload 5
      // 404: invokevirtual y9/d$a.a ()Landroid/content/Context;
      // 407: ldc_w "user_vod.db-shm"
      // 40a: invokevirtual android/content/Context.getDatabasePath (Ljava/lang/String;)Ljava/io/File;
      // 40d: invokevirtual java/io/File.getPath ()Ljava/lang/String;
      // 410: astore 7
      // 412: new java/lang/StringBuilder
      // 415: astore 2
      // 416: aload 2
      // 417: invokespecial java/lang/StringBuilder.<init> ()V
      // 41a: aload 2
      // 41b: invokestatic android/os/Environment.getExternalStorageDirectory ()Ljava/io/File;
      // 41e: invokevirtual java/io/File.getAbsolutePath ()Ljava/lang/String;
      // 421: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 424: pop
      // 425: aload 2
      // 426: ldc_w "/user_vod.db-wal_"
      // 429: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 42c: pop
      // 42d: aload 2
      // 42e: aload 6
      // 430: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 433: pop
      // 434: aload 2
      // 435: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 438: astore 2
      // 439: aload 5
      // 43b: invokevirtual y9/d$a.a ()Landroid/content/Context;
      // 43e: ldc_w "user_vod.db-wal"
      // 441: invokevirtual android/content/Context.getDatabasePath (Ljava/lang/String;)Ljava/io/File;
      // 444: invokevirtual java/io/File.getPath ()Ljava/lang/String;
      // 447: astore 5
      // 449: ldc_w l2/g
      // 44c: bipush 0
      // 44d: anewarray 1179
      // 450: invokestatic mc/i.e (Ljava/lang/Class;[Ljava/lang/Object;)Ljava/lang/Object;
      // 453: checkcast l2/g
      // 456: astore 6
      // 458: aload 6
      // 45a: ifnull 46f
      // 45d: aload 8
      // 45f: ldc_w "oldPath"
      // 462: invokestatic ne/k.e (Ljava/lang/Object;Ljava/lang/String;)V
      // 465: aload 6
      // 467: aload 8
      // 469: aload 3
      // 46a: invokeinterface l2/g.d (Ljava/lang/String;Ljava/lang/String;)V 3
      // 46f: new java/io/File
      // 472: astore 3
      // 473: aload 3
      // 474: aload 7
      // 476: invokespecial java/io/File.<init> (Ljava/lang/String;)V
      // 479: aload 3
      // 47a: invokevirtual java/io/File.exists ()Z
      // 47d: ifeq 4a3
      // 480: ldc_w l2/g
      // 483: bipush 0
      // 484: anewarray 1179
      // 487: invokestatic mc/i.e (Ljava/lang/Class;[Ljava/lang/Object;)Ljava/lang/Object;
      // 48a: checkcast l2/g
      // 48d: astore 3
      // 48e: aload 3
      // 48f: ifnull 4a3
      // 492: aload 7
      // 494: ldc_w "oldPath1"
      // 497: invokestatic ne/k.e (Ljava/lang/Object;Ljava/lang/String;)V
      // 49a: aload 3
      // 49b: aload 7
      // 49d: aload 0
      // 49e: invokeinterface l2/g.d (Ljava/lang/String;Ljava/lang/String;)V 3
      // 4a3: new java/io/File
      // 4a6: astore 0
      // 4a7: aload 0
      // 4a8: aload 5
      // 4aa: invokespecial java/io/File.<init> (Ljava/lang/String;)V
      // 4ad: aload 0
      // 4ae: invokevirtual java/io/File.exists ()Z
      // 4b1: ifeq 4d7
      // 4b4: ldc_w l2/g
      // 4b7: bipush 0
      // 4b8: anewarray 1179
      // 4bb: invokestatic mc/i.e (Ljava/lang/Class;[Ljava/lang/Object;)Ljava/lang/Object;
      // 4be: checkcast l2/g
      // 4c1: astore 0
      // 4c2: aload 0
      // 4c3: ifnull 4d7
      // 4c6: aload 5
      // 4c8: ldc_w "oldPath2"
      // 4cb: invokestatic ne/k.e (Ljava/lang/Object;Ljava/lang/String;)V
      // 4ce: aload 0
      // 4cf: aload 5
      // 4d1: aload 2
      // 4d2: invokeinterface l2/g.d (Ljava/lang/String;Ljava/lang/String;)V 3
      // 4d7: getstatic be/x.a Lbe/x;
      // 4da: astore 0
      // 4db: ldc ud/n1
      // 4dd: monitorexit
      // 4de: goto 4e7
      // 4e1: astore 0
      // 4e2: ldc ud/n1
      // 4e4: monitorexit
      // 4e5: aload 0
      // 4e6: athrow
      // 4e7: return
      // try (13 -> 19): 571 null
      // try (23 -> 30): 571 null
      // try (37 -> 49): 571 null
      // try (49 -> 72): 571 null
      // try (74 -> 78): 571 null
      // try (81 -> 91): 571 null
      // try (93 -> 96): 571 null
      // try (99 -> 120): 571 null
      // try (126 -> 134): 571 null
      // try (136 -> 139): 571 null
      // try (145 -> 149): 571 null
      // try (155 -> 162): 571 null
      // try (164 -> 167): 571 null
      // try (173 -> 177): 571 null
      // try (179 -> 182): 571 null
      // try (185 -> 191): 571 null
      // try (193 -> 196): 571 null
      // try (202 -> 206): 571 null
      // try (210 -> 213): 571 null
      // try (216 -> 222): 571 null
      // try (224 -> 227): 571 null
      // try (233 -> 237): 571 null
      // try (239 -> 242): 571 null
      // try (245 -> 251): 571 null
      // try (253 -> 256): 571 null
      // try (262 -> 266): 571 null
      // try (270 -> 273): 571 null
      // try (273 -> 279): 571 null
      // try (281 -> 284): 571 null
      // try (290 -> 294): 571 null
      // try (300 -> 309): 571 null
      // try (311 -> 314): 571 null
      // try (314 -> 320): 571 null
      // try (324 -> 327): 571 null
      // try (333 -> 337): 571 null
      // try (344 -> 352): 571 null
      // try (356 -> 359): 571 null
      // try (359 -> 362): 571 null
      // try (362 -> 372): 571 null
      // try (374 -> 377): 571 null
      // try (377 -> 437): 571 null
      // try (439 -> 442): 571 null
      // try (448 -> 511): 571 null
      // try (513 -> 520): 571 null
      // try (520 -> 534): 571 null
      // try (536 -> 543): 571 null
      // try (543 -> 557): 571 null
      // try (559 -> 566): 571 null
      // try (566 -> 568): 571 null
   }

   private final void Sb() {
      if (!this.H0) {
         ne.u var2 = new ne.u();
         AssetData var1 = this.A0;
         String var3;
         if (var1 != null) {
            if (var1 != null) {
               var3 = var1.getContentId();
            } else {
               var3 = null;
            }
         } else {
            var3 = this.D0;
         }

         var2.a = var3;
         if (var3 != null) {
            u2.g.c("delete album", new y0(var2), false);
         }
      }
   }

   private final void Sc(boolean var1) {
      ed.d var8 = this.z1;
      Object var9 = null;
      ed.d var7 = var8;
      if (var8 == null) {
         ne.k.r("mVideoView");
         var7 = null;
      }

      if (!var7.r()) {
         var8 = this.z1;
         var7 = var8;
         if (var8 == null) {
            ne.k.r("mVideoView");
            var7 = null;
         }

         var7.v();
         ((MFInfoBar)this.ua(R$id.mInfoBar)).setStatus(3);
      }

      long var3;
      if (var1) {
         var8 = this.z1;
         var7 = var8;
         if (var8 == null) {
            ne.k.r("mVideoView");
            var7 = null;
         }

         var3 = var7.getCurrentProgress() + 10000;
      } else {
         var8 = this.z1;
         var7 = var8;
         if (var8 == null) {
            ne.k.r("mVideoView");
            var7 = null;
         }

         var3 = var7.getCurrentProgress() - 10000;
      }

      var8 = this.z1;
      var7 = var8;
      if (var8 == null) {
         ne.k.r("mVideoView");
         var7 = null;
      }

      ed.d var10 = this.z1;
      var8 = var10;
      if (var10 == null) {
         ne.k.r("mVideoView");
         var8 = null;
      }

      long var5;
      if (var3 >= var8.getDuration()) {
         var5 = var3 - 1000;
      } else {
         var5 = var3;
      }

      var7.w(var5);
      var7 = this.z1;
      if (var7 == null) {
         ne.k.r("mVideoView");
         var7 = (ed.d)var9;
      }

      int var2;
      if (var3 >= var7.getDuration()) {
         var2 = (int)var3 - 1000;
      } else {
         var2 = (int)var3;
      }

      this.yd(var2);
   }

   private static final void Tb(ne.u param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
      //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
      //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
      //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
      //   at java.base/java.util.Objects.checkIndex(Objects.java:385)
      //   at java.base/java.util.ArrayList.remove(ArrayList.java:551)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.removeExceptionInstructionsEx(FinallyProcessor.java:1065)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.verifyFinallyEx(FinallyProcessor.java:566)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:90)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:185)
      //
      // Bytecode:
      // 000: aload 0
      // 001: ldc_w "$targetContentId"
      // 004: invokestatic ne/k.f (Ljava/lang/Object;Ljava/lang/String;)V
      // 007: ldc ud/n1
      // 009: monitorenter
      // 00a: ldc_w l2/g
      // 00d: bipush 0
      // 00e: anewarray 1179
      // 011: invokestatic mc/i.e (Ljava/lang/Class;[Ljava/lang/Object;)Ljava/lang/Object;
      // 014: checkcast l2/g
      // 017: astore 1
      // 018: aload 1
      // 019: ifnull 02f
      // 01c: aload 1
      // 01d: getstatic fa/d.a Lfa/d;
      // 020: invokevirtual fa/d.x0 ()I
      // 023: aload 0
      // 024: getfield ne/u.a Ljava/lang/Object;
      // 027: checkcast java/lang/String
      // 02a: invokeinterface l2/g.b (ILjava/lang/String;)V 3
      // 02f: getstatic i2/a.a Li2/a;
      // 032: invokevirtual i2/a.a ()Li2/b;
      // 035: invokevirtual i2/b.y ()Z
      // 038: ifeq 1be
      // 03b: invokestatic k2/b.e ()Ljava/lang/String;
      // 03e: astore 0
      // 03f: aload 0
      // 040: ldc_w "getEnglishAppName()"
      // 043: invokestatic ne/k.e (Ljava/lang/Object;Ljava/lang/String;)V
      // 046: aload 0
      // 047: ldc_w " "
      // 04a: ldc ""
      // 04c: bipush 0
      // 04d: bipush 4
      // 04e: aconst_null
      // 04f: invokestatic ue/k.o (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;
      // 052: astore 0
      // 053: getstatic java/util/Locale.US Ljava/util/Locale;
      // 056: astore 1
      // 057: aload 1
      // 058: ldc_w "US"
      // 05b: invokestatic ne/k.e (Ljava/lang/Object;Ljava/lang/String;)V
      // 05e: aload 0
      // 05f: aload 1
      // 060: invokevirtual java/lang/String.toLowerCase (Ljava/util/Locale;)Ljava/lang/String;
      // 063: astore 3
      // 064: aload 3
      // 065: ldc_w "this as java.lang.String).toLowerCase(locale)"
      // 068: invokestatic ne/k.e (Ljava/lang/Object;Ljava/lang/String;)V
      // 06b: new java/lang/StringBuilder
      // 06e: astore 0
      // 06f: aload 0
      // 070: invokespecial java/lang/StringBuilder.<init> ()V
      // 073: aload 0
      // 074: invokestatic android/os/Environment.getExternalStorageDirectory ()Ljava/io/File;
      // 077: invokevirtual java/io/File.getAbsolutePath ()Ljava/lang/String;
      // 07a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 07d: pop
      // 07e: aload 0
      // 07f: ldc_w "/user_vod.db_"
      // 082: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 085: pop
      // 086: aload 0
      // 087: aload 3
      // 088: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 08b: pop
      // 08c: aload 0
      // 08d: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 090: astore 2
      // 091: getstatic y9/d.d Ly9/d$a;
      // 094: astore 4
      // 096: aload 4
      // 098: invokevirtual y9/d$a.a ()Landroid/content/Context;
      // 09b: astore 5
      // 09d: ldc_w l2/g
      // 0a0: bipush 0
      // 0a1: anewarray 1179
      // 0a4: invokestatic mc/i.e (Ljava/lang/Class;[Ljava/lang/Object;)Ljava/lang/Object;
      // 0a7: checkcast l2/g
      // 0aa: astore 0
      // 0ab: aload 0
      // 0ac: ifnull 0bc
      // 0af: aload 0
      // 0b0: invokeinterface l2/g.a ()Ljava/lang/String; 1
      // 0b5: astore 1
      // 0b6: aload 1
      // 0b7: astore 0
      // 0b8: aload 1
      // 0b9: ifnonnull 0bf
      // 0bc: ldc ""
      // 0be: astore 0
      // 0bf: aload 5
      // 0c1: aload 0
      // 0c2: invokevirtual android/content/Context.getDatabasePath (Ljava/lang/String;)Ljava/io/File;
      // 0c5: invokevirtual java/io/File.getPath ()Ljava/lang/String;
      // 0c8: astore 6
      // 0ca: new java/lang/StringBuilder
      // 0cd: astore 0
      // 0ce: aload 0
      // 0cf: invokespecial java/lang/StringBuilder.<init> ()V
      // 0d2: aload 0
      // 0d3: invokestatic android/os/Environment.getExternalStorageDirectory ()Ljava/io/File;
      // 0d6: invokevirtual java/io/File.getAbsolutePath ()Ljava/lang/String;
      // 0d9: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0dc: pop
      // 0dd: aload 0
      // 0de: ldc_w "/user_vod.db-shm_"
      // 0e1: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0e4: pop
      // 0e5: aload 0
      // 0e6: aload 3
      // 0e7: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0ea: pop
      // 0eb: aload 0
      // 0ec: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 0ef: astore 5
      // 0f1: aload 4
      // 0f3: invokevirtual y9/d$a.a ()Landroid/content/Context;
      // 0f6: ldc_w "user_vod.db-shm"
      // 0f9: invokevirtual android/content/Context.getDatabasePath (Ljava/lang/String;)Ljava/io/File;
      // 0fc: invokevirtual java/io/File.getPath ()Ljava/lang/String;
      // 0ff: astore 0
      // 100: new java/lang/StringBuilder
      // 103: astore 1
      // 104: aload 1
      // 105: invokespecial java/lang/StringBuilder.<init> ()V
      // 108: aload 1
      // 109: invokestatic android/os/Environment.getExternalStorageDirectory ()Ljava/io/File;
      // 10c: invokevirtual java/io/File.getAbsolutePath ()Ljava/lang/String;
      // 10f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 112: pop
      // 113: aload 1
      // 114: ldc_w "/user_vod.db-wal_"
      // 117: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 11a: pop
      // 11b: aload 1
      // 11c: aload 3
      // 11d: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 120: pop
      // 121: aload 1
      // 122: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 125: astore 1
      // 126: aload 4
      // 128: invokevirtual y9/d$a.a ()Landroid/content/Context;
      // 12b: ldc_w "user_vod.db-wal"
      // 12e: invokevirtual android/content/Context.getDatabasePath (Ljava/lang/String;)Ljava/io/File;
      // 131: invokevirtual java/io/File.getPath ()Ljava/lang/String;
      // 134: astore 3
      // 135: ldc_w l2/g
      // 138: bipush 0
      // 139: anewarray 1179
      // 13c: invokestatic mc/i.e (Ljava/lang/Class;[Ljava/lang/Object;)Ljava/lang/Object;
      // 13f: checkcast l2/g
      // 142: astore 4
      // 144: aload 4
      // 146: ifnull 15b
      // 149: aload 6
      // 14b: ldc_w "oldPath"
      // 14e: invokestatic ne/k.e (Ljava/lang/Object;Ljava/lang/String;)V
      // 151: aload 4
      // 153: aload 6
      // 155: aload 2
      // 156: invokeinterface l2/g.d (Ljava/lang/String;Ljava/lang/String;)V 3
      // 15b: new java/io/File
      // 15e: astore 2
      // 15f: aload 2
      // 160: aload 0
      // 161: invokespecial java/io/File.<init> (Ljava/lang/String;)V
      // 164: aload 2
      // 165: invokevirtual java/io/File.exists ()Z
      // 168: ifeq 18d
      // 16b: ldc_w l2/g
      // 16e: bipush 0
      // 16f: anewarray 1179
      // 172: invokestatic mc/i.e (Ljava/lang/Class;[Ljava/lang/Object;)Ljava/lang/Object;
      // 175: checkcast l2/g
      // 178: astore 2
      // 179: aload 2
      // 17a: ifnull 18d
      // 17d: aload 0
      // 17e: ldc_w "oldPath1"
      // 181: invokestatic ne/k.e (Ljava/lang/Object;Ljava/lang/String;)V
      // 184: aload 2
      // 185: aload 0
      // 186: aload 5
      // 188: invokeinterface l2/g.d (Ljava/lang/String;Ljava/lang/String;)V 3
      // 18d: new java/io/File
      // 190: astore 0
      // 191: aload 0
      // 192: aload 3
      // 193: invokespecial java/io/File.<init> (Ljava/lang/String;)V
      // 196: aload 0
      // 197: invokevirtual java/io/File.exists ()Z
      // 19a: ifeq 1be
      // 19d: ldc_w l2/g
      // 1a0: bipush 0
      // 1a1: anewarray 1179
      // 1a4: invokestatic mc/i.e (Ljava/lang/Class;[Ljava/lang/Object;)Ljava/lang/Object;
      // 1a7: checkcast l2/g
      // 1aa: astore 0
      // 1ab: aload 0
      // 1ac: ifnull 1be
      // 1af: aload 3
      // 1b0: ldc_w "oldPath2"
      // 1b3: invokestatic ne/k.e (Ljava/lang/Object;Ljava/lang/String;)V
      // 1b6: aload 0
      // 1b7: aload 3
      // 1b8: aload 1
      // 1b9: invokeinterface l2/g.d (Ljava/lang/String;Ljava/lang/String;)V 3
      // 1be: getstatic be/x.a Lbe/x;
      // 1c1: astore 0
      // 1c2: ldc ud/n1
      // 1c4: monitorexit
      // 1c5: return
      // 1c6: astore 0
      // 1c7: ldc ud/n1
      // 1c9: monitorexit
      // 1ca: aload 0
      // 1cb: athrow
      // try (5 -> 11): 214 null
      // try (13 -> 20): 214 null
      // try (20 -> 80): 214 null
      // try (82 -> 85): 214 null
      // try (91 -> 154): 214 null
      // try (156 -> 163): 214 null
      // try (163 -> 177): 214 null
      // try (179 -> 186): 214 null
      // try (186 -> 200): 214 null
      // try (202 -> 209): 214 null
      // try (209 -> 211): 214 null
   }

   private final boolean Ub(int var1) {
      boolean var2 = rb.a.e(this.m1);
      boolean var3 = false;
      if (var2) {
         return false;
      }

      List var4 = this.m1;
      SubTitleItemData var7;
      if (var4 != null) {
         var7 = (SubTitleItemData)ce.j.t(var4, var1);
      } else {
         var7 = null;
      }

      var2 = var3;
      if (var7 != null) {
         var4 = var7.getFile();
         var2 = var3;
         if (var4 != null) {
            Iterator var9 = var4.iterator();

            while (true) {
               var2 = var3;
               if (!var9.hasNext()) {
                  break;
               }

               SubTitleFileList var5 = (SubTitleFileList)var9.next();
               if (ne.k.a(var5.getFileType(), "srt")) {
                  var2 = var3;
                  if (var5.getDownloadFinished()) {
                     var2 = var3;
                     if (var5.getDownloadError()) {
                        var2 = true;
                     }
                  }
                  break;
               }
            }
         }
      }

      return var2;
   }

   private final void Uc() {
      int var2 = this.E1.size();

      for (int var1 = 0; var1 < var2; var1++) {
         String var4 = this.y0;
         StringBuilder var3 = new StringBuilder();
         var3.append("setDefaultLandQuality:");
         var3.append(this.F1.getQualityValue());
         h2.b.b(var4, var3.toString());
         if (ne.k.a(((VodQualityBean)this.E1.get(var1)).getQualityValue(), this.F1.getQualityValue())) {
            String var5 = this.y0;
            StringBuilder var6 = new StringBuilder();
            var6.append("setDefaultLandQuality:position");
            var6.append(var1);
            h2.b.b(var5, var6.toString());
            ((MFInfoBar)this.ua(R$id.mInfoBar)).setQualitySelection(var1);
         }
      }
   }

   private final void Vb() {
      this.Oc();
   }

   private final void Vc() {
      int var1 = vd.b.a.a();
      QualityBean var2;
      if (var1 != 1) {
         if (var1 != 2) {
            if (var1 != 3) {
               var2 = QualityBeanKt.getQUALITY_FHD();
            } else {
               var2 = QualityBeanKt.getQUALITY_FHD();
            }
         } else {
            var2 = QualityBeanKt.getQUALITY_HD();
         }
      } else {
         var2 = QualityBeanKt.getQUALITY_SD();
      }

      this.F1 = var2;
   }

   private final void Wc() {
      if (this.A0 != null) {
         MFInfoBar var2 = (MFInfoBar)this.ua(R$id.mInfoBar);
         ne.k.e(var2, "mInfoBar");
         AssetData var3 = this.A0;
         ne.k.c(var3);
         MFInfoBar.v0(var2, var3, this.G0, this.E0, false, 8, null);
         this.gd();
         this.kd();
      }

      int var1 = R$id.mInfoBar;
      ((MFInfoBar)this.ua(var1)).setSettingFunctionListener(this);
      ((MFInfoBar)this.ua(var1)).setOnPlayMenuCallback(this);
   }

   private final bc.l2 Xb() {
      return (bc.l2)this.L1.getValue();
   }

   private final void Xc(int var1) {
      if (var1 != -1) {
         xa.m1.a.H("fullScreen", ((VodQualityBean)this.E1.get(var1)).getQualityValue());
         if (!ne.k.a(this.F1.getQualityValue(), ((VodQualityBean)this.E1.get(var1)).getQualityValue())) {
            if (!((VodQualityBean)this.E1.get(var1)).isAuth()) {
               if (!cc.m0.a.N()) {
                  xa.p1.g(this.J6(), this.j7(R$string.play_not_vip));
               } else {
                  xa.p1.h(this.J6(), this.j7(R$string.vod_detail_un_support_quality));
               }
            } else {
               ((MFInfoBar)this.ua(R$id.mInfoBar)).setStatus(11);
            }

            if (!this.Kd(this.E1, var1)) {
               ((MFInfoBar)this.ua(R$id.mInfoBar)).setStatus(9);
            }
         }
      }
   }

   private final bb.g Yb() {
      return (bb.g)this.t1.getValue();
   }

   private final void cd() {
      this.Yb().g();
      td.h var2 = this.w1;
      if (var2 != null) {
         var2.p9();
      }

      int var1;
      label34: {
         this.Pc(true);
         AssetData var5 = this.A0;
         if (var5 != null) {
            List var6 = var5.getSimpleProgramList();
            if (var6 != null) {
               var1 = var6.size();
               break label34;
            }
         }

         var1 = 0;
      }

      if (var1 > 1 && this.G0 < var1 - 1) {
         ((MFInfoBar)this.ua(R$id.mInfoBar)).setLoadingNext(true);
         this.Cc(this.G0 + 1, true);
      } else {
         this.g1 = true;
         this.N1 = true;
         var1 = R$id.mInfoBar;
         ((MFInfoBar)this.ua(var1)).setStatus(2);
         ed.d var3 = this.z1;
         ed.d var7 = var3;
         if (var3 == null) {
            ne.k.r("mVideoView");
            var7 = null;
         }

         var7.u();
         if (this.O0 && this.C6() instanceof VodDetailsActivity) {
            ((MFInfoBar)this.ua(var1)).U();
            ((MFInfoBar)this.ua(var1)).setSettingVisibility(false);
            androidx.fragment.app.e var8 = this.C6();
            ne.k.d(var8, "null cannot be cast to non-null type com.vod.ui.activity.VodDetailsActivity");
            ((VodDetailsActivity)var8).P6();
            ((MFInfoBar)this.ua(var1)).J0();
         }

         this.b1 = false;
      }
   }

   private final void dd(HashMap var1) {
      ArrayList var3 = new ArrayList();
      if (var1.containsKey("480p")) {
         Object var4 = var1.get("480p");
         ne.k.c(var4);
         List var9 = ((TotalMovieListItem)var4).getMovieList();
         boolean var2;
         if (var9 != null && !var9.isEmpty()) {
            var2 = false;
         } else {
            var2 = true;
         }

         if (!var2) {
            var3.add(new VodQualityBean("480P", "480p", false, true));
         } else {
            var3.add(new VodQualityBean("480P", "480p", false, false));
         }
      }

      if (var1.containsKey("720p")) {
         Object var10 = var1.get("720p");
         ne.k.c(var10);
         List var11 = ((TotalMovieListItem)var10).getMovieList();
         boolean var7;
         if (var11 != null && !var11.isEmpty()) {
            var7 = false;
         } else {
            var7 = true;
         }

         if (!var7) {
            var3.add(new VodQualityBean("720P", "720p", true, true));
         } else {
            var3.add(new VodQualityBean("720P", "720p", true, false));
         }
      }

      if (var1.containsKey("1080p")) {
         Object var5 = var1.get("1080p");
         ne.k.c(var5);
         List var6 = ((TotalMovieListItem)var5).getMovieList();
         boolean var8;
         if (var6 != null && !var6.isEmpty()) {
            var8 = false;
         } else {
            var8 = true;
         }

         if (!var8) {
            var3.add(new VodQualityBean("1080P", "1080p", true, true));
         } else {
            var3.add(new VodQualityBean("1080P", "1080p", true, false));
         }
      }

      this.E1.clear();
      this.E1.addAll(var3);
      if (i2.a.a.a().F() && this.E1.isEmpty() ^ true) {
         ((MFInfoBar)this.ua(R$id.mInfoBar)).setQualityData(this.E1);
         this.Uc();
      }
   }

   private final void ec(List var1, String var2) {
      ((TextView)this.ua(R$id.mTvSubtitle)).setText("");
      this.Bd(var1, var2);
      this.Md(var1, var2);
   }

   private final void ed() {
      if (this.J6() != null) {
         androidx.fragment.app.e var2 = this.C6();
         boolean var1;
         if (var2 != null) {
            var1 = var2.isFinishing();
         } else {
            var1 = true;
         }

         if (!var1) {
            ((TextView)this.ua(R$id.mTvSubtitle)).setText("");
            this.Yb().q();
            if (!this.o1) {
               return;
            }

            List var3 = this.m1;
            if (var3 != null) {
               SubTitleItemData var4 = (SubTitleItemData)ce.j.t(var3, this.n1);
               if (var4 != null) {
                  this.Yb().o(0L, new g1(this, var4));
               }
            }
         }
      }
   }

   private final void fc(DefinitionBean var1) {
      AudioInfoUtil var4 = AudioInfoUtil.INSTANCE;
      RecordAudioInfoBean var3 = var4.getAduioRecord(this.a1);
      SourceBean var2 = var1.getSourceList().get(var1.getSelectSourceIndex());
      var2 = var1.getSelectSource();
      if (var3 != null
         && var3.getSourceIndex() < var1.getSourceList().size()
         && var3.getAudioIndex() < var1.getSourceList().get(var3.getSourceIndex()).getAudioInfoList().size()
         && ne.k.a(var3.getAudio(), var1.getSourceList().get(var3.getSourceIndex()).getAudioInfoList().get(var3.getAudioIndex()).getLanguage())) {
         var1.setSelectSourceIndex(var3.getSourceIndex());
         var1.getSelectSource().setSelectAudio(var3.getAudioIndex());
         var4.putRealAudioMap(this.a1, var3.getAudio());
      } else {
         StringBuilder var6 = new StringBuilder();
         var6.append("mSubAndAudioAlbum:");
         var6.append(this.H1);
         h2.b.b("selectAudio", var6.toString());
         if (this.H1 == null) {
            Observable.create(new q0(this)).compose(u2.f.b()).subscribe(new r0(new n1$c(this, var2, var1)), new io.reactivex.functions.Consumer() { public void accept(Object x) { Q9(n1$d.a, x); } });
         } else {
            this.cc(var2.getAudioTag(), var1);
         }
      }
   }

   private static final void fd(n1 var0, SubTitleItemData var1) {
      ne.k.f(var0, "this$0");
      ne.k.f(var1, "$it");
      bb.g var3 = var0.Yb();
      Context var2 = var0.M8();
      ne.k.e(var2, "requireContext()");
      var3.m(var2, var0.Z0, var1, be.t.a(Boolean.FALSE, ""));
      zd(var0, 0, 1, null);
   }

   private static final void gc(n1 var0, ObservableEmitter var1) {
      ne.k.f(var0, "this$0");
      ne.k.f(var1, "it");
      l2.g var2 = (l2.g)mc.i.e(l2.g.class);
      Object var3 = null;
      Album var5;
      if (var2 != null) {
         var5 = var2.g(var0.a1, fa.d.a.x0());
      } else {
         var5 = null;
      }

      if (var5 != null) {
         var0.H1 = var5;
         StringBuilder var6 = new StringBuilder();
         var6.append("mSubAndAudioAlbum:");
         var6.append(var0.H1);
         h2.b.b("selectAudio", var6.toString());
      }

      Album var7 = var0.H1;
      String var4 = (String)var3;
      if (var7 != null) {
         var4 = var7.getRealAudio();
      }

      String var8 = var4;
      if (var4 == null) {
         var8 = "";
      }

      var1.onNext(var8);
   }

   private static final void hc(me.l var0, Object var1) {
      ne.k.f(var0, "$tmp0");
      var0.f(var1);
   }

   private static final void hd(n1 var0, ObservableEmitter var1) {
      AudioInfoUtil var5;
      String var7;
      label42: {
         ne.k.f(var0, "this$0");
         ne.k.f(var1, "it");
         var5 = AudioInfoUtil.INSTANCE;
         AssetData var3 = var0.A0;
         if (var3 != null) {
            String var4 = var3.getContentId();
            var7 = var4;
            if (var4 != null) {
               break label42;
            }
         }

         var7 = "";
      }

      Integer var8 = var5.getSubtitleColor(var7);
      int var2;
      if (var8 != null) {
         var2 = var8;
      } else {
         var2 = -1;
      }

      var0.q1 = var2;
      if (var2 == -1) {
         l2.g var9 = (l2.g)mc.i.e(l2.g.class);
         Album var10;
         if (var9 != null) {
            var10 = var9.g(var0.a1, fa.d.a.x0());
         } else {
            var10 = null;
         }

         if (var10 != null) {
            StringBuilder var11 = new StringBuilder();
            var11.append("mSubAndAudioAlbum:");
            var11.append(var0.H1);
            h2.b.b("selectAudio", var11.toString());
            var0.H1 = var10;
         }

         if (var10 != null) {
            var2 = var10.getSubStyle();
         } else {
            var2 = -1;
         }

         var0.q1 = var2;
         if (var2 != -1 && var2 != 0) {
            var5.putSubtitleColor(var0.a1, var2);
         } else {
            var0.q1 = ((Number)xa.i1.b.d().f("key_setting_subtitle_color", 2)).intValue();
         }
      }

      var1.onNext(var0.q1);
   }

   private static final void ic(me.l var0, Object var1) {
      ne.k.f(var0, "$tmp0");
      var0.f(var1);
   }

   private static final void id(me.l var0, Object var1) {
      ne.k.f(var0, "$tmp0");
      var0.f(var1);
   }

   private static final void jd(me.l var0, Object var1) {
      ne.k.f(var0, "$tmp0");
      var0.f(var1);
   }

   private final void kc() {
      int var1 = xa.e1.a.c(((Number)xa.i1.b.d().f("play_ratio", 0)).intValue());
      ed.d var3 = this.z1;
      ed.d var2 = var3;
      if (var3 == null) {
         ne.k.r("mVideoView");
         var2 = null;
      }

      var2.setAspectRatio(var1);
   }

   private final void lc() {
      this.z1 = new ed.d(this.M8());
      AutoFrameLayout.a var5 = new AutoFrameLayout.a(-1, -1);
      var5.gravity = 17;
      ed.d var4 = this.z1;
      ed.d var3 = var4;
      if (var4 == null) {
         ne.k.r("mVideoView");
         var3 = null;
      }

      var3.setLayoutParams(var5);
      int var1 = R$id.mFlRoot;
      AutoFrameLayout var6 = (AutoFrameLayout)this.ua(var1);
      Resources var9 = this.d7();
      int var2 = R$color.color_000000;
      var6.setBackgroundColor(var9.getColor(var2));
      var4 = this.z1;
      var3 = var4;
      if (var4 == null) {
         ne.k.r("mVideoView");
         var3 = null;
      }

      var3.setBackgroundColor(this.d7().getColor(var2));
      AutoFrameLayout var12 = (AutoFrameLayout)this.ua(var1);
      var4 = this.z1;
      var3 = var4;
      if (var4 == null) {
         ne.k.r("mVideoView");
         var3 = null;
      }

      var12.addView(var3, 0);
      ((AutoFrameLayout)this.ua(var1)).setOnClickListener(new l1(this));
      this.Mc();
      oc(this, false, 1, null);
   }

   private static final void ld(n1 var0, ObservableEmitter var1) {
      AudioInfoUtil var5;
      String var7;
      label42: {
         ne.k.f(var0, "this$0");
         ne.k.f(var1, "it");
         var5 = AudioInfoUtil.INSTANCE;
         AssetData var3 = var0.A0;
         if (var3 != null) {
            String var4 = var3.getContentId();
            var7 = var4;
            if (var4 != null) {
               break label42;
            }
         }

         var7 = "";
      }

      Integer var8 = var5.getSubtitleSize(var7);
      int var2;
      if (var8 != null) {
         var2 = var8;
      } else {
         var2 = -1;
      }

      var0.p1 = var2;
      if (var2 == -1) {
         l2.g var9 = (l2.g)mc.i.e(l2.g.class);
         Album var10;
         if (var9 != null) {
            var10 = var9.g(var0.a1, fa.d.a.x0());
         } else {
            var10 = null;
         }

         if (var10 != null) {
            var0.H1 = var10;
         }

         if (var10 != null) {
            var2 = var10.getSubSize();
         } else {
            var2 = -1;
         }

         var0.p1 = var2;
         if (var2 != -1 && var2 != 0) {
            var5.putSubtitleSize(var0.a1, var2);
         } else {
            var0.p1 = ((Number)xa.i1.b.d().f("key_setting_subtitle_size", 1)).intValue();
         }
      }

      var1.onNext(var0.p1);
   }

   private static final void mc(n1 var0, View var1) {
      ne.k.f(var0, "this$0");
      int var2 = R$id.mInfoBar;
      if (((MFInfoBar)var0.ua(var2)).m0()) {
         ((MFInfoBar)var0.ua(var2)).setSettingVisibility(false);
      } else if (((MFInfoBar)var0.ua(var2)).l0()) {
         ((MFInfoBar)var0.ua(var2)).U();
      } else {
         ((MFInfoBar)var0.ua(var2)).A0();
      }
   }

   private static final void md(me.l var0, Object var1) {
      ne.k.f(var0, "$tmp0");
      var0.f(var1);
   }

   private final void nc(boolean var1) {
      ed.d var4 = this.z1;
      Object var3 = null;
      ed.d var2 = var4;
      if (var4 == null) {
         ne.k.r("mVideoView");
         var2 = null;
      }

      var2.setPlayerListener(this);
      ((MFInfoBar)this.ua(R$id.mInfoBar)).setOnSeekBarSeekListener(this.O1);
      if (var1) {
         var2 = this.z1;
         if (var2 == null) {
            ne.k.r("mVideoView");
            var2 = (ed.d)var3;
         }

         var2.setAspectRatio(0);
      }
   }

   private static final void nd(me.l var0, Object var1) {
      ne.k.f(var0, "$tmp0");
      var0.f(var1);
   }

   private final void pd() {
      ImageView var1 = new ImageView(this.J6());
      this.N0 = var1;
      ne.k.c(var1);
      var1.setImageResource(R$mipmap.vod_icon_tag_ts);
      LayoutParams var2 = new LayoutParams(zd.b.j(51), zd.b.g(52));
      var2.gravity = 5;
      ((AutoFrameLayout)this.ua(R$id.mFlRoot)).addView(this.N0, var2);
   }

   private static final void qc(HashMap var0, ne.u var1, ne.u var2, n1 var3, ArrayList var4, ne.u var5, ne.u var6, List var7, ObservableEmitter var8) {
      ne.k.f(var0, "$map");
      ne.k.f(var1, "$sourceBeanList");
      ne.k.f(var2, "$playVODResultDataItem");
      ne.k.f(var3, "this$0");
      ne.k.f(var4, "$mediaList");
      ne.k.f(var5, "$audioInfoBeanList");
      ne.k.f(var6, "$audioTag");
      ne.k.f(var7, "$cdnTagList");
      ne.k.f(var8, "it");
      Iterator var23 = var0.entrySet().iterator();

      while (var23.hasNext()) {
         Entry var12 = (Entry)var23.next();
         String var19 = (String)var12.getKey();
         TotalMovieListItem var20 = (TotalMovieListItem)var12.getValue();
         var1.a = new ArrayList();
         var2.a = var20;
         String var14 = var20.getQuality();
         String var26 = "";
         String var13 = var14;
         if (var14 == null) {
            var13 = "";
         }

         List var30 = var20.getMovieList();
         ne.k.c(var30);

         for (MovieList var18 : (List<MovieList>) var30) {
            List var31 = var18.getLicenseList();
            boolean var9;
            if (var31 != null && !var31.isEmpty()) {
               var9 = false;
            } else {
               var9 = true;
            }

            boolean var11 = var9 ^ true;
            boolean var10 = ne.k.a(var3.F1.getQualityValue(), var19);
            String var16 = null;
            String var24;
            Iterator var27;
            if (var10) {
               var14 = var18.getAudioInfo();
               List var34;
               if (var14 != null) {
                  var34 = KtUtil.split(var14, new String[]{","}, false, 0);
               } else {
                  var34 = null;
               }

               var5.a = new ArrayList();
               if (var34 != null && !var34.isEmpty()) {
                  var9 = false;
               } else {
                  var9 = true;
               }

               String var17 = "unkown";
               if (!var9 && !TextUtils.isEmpty(var18.getAudioInfo())) {
                  String var42 = var18.getAudioInfo();
                  if (var42 == null) {
                     var42 = var17;
                  }

                  var6.a = var42;

                  for (String var48 : (List<String>) var34) {
                     List var22 = (List)var5.a;
                     var14 = var18.getContentId();
                     if (var14 == null) {
                        var14 = var26;
                     }

                     var22.add(new AudioInfoBean(var14, var13, var48, (Integer)null));
                  }

                  Iterator var37 = var23;
                  var24 = var26;
                  var27 = var37;
               } else {
                  Iterator var35 = var23;
                  var24 = var26;
                  var6.a = "unkown";
                  List var15 = (List)var5.a;
                  String var28 = var18.getContentId();
                  if (var28 == null) {
                     var28 = var24;
                  }

                  var15.add(new AudioInfoBean(var28, var13, "unkown", (Integer)null));
                  var27 = var35;
               }

               List var44 = (List)var1.a;
               var14 = var18.getContentId();
               if (var14 == null) {
                  var14 = var24;
               }

               var44.add(new SourceBean(var14, (String)var6.a, (List)var5.a, var11, 0));
            } else {
               Iterator var32 = var23;
               var24 = var26;
               var27 = var32;
            }

            if (var11) {
               List var39 = var18.getLicenseList();
               LicenseData var45 = null;
               if (var39 != null) {
                  var45 = (LicenseData)ce.j.t(var39, 0);
               }

               ne.k.c(var45);
               if (var7.contains(var45.getTag())) {
                  var14 = var18.getContentId();
                  if (var14 == null) {
                     var14 = var24;
                  }

                  String var51 = var45.getLicense();
                  String var46 = var18.getAudioInfo();
                  if (var46 == null) {
                     var46 = var24;
                  }

                  var16 = var20.getQuality();
                  if (var16 == null) {
                     var16 = var24;
                  }

                  String var49 = var18.getEncodeFormat();
                  if (var49 == null) {
                     var49 = var24;
                  }

                  String var50 = var18.getVideoFormat();
                  if (var50 == null) {
                     var50 = var24;
                  }

                  var4.add(new Media(var14, var51, var46, var16, var49, var50));
               }
            }

            var14 = var24;
            var23 = var27;
            var26 = var14;
         }

         if (rb.a.h((List)var1.a)) {
            List var29 = var3.Q0;
            if (var29 != null) {
               var29.add(new DefinitionBean(var19, (List)var1.a, 0));
            }
         }
      }

      var8.onNext(var4);
      var8.onComplete();
   }

   private final void qd() {
      int var1 = R$id.tvAv1Hint;
      ((TextView)this.ua(var1)).setVisibility(0);
      VodDetailsActivity.q0.b(true);
      ((TextView)this.ua(var1)).postDelayed(new e0(this), 5000L);
   }

   private static final void rc(me.l var0, Object var1) {
      ne.k.f(var0, "$tmp0");
      var0.f(var1);
   }

   private static final void rd(n1 var0) {
      ne.k.f(var0, "this$0");
      if (var0.J6() != null) {
         TextView var1 = (TextView)var0.ua(R$id.tvAv1Hint);
         if (var1 != null) {
            var1.setVisibility(8);
         }
      }
   }

   private static final void sc(me.l var0, Object var1) {
      ne.k.f(var0, "$tmp0");
      var0.f(var1);
   }

   private final void sd() {
      int var1 = R$id.mTvPlayTip;
      ((TextView)this.ua(var1)).setVisibility(0);
      ((TextView)this.ua(var1)).setText(this.d7().getText(R$string.vod_play_av1_playing));
      ((TextView)this.ua(var1)).postDelayed(new f1(this), 3000L);
   }

   private static final void tc() {
   }

   private static final void td(n1 var0) {
      ne.k.f(var0, "this$0");
      if (var0.J6() != null) {
         TextView var1 = (TextView)var0.ua(R$id.mTvPlayTip);
         if (var1 != null) {
            var1.setVisibility(8);
         }
      }
   }

   private static final void uc(me.l var0, Object var1) {
      ne.k.f(var0, "$tmp0");
      var0.f(var1);
   }

   private final void ud(Program var1, AdInfoWrapper var2) {
      ed.d var4 = this.z1;
      ed.d var3 = var4;
      if (var4 == null) {
         ne.k.r("mVideoView");
         var3 = null;
      }

      var3.setVisibility(8);
      Context var7 = this.M8();
      ne.k.e(var7, "requireContext()");
      eb.g var5 = new eb.g(var7, var2, (android.util.AttributeSet)null, 0);
      this.v1 = var5;
      var5.setFullScreen(this.O0);
      ((AutoFrameLayout)this.ua(R$id.mFlRoot)).addView(this.v1);
      eb.g var6 = this.v1;
      if (var6 != null) {
         var6.q(new n1$x(this, var1));
      }
   }

   private static final void vc(me.l var0, Object var1) {
      ne.k.f(var0, "$tmp0");
      var0.f(var1);
   }

   private final void vd() {
      MFInfoBar var3;
      vb.a var4;
      String var7;
      label38: {
         var4 = vb.a.a;
         GetAuthInfoResult var2 = var4.h();
         var3 = null;
         if (var2 != null) {
            GetAuthInfoResultData var6 = var2.getData();
            if (var6 != null) {
               var7 = var6.getChargeFlag();
               break label38;
            }
         }

         var7 = null;
      }

      if (ne.k.a(var7, "1")) {
         label31: {
            GetAuthInfoResult var8 = var4.h();
            if (var8 != null) {
               GetAuthInfoResultData var9 = var8.getData();
               if (var9 != null) {
                  var7 = var9.getRenewFlag();
                  break label31;
               }
            }

            var7 = null;
         }

         if (ne.k.a(var7, "2")) {
            this.h1 = false;
            int var1 = R$id.mInfoBar;
            var3 = (MFInfoBar)this.ua(var1);
            var7 = this.d7().getString(R$string.play_not_vip);
            ne.k.e(var7, "resources.getString(R.string.play_not_vip)");
            var3.setPlayNotice(var7);
            ((MFInfoBar)this.ua(var1)).setStatus(9);
         } else {
            GetAuthInfoResult var16 = var4.h();
            var7 = null;
            if (var16 != null) {
               GetAuthInfoResultData var17 = var16.getData();
               var7 = null;
               if (var17 != null) {
                  var7 = var17.getShowType();
               }
            }

            if (ne.k.a(var7, "1")) {
               this.h1 = false;
               int var5 = R$id.mInfoBar;
               var3 = (MFInfoBar)this.ua(var5);
               var7 = this.d7().getString(R$string.play_not_vip_noflag);
               ne.k.e(var7, "resources.getString(R.string.play_not_vip_noflag)");
               var3.setPlayNotice(var7);
               ((MFInfoBar)this.ua(var5)).setStatus(9);
            } else {
               this.h1 = false;
               xa.p1.h(this.J6(), this.k7(R$string.vod_play_no_source_available, xa.w.a.G()));
               ((MFInfoBar)this.ua(R$id.mInfoBar)).setStatus(-2);
            }
         }
      } else {
         this.h1 = true;
         xa.p1.h(this.J6(), this.k7(R$string.vod_play_no_source_available, xa.w.a.G()));
         ((MFInfoBar)this.ua(R$id.mInfoBar)).setStatus(-2);
      }
   }

   private static final List wc(n1 var0, StartPlayVODResultData var1, ne.u var2, ne.u var3) {
      TotalMovieListItem var21;
      String var26;
      ne.k.f(var0, "this$0");
      ne.k.f(var1, "$result1");
      ne.k.f(var2, "$result");
      ne.k.f(var3, "$playVODResultDataItem");
      boolean var6 = ne.k.a(var0.E0, "1");
      Object var7 = null;
      if (var6) {
         int var4;
         label139: {
            List var8 = var1.getEpisodeList();
            if (var8 != null) {
               StartPlayVODResultDataItem var41 = (StartPlayVODResultDataItem)var8.get(0);
               if (var41 != null) {
                  var8 = var41.getTotalMovieList();
                  if (var8 != null) {
                     var4 = var8.size();
                     break label139;
                  }
               }
            }

            var4 = 0;
         }

         if (var4 > 0) {
            List var11 = var1.getEpisodeList();
            StartPlayVODResultDataItem var12;
            if (var11 != null) {
               var12 = (StartPlayVODResultDataItem)var11.get(0);
            } else {
               var12 = null;
            }

            var2.a = var12;
         }
      } else {
         List var43 = var1.getEpisodeList();
         int var35;
         if (var43 != null) {
            var35 = var43.size();
         } else {
            var35 = 0;
         }

         if (var35 > 1) {
            var43 = var1.getEpisodeList();
            ne.k.c(var43);

            for (StartPlayVODResultDataItem var9 : (List<StartPlayVODResultDataItem>) var43) {
               if (!rb.a.e(var9.getTotalMovieList())) {
                  int var36;
                  if (var9.getEpisodeNumber() == 0) {
                     var36 = 1;
                  } else {
                     var36 = 0;
                  }

                  if (var36 != 0 && var0.c1 <= 1 && var0.G0 == 0) {
                     var2.a = var9;
                  } else {
                     if (var2.a == null) {
                        if (var9.getEpisodeNumber() == var0.c1) {
                           var36 = 1;
                        } else {
                           var36 = 0;
                        }

                        if (var36 != 0) {
                           var2.a = var9;
                           continue;
                        }
                     }

                     var36 = var9.getEpisodeNumber();
                     int var5 = var0.c1;
                     boolean var39;
                     if (var36 == var5 + 1) {
                        var39 = true;
                     } else {
                        var39 = false;
                     }

                     if (var39) {
                        var0.d1 = var5 + 1;
                        var0.A1 = var1;
                        if (var2.a != null) {
                           break;
                        }
                     } else if (var0.A1 != null && var2.a != null) {
                        break;
                     }
                  }
               }
            }
         } else if (var35 > 0) {
            List var13 = var1.getEpisodeList();
            StartPlayVODResultDataItem var14;
            if (var13 != null) {
               var14 = (StartPlayVODResultDataItem)var13.get(0);
            } else {
               var14 = null;
            }

            var2.a = var14;
         }
      }

      int var40;
      label133: {
         StartPlayVODResultDataItem var15 = (StartPlayVODResultDataItem)var2.a;
         if (var15 != null) {
            List var16 = var15.getTotalMovieList();
            if (var16 != null) {
               var40 = var16.size();
               break label133;
            }
         }

         var40 = 0;
      }

      if (var40 > 0) {
         StartPlayVODResultDataItem var17 = (StartPlayVODResultDataItem)var2.a;
         if (var17 != null) {
            List var18 = var17.getTotalMovieList();
            if (var18 != null) {
               ce.j.m(var18, new z0());
            }
         }

         label125: {
            StartPlayVODResultDataItem var19 = (StartPlayVODResultDataItem)var2.a;
            if (var19 != null) {
               List var20 = var19.getTotalMovieList();
               if (var20 != null) {
                  var21 = (TotalMovieListItem)var20.get(0);
                  break label125;
               }
            }

            var21 = null;
         }

         var3.a = var21;
      }

      StartPlayVODResultDataItem var22 = (StartPlayVODResultDataItem)var3.a;
      String var34 = "";
      if (var22 != null) {
         label118: {
            StartPlayVODResultDataItem var48 = (StartPlayVODResultDataItem)var2.a;
            if (var48 != null) {
               String var46 = var48.getProgramContentId();
               if (var46 != null) {
                  var0.Z0 = var46;
                  break label118;
               }
            }

            var0.Z0 = "";
         }

         label113: {
            AssetData var25 = var0.A0;
            if (var25 != null) {
               String var47 = var25.getContentId();
               var26 = var47;
               if (var47 != null) {
                  break label113;
               }
            }

            var26 = "";
         }

         var0.a1 = var26;
      }

      var22 = (StartPlayVODResultDataItem)var2.a;
      List var28;
      if (var22 != null) {
         var28 = var22.getSubtitleList();
      } else {
         var28 = null;
      }

      var0.G1 = var28;
      StartPlayVODResultDataItem var48 = (StartPlayVODResultDataItem)var2.a;
      String var29 = var34;
      if (var48 != null) {
         var29 = var48.getProgramContentId();
         if (var29 == null) {
            var29 = var34;
         }
      }

      var0.Z0 = var29;
      ((MFInfoBar)var0.ua(R$id.mInfoBar)).setPlayerData(var0.f1 ^ true);
      var22 = (StartPlayVODResultDataItem)var2.a;
      List var31;
      if (var22 != null) {
         var31 = var22.getTotalMovieList();
      } else {
         var31 = null;
      }

      if (rb.a.e(var31)) {
         var0.T0 = false;
         var0.R0 = true;
         var0.S0 = true;
         Context var32 = var0.J6();
         if (var32 != null) {
            bf.a.a(var32, new n1$k(var0));
         }
      }

      var22 = (StartPlayVODResultDataItem)var2.a;
      List var10 = (List)var7;
      if (var22 != null) {
         var10 = var22.getTotalMovieList();
      }

      return var10;
   }

   private static final int xc(TotalMovieListItem var0, TotalMovieListItem var1) {
      i2.b var2 = i2.a.a.a();
      xa.e1 var3 = xa.e1.a;
      return var2.a0(var3.a(var0.getQuality()), var3.a(var1.getQuality()));
   }

   private static final void xd(n1 var0, DialogInterface var1) {
      ne.k.f(var0, "this$0");
      var0.w1 = null;
   }

   private static final boolean yc(me.l var0, Object var1) {
      ne.k.f(var0, "$tmp0");
      return (Boolean)var0.f(var1);
   }

   private final void yd(int var1) {
      ne.s var2 = new ne.s();
      var2.a = var1;
      this.Yb().g();
      List var3 = this.m1;
      if (var3 != null) {
         var1 = var3.size();
      } else {
         var1 = 0;
      }

      if (var1 > 0) {
         this.Yb().o(0L, new n1$z(this, var2));
      }
   }

   private static final HashMap zc(me.l var0, Object var1) {
      ne.k.f(var0, "$tmp0");
      return (HashMap)var0.f(var1);
   }

   @Override
   public void A3(int var1) {
      this.wd();
   }

   @Override
   public int A9() {
      return R$layout.fragment_vod_player;
   }

   public final boolean Ad() {
      boolean var3 = this.p9();
      int var2 = 0;
      if (!var3) {
         return false;
      }

      if (!this.S0) {
         xa.p1.h(this.J6(), this.j7(R$string.vod_detail_no_quality));
         return false;
      }

      if (this.E1.isEmpty()) {
         xa.p1.h(this.J6(), this.k7(R$string.vod_play_no_source_available, xa.w.a.G()));
         return false;
      }

      Iterator var4 = this.E1.iterator();

      for (int var1 = 0; var4.hasNext(); var1++) {
         Object var5 = var4.next();
         if (var1 < 0) {
            ce.j.j();
         }

         if (ne.k.a(((VodQualityBean)var5).getQualityValue(), this.F1.getQualityValue())) {
            var2 = var1;
         }
      }

      kd.h1 var6 = new kd.h1();
      this.u1 = new td.d(var6);
      var6.b(this.E1);
      var6.u(var2);
      var6.t(new n1$a0(var6, this));
      td.d var7 = this.u1;
      ne.k.c(var7);
      androidx.fragment.app.o var8 = this.I6();
      ne.k.e(var8, "childFragmentManager");
      var7.E9(var8, "SelectQualityDialog");
      return true;
   }

   @Override
   public void C4() {
   }

   public final void Cc(int var1, boolean var2) {
      String var26;
      this.e1 = "next episode";
      this.b1 = false;
      byte var4 = 1;
      Qc(this, false, 1, null);
      xa.x0.a.x(false);
      int var5 = this.G0;
      if (var5 >= 0) {
         int var3;
         label84: {
            AssetData var6 = this.A0;
            if (var6 != null) {
               List var14 = var6.getSimpleProgramList();
               if (var14 != null) {
                  var3 = var14.size();
                  break label84;
               }
            }

            var3 = 0;
         }

         if (var5 < var3 && var1 >= 0) {
            label77: {
               AssetData var15 = this.A0;
               if (var15 != null) {
                  List var16 = var15.getSimpleProgramList();
                  if (var16 != null) {
                     var3 = var16.size();
                     break label77;
                  }
               }

               var3 = 0;
            }

            if (var1 < var3) {
               SimpleProgramList var19;
               label71: {
                  this.G0 = var1;
                  AssetData var17 = this.A0;
                  if (var17 != null) {
                     List var18 = var17.getSimpleProgramList();
                     if (var18 != null) {
                        var19 = (SimpleProgramList)var18.get(this.G0);
                        break label71;
                     }
                  }

                  var19 = null;
               }

               this.B0 = var19;
               SelectionView.t.b(this.G0);
               var1 = R$id.mInfoBar;
               ((MFInfoBar)this.ua(var1)).setStatus(0);
               MFInfoBar var20 = (MFInfoBar)this.ua(var1);
               ne.k.e(var20, "mInfoBar");
               MFInfoBar.N0(var20, this.G0, false, 2, null);
               ed.d var7 = this.z1;
               ed.d var21 = var7;
               if (var7 == null) {
                  ne.k.r("mVideoView");
                  var21 = null;
               }

               var21.B();
               var19 = this.B0;
               var1 = var4;
               if (var19 != null) {
                  var1 = var19.getSeriesNumber();
               }

               label89: {
                  this.c1 = var1;
                  if (ne.k.a(this.E0, "0")) {
                     StartPlayVODResultData var23 = this.A1;
                     if (var23 != null) {
                        label59: {
                           if (var23 != null) {
                              List var24 = var23.getEpisodeList();
                              if (var24 != null) {
                                 var1 = var24.size();
                                 break label59;
                              }
                           }

                           var1 = 0;
                        }

                        if (var1 > 0 && this.c1 == this.d1) {
                           this.B1 = "y";
                           StartPlayVODResultData var27 = this.A1;
                           ne.k.c(var27);
                           this.Y1(var27, this.d1);
                           break label89;
                        }
                     }
                  }

                  qd.e0 var8;
                  label54: {
                     this.A1 = null;
                     this.d1 = 0;
                     this.l1 = null;
                     var8 = (qd.e0)this.w9();
                     var1 = this.C0;
                     var19 = this.B0;
                     if (var19 != null) {
                        String var29 = var19.getContentId();
                        var26 = var29;
                        if (var29 != null) {
                           break label54;
                        }
                     }

                     var26 = "";
                  }

                  var8.Y0(var1, var26, this.D0, this.F0, 0, "", null);
               }

               this.R0 = false;
               this.S0 = false;
               List var28 = this.m1;
               if (var28 != null) {
                  var28.clear();
               }

               this.Yb().g();
               if (var2) {
                  ye.c.d().m(new AutoPlayNextEpisodeEvent());
               }
            }
         }
      }
   }

   @Override
   public void G3() {
      int var1 = R$id.mInfoBar;
      if (((MFInfoBar)this.ua(var1)).getState() != 7
         && ((MFInfoBar)this.ua(var1)).getState() != 6
         && ((MFInfoBar)this.ua(var1)).getState() != 4
         && ((MFInfoBar)this.ua(var1)).getState() != 0
         && ((MFInfoBar)this.ua(var1)).getState() != 1
         && ((MFInfoBar)this.ua(var1)).getState() != 9
         && ((MFInfoBar)this.ua(var1)).getState() != -1
         && ((MFInfoBar)this.ua(var1)).getState() != -3
         && ((MFInfoBar)this.ua(var1)).getState() != -2
         && ((MFInfoBar)this.ua(var1)).getState() != 10) {
         ed.d var4 = this.z1;
         Object var3 = null;
         ed.d var2 = var4;
         if (var4 == null) {
            ne.k.r("mVideoView");
            var2 = null;
         }

         if (var2.r()) {
            this.Bc();
         } else {
            this.Oc();
            if (this.N1) {
               ((MFInfoBar)this.ua(var1)).X();
               var2 = this.z1;
               if (var2 == null) {
                  ne.k.r("mVideoView");
                  var2 = (ed.d)var3;
               }

               var2.w(0L);
               this.N1 = false;
            }
         }
      }
   }

   public final void Jd() {
      this.abandonAudioFocus();
      Object var2 = null;
      Qc(this, false, 1, null);
      ed.d var3 = this.z1;
      ed.d var1 = var3;
      if (var3 == null) {
         ne.k.r("mVideoView");
         var1 = null;
      }

      var1.B();
      var1 = this.z1;
      if (var1 == null) {
         ne.k.r("mVideoView");
         var1 = (ed.d)var2;
      }

      var1.setVisibility(8);
   }

   @Override
   public void K0() {
      androidx.fragment.app.e var3 = this.C6();
      boolean var2 = false;
      boolean var1 = var2;
      if (var3 != null) {
         var1 = var2;
         if (!var3.isFinishing()) {
            var1 = true;
         }
      }

      if (var1) {
         xa.h1.a.a();
      }
   }

   @Override
   public void L1() {
   }

   public final boolean Lb() {
      boolean var1;
      if (this.v1 != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public final boolean Ld() {
      cc.m0 var2 = cc.m0.a;
      if (var2.K() && var2.D()) {
         MFInfoBar var3 = (MFInfoBar)this.ua(R$id.mInfoBar);
         boolean var1;
         if (var3 != null && var3.p0()) {
            var1 = true;
         } else {
            var1 = false;
         }

         if (var1) {
            mc.i.d("http://module_mine/UserCenterActivity").w("SELECTED_POSITION", "1").t(262144).n(this.J6(), null);
            return true;
         }
      }

      return false;
   }

   public final void Md(List var1, String var2) {
      ne.k.f(var2, "programId");
      boolean var3 = true;
      this.R0 = true;
      this.m1 = var1;
      if (var1 != null && var1.isEmpty() ^ true) {
         StringBuilder var4 = new StringBuilder();
         var4.append("mSubAndAudioAlbum:");
         var4.append(this.H1);
         var4.append('；');
         if (this.H1 != null) {
            var3 = false;
         }

         var4.append(var3);
         h2.b.b("selectSubtitle", var4.toString());
         if (this.H1 == null) {
            h2.b.b("selectSubtitle", "mSubAndAudioAlbum ==null");
            Observable.create(new u0(this, var2, var1)).compose(u2.f.b()).subscribe(new w0(n1$f0.a), new x0(n1$g0.a));
         } else {
            this.dc(var1);
         }
      } else {
         this.n1 = -1;
         this.o1 = false;
      }
   }

   private android.media.AudioManager mAudioManager;
   private android.media.AudioManager.OnAudioFocusChangeListener mAudioFocusListener;
   private boolean mHasAudioFocus;

   private final void requestAudioFocus() {
      if (this.mHasAudioFocus) {
         return;
      }
      if (this.mAudioManager == null) {
         this.mAudioManager = (android.media.AudioManager)this.M8().getSystemService("audio");
      }
      if (this.mAudioFocusListener == null) {
         this.mAudioFocusListener = new android.media.AudioManager.OnAudioFocusChangeListener() {
            @Override
            public void onAudioFocusChange(int var1) {
               if (var1 == android.media.AudioManager.AUDIOFOCUS_LOSS) {
                  n1.this.mHasAudioFocus = false;
                  n1.this.Jd();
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

   public final void Nc() {
      this.A0 = null;
   }

   @Override
   public void O5() {
   }

   @Override
   public void P3(long var1) {
      ed.d var12 = this.z1;
      ed.d var11 = var12;
      if (var12 == null) {
         ne.k.r("mVideoView");
         var11 = null;
      }

      long var9 = var11.getDuration();
      ((MFInfoBar)this.ua(R$id.mInfoBar)).O0(var1, var9);
      this.W0 = (int)var1;
      long var7 = 600000;
      if (var1 >= var9 - var7 && var9 > var7 && ne.k.a(this.E0, "0") && !this.b1) {
         int var5 = this.c1;
         if (var5 >= this.d1) {
            int var3;
            int var4;
            label39: {
               AssetData var17 = this.A0;
               var4 = 0;
               if (var17 != null) {
                  List var18 = var17.getSimpleProgramList();
                  if (var18 != null) {
                     var3 = var18.size();
                     break label39;
                  }
               }

               var3 = 0;
            }

            if (var5 < var3) {
               byte var16 = 1;
               this.b1 = true;
               this.A1 = null;
               int var6 = this.G0;
               AssetData var19 = this.A0;
               var3 = var4;
               if (var19 != null) {
                  List var20 = var19.getSimpleProgramList();
                  var3 = var4;
                  if (var20 != null) {
                     var3 = var20.size();
                  }
               }

               if (var6 + 1 < var3) {
                  AssetData var21 = this.A0;
                  var3 = var16;
                  if (var21 != null) {
                     List var22 = var21.getSimpleProgramList();
                     var3 = var16;
                     if (var22 != null) {
                        SimpleProgramList var23 = (SimpleProgramList)var22.get(this.G0 + 1);
                        var3 = var16;
                        if (var23 != null) {
                           var3 = var23.getSeriesNumber();
                        }
                     }
                  }

                  qd.e0 var24 = (qd.e0)this.w9();
                  var4 = this.C0;
                  String var25 = this.D0;
                  var24.Y0(var4, var25, var25, this.F0, 0, "1", new int[]{var3});
               }
            }
         }
      }
   }

   @Override
   public void P5(long var1) {
   }

   public final void Pc(boolean var1) {
      if (!this.H0) {
         if (this.z1 == null) {
            ne.k.r("mVideoView");
         }

         ed.d var6 = this.z1;
         Object var5 = null;
         ed.d var4 = var6;
         if (var6 == null) {
            ne.k.r("mVideoView");
            var4 = null;
         }

         int var3 = (int)var4.getCurrentProgress();
         if (var3 == -1) {
            return;
         }

         ne.s var11 = new ne.s();
         var4 = this.z1;
         if (var4 == null) {
            ne.k.r("mVideoView");
            var4 = (ed.d)var5;
         }

         int var2;
         if (var3 >= (int)var4.getDuration() - 10000) {
            var2 = 0;
         } else {
            var2 = var3;
         }

         var11.a = var2;
         if (var1) {
            var11.a = 0;
         }

         var2 = var11.a;
         if (var2 > 0) {
            this.W0 = var2;
         }

         SimpleProgramList var10 = this.B0;
         var2 = this.G0;
         u2.g.c("save album", new c0(this.A0, var3, this, var10, var2, var11), false);
      }
   }

   @Override
   public void R1(int var1) {
      int var2 = R$id.mInfoBar;
      ((MFInfoBar)this.ua(var2)).X();
      ((MFInfoBar)this.ua(var2)).setStatus(-1);
      androidx.fragment.app.e var5 = this.C6();
      boolean var3 = false;
      boolean var8 = var3;
      if (var5 != null) {
         var8 = var3;
         if (!var5.isFinishing()) {
            var8 = true;
         }
      }

      if (var8) {
         ed.d var7 = this.z1;
         Object var6 = null;
         ed.d var9 = var7;
         if (var7 == null) {
            ne.k.r("mVideoView");
            var9 = null;
         }

         uc.c var12 = var9.getPlayStatus();
         String var10 = (String)var6;
         if (var12 != null) {
            var10 = var12.e();
         }

         boolean var4 = ne.k.a(var10, "ijk");
         var5 = this.C6();
         ne.k.d(var5, "null cannot be cast to non-null type com.module.basemvp.BaseMVPActivity<*>");
         ((com.module.basemvp.a)var5).Z5(var1, var4, null, "", "ranger", "", "", "", "", "", (Integer)null);
      }
   }

   @Override
   public ca.a y9() {
      return this.ac();
   }

   @Override
   public void S1() {
   }

   @Override
   public void S7() {
      Disposable var3 = this.k1;
      if (var3 != null && !var3.isDisposed()) {
         var3.dispose();
      }
      this.k1 = null;

      var3 = this.M1;
      if (var3 != null && !var3.isDisposed()) {
         var3.dispose();
      }
      this.M1 = null;

      var3 = this.C1;
      if (var3 != null && !var3.isDisposed()) {
         var3.dispose();
      }
      this.C1 = null;

      var3 = this.V0;
      if (var3 != null && !var3.isDisposed()) {
         var3.dispose();
      }
      this.V0 = null;

      this.Kb();
      xa.x0.a.x(true);
      ta.a.a.c();
      super.S7();
      this.m9();
   }

   @Override
   public void T7() {
      this.Yb().p();
      o3.g.h.a().v(null);
      super.T7();
   }

   public final boolean Tc(int var1) {
      if (this.Ub(var1)) {
         xa.l1 var3 = xa.l1.a;
         Context var4 = this.M8();
         ne.k.e(var4, "requireContext()");
         String var2 = this.M8().getString(R$string.vod_download_subtitle_fail);
         ne.k.e(var2, "requireContext().getStri…d_download_subtitle_fail)");
         var3.b(var4, var2, 1, 80);
         return false;
      } else {
         this.n1 = var1;
         this.ed();
         return true;
      }
   }

   @Override
   public void U() {
      AutoFrameLayout var4 = (AutoFrameLayout)this.ua(R$id.mFlRoot);
      Resources var3 = this.d7();
      int var1 = R$color.transparent;
      var4.setBackgroundColor(var3.getColor(var1));
      ed.d var6 = this.z1;
      Object var5 = null;
      Object var17 = null;
      ed.d var9 = var6;
      if (var6 == null) {
         ne.k.r("mVideoView");
         var9 = null;
      }

      var9.setBackgroundColor(this.d7().getColor(var1));
      int var2 = R$id.mInfoBar;
      ((MFInfoBar)this.ua(var2)).setStatus(4);
      MFInfoBar var7 = (MFInfoBar)this.ua(var2);
      var6 = this.z1;
      ed.d var10 = var6;
      if (var6 == null) {
         ne.k.r("mVideoView");
         var10 = null;
      }

      var7.setTotalTime((int)var10.getDuration());
      var1 = this.W0;
      if (var1 != 0) {
         this.yd(var1);
      } else {
         zd(this, 0, 1, null);
      }

      if (this.X0) {
         var6 = this.z1;
         ed.d var11 = var6;
         if (var6 == null) {
            ne.k.r("mVideoView");
            var11 = null;
         }

         var11.w(this.W0);
         this.X0 = false;
      }

      xa.h1.a.a();
      xa.x0.a.x(false);
      if (!VodDetailsActivity.q0.a() && this.O0 && this.f1) {
         this.qd();
      }

      if (this.f1) {
         this.sd();
      }

      ((MFInfoBar)this.ua(var2)).setHasPreview(Boolean.FALSE);
      String var22 = this.y0;
      StringBuilder var12 = new StringBuilder();
      var12.append("switchQuality;isNeedPausePlay:");
      var12.append(this.J1);
      h2.b.b(var22, var12.toString());
      if (this.J1) {
         if (!this.O0) {
            ((MFInfoBar)this.ua(var2)).setAdVisible(false);
            this.Bc();
            this.K1 = true;
         } else {
            ((MFInfoBar)this.ua(var2)).X();
            ((MFInfoBar)this.ua(var2)).setStatus(3);
            var5 = this.z1;
            ed.d var13 = (ed.d)var5;
            if (var5 == null) {
               ne.k.r("mVideoView");
               var13 = null;
            }

            if (!var13.r()) {
               ed.d var14 = this.z1;
               if (var14 == null) {
                  ne.k.r("mVideoView");
                  var14 = (ed.d)var17;
               }

               var14.v();
            }
         }

         this.J1 = false;
      } else {
         ((MFInfoBar)this.ua(var2)).X();
         ((MFInfoBar)this.ua(var2)).setStatus(3);
         var17 = this.z1;
         ed.d var15 = (ed.d)var17;
         if (var17 == null) {
            ne.k.r("mVideoView");
            var15 = null;
         }

         if (!var15.r()) {
            ed.d var16 = this.z1;
            if (var16 == null) {
               ne.k.r("mVideoView");
               var16 = (ed.d)var5;
            }

            var16.v();
         }
      }
   }

   @Override
   public void V(String var1, int var2) {
      ne.k.f(var1, "errCode");
      if (!this.b1) {
         this.W3();
         ((MFInfoBar)this.ua(R$id.mInfoBar)).setStatus(-1);
         if (!ne.k.a("portal100006", var1) && !ne.k.a("portal100008", var1)) {
            String var5;
            com.module.basemvp.a var6;
            String var8;
            label16: {
               androidx.fragment.app.e var3 = this.C6();
               ne.k.d(var3, "null cannot be cast to non-null type com.module.basemvp.BaseMVPActivity<*>");
               var6 = (com.module.basemvp.a)var3;
               var5 = this.D0;
               AssetData var7 = this.A0;
               if (var7 != null) {
                  String var4 = var7.getName();
                  var8 = var4;
                  if (var4 != null) {
                     break label16;
                  }
               }

               var8 = "";
            }

            var6.U5(var1, false, "/startPlayVOD", "vod", var5, var8, "");
         }
      }
   }

   @Override
   public void V0(long var1) {
      ((MFInfoBar)this.ua(R$id.mInfoBar)).setSecondaryProgress((int)var1);
   }

   @Override
   public void V1() {
   }

   @Override
   public void W1(Bitmap var1) {
      ne.k.f(var1, "bitmap");
   }

   @Override
   public void W3() {
      eb.g var1 = this.v1;
      if (var1 != null) {
         ((AutoFrameLayout)this.ua(R$id.mFlRoot)).removeView(var1);
      }

      this.v1 = null;
   }

   public final DefinitionBean Wb() {
      return this.Q0.size() == 0 ? null : (DefinitionBean)this.Q0.get(this.U0);
   }

   @Override
   public void X2(Status var1) {
      ne.k.f(var1, "status");
   }

   @Override
   public void Y1(StartPlayVODResultData var1, int var2) {
      this.requestAudioFocus();
      com.module.basemvp.a var20;
      String var23;
      String var10;
      ne.k.f(var1, "result1");
      if (this.b1) {
         this.d1 = var2;
         this.A1 = var1;
      } else {
         ed.d var5 = this.z1;
         cc.h0 var4 = null;
         ed.d var3 = var5;
         if (var5 == null) {
            ne.k.r("mVideoView");
            var3 = null;
         }

         var3.B();
         AutoFrameLayout var21 = (AutoFrameLayout)this.ua(R$id.mFlRoot);
         var3 = this.z1;
         if (var3 == null) {
            ne.k.r("mVideoView");
            var3 = null;
         }

         var21.removeView(var3);
         this.lc();
         if (rb.a.e(var1.getEpisodeList())) {
            xa.p1.h(this.J6(), this.j7(R$string.source_hint));
            ((MFInfoBar)this.ua(R$id.mInfoBar)).setStatus(-2);
            this.T0 = false;
            this.R0 = true;
            this.S0 = true;
            this.Sb();
         } else {
            var4 = cc.h0.a;
            if (!var4.o()) {
               this.Cd(var1, var2);
            } else {
               h0.a var14 = ((cc.h0.a) null).c;
               List var22 = var4.i(var14);
               var4.j(var14);
               int var11;
               if (var22 != null && !var22.isEmpty()) {
                  var11 = 0;
               } else {
                  var11 = 1;
               }

               if (var11 != 0) {
                  var11 = cc.s.a.a();
                  if (var11 == 0) {
                     var11 = 20900;
                  }

                  String var6;
                  label34: {
                     androidx.fragment.app.e var7 = this.C6();
                     ne.k.d(var7, "null cannot be cast to non-null type com.module.basemvp.BaseMVPActivity<*>");
                     var20 = (com.module.basemvp.a)var7;
                     xa.x var16 = xa.x.a;
                     Context var8 = this.M8();
                     ne.k.e(var8, "requireContext()");
                     var6 = var16.b(var8, String.valueOf(var11), false);
                     var23 = this.D0;
                     AssetData var9 = this.A0;
                     if (var9 != null) {
                        String var17 = var9.getName();
                        var10 = var17;
                        if (var17 != null) {
                           break label34;
                        }
                     }

                     var10 = "";
                  }

                  var20.Z5(var11, false, null, var6, "apk", "vod", var23, var10, "", "", (Integer)null);
                  this.T0 = false;
                  this.R0 = true;
                  this.S0 = true;
               } else {
                  ne.u var15 = new ne.u();
                  ne.u var19 = new ne.u();
                  Observable.fromCallable(new f0(this, var1, var15, var19))
                     .filter(new g0(new n1$l(this, var19)))
                     .map(new ud.h0(new n1$m(this)))
                     .filter(new i0(new n1$n(this, var19)))
                     .subscribeOn(Schedulers.io())
                     .observeOn(AndroidSchedulers.mainThread())
                     .subscribe(new j0(new n1$o(this, var1)), new l0(n1$p.a));
               }
            }
         }
      }
   }

   @Override
   public uc.d Y5(List var1) {
      ne.k.f(var1, "audioTrackList");
      DefinitionBean var4 = this.Wb();
      ed.d var3 = null;
      if (var4 != null && var1.isEmpty() ^ true) {
         AudioInfoBean var5 = var4.getSelectSource().getSelectAduio();
         String var6;
         if (var5 != null) {
            var6 = var5.getLanguage();
         } else {
            var6 = null;
         }

         if (rb.a.g(var6)) {
            int var2 = var4.getSelectSource().getSelectAudio();
            ed.d var7 = this.z1;
            if (var7 == null) {
               ne.k.r("mVideoView");
            } else {
               var3 = var7;
            }

            ne.k.c(var6);
            return var3.p(var6, var2);
         }
      }

      return null;
   }

   public final void Yc(Album var1) {
      this.H1 = var1;
   }

   @Override
   public void Z(int var1) {
      int var2 = xa.e1.a.c(var1);
      ed.d var4 = this.z1;
      ed.d var3 = var4;
      if (var4 == null) {
         ne.k.r("mVideoView");
         var3 = null;
      }

      var3.setAspectRatio(var2);
      xa.i1.b.d().h("play_ratio", var1);
   }

   public final int Zb() {
      return this.G0;
   }

   public final void Zc(
      String var1, int var2, String var3, String var4, int var5, boolean var6, boolean var7, String var8, String var9, boolean var10, int var11, int var12
   ) {
      ne.k.f(var1, "contentId");
      ne.k.f(var3, "type");
      ne.k.f(var4, "playType");
      ne.k.f(var8, "umengEventKey");
      ne.k.f(var9, "umengEventCategory");
      this.D0 = var1;
      this.Z0 = var1;
      this.a1 = var1;
      this.C0 = var2;
      this.E0 = var3;
      this.F0 = var4;
      this.G0 = var5;
      this.H0 = var6;
      this.I0 = var7;
      this.M0 = var10;
      this.Y0 = var11;
      this.K0 = var8;
      this.L0 = var9;
      this.c1 = var12;
      if (this.p9()) {
         this.Lc();
      }
   }

   public qd.e0 ac() {
      return new qd.e0(this, this);
   }

   public final void ad(AssetData var1, boolean var2) {
      String var14;
      ne.k.f(var1, "detailData");
      this.A0 = var1;
      this.M0 = var2;
      this.Vc();
      int var5 = this.G0;
      List var6 = var1.getSimpleProgramList();
      byte var4 = 0;
      int var3;
      if (var6 != null) {
         var3 = var6.size();
      } else {
         var3 = 0;
      }

      if (var5 < var3) {
         var6 = var1.getSimpleProgramList();
         SimpleProgramList var13;
         if (var6 != null) {
            var13 = (SimpleProgramList)var6.get(this.G0);
         } else {
            var13 = null;
         }

         label36: {
            this.B0 = var13;
            if (var13 != null) {
               String var7 = var13.getContentId();
               var14 = var7;
               if (var7 != null) {
                  break label36;
               }
            }

            var14 = "";
         }

         this.Z0 = var14;
         this.a1 = var1.getContentId();
         SimpleProgramList var8 = this.B0;
         if (var8 != null) {
            var3 = var8.getSeriesNumber();
         } else {
            var3 = 1;
         }

         this.c1 = var3;
      }

      var1 = this.A0;
      var3 = var4;
      if (var1 != null) {
         var3 = var1.getVolumnCount();
      }

      this.Y0 = var3;
      if (this.p9()) {
         this.Wc();
         if (this.M0) {
            this.pd();
         }
      }
   }

   @Override
   public void b8() {
      super.b8();
   }

   public final boolean bc() {
      return this.E1.isEmpty();
   }

   public final void bd(String var1) {
      ne.k.f(var1, "playEntrance");
      this.P0 = var1;
   }

   public final void cc(String var1, DefinitionBean var2) {
      ne.k.f(var1, "audioTag");
      ne.k.f(var2, "definitionBean");
      SourceBean var8 = var2.getSelectSource();
      Album var6 = this.H1;
      String var15;
      if (var6 != null) {
         var15 = var6.getRealAudio();
      } else {
         var15 = null;
      }

      this.I1 = var15;
      if (var15 != null && rb.a.g(var15)) {
         AudioInfoUtil var16 = AudioInfoUtil.INSTANCE;
         String var9 = this.a1;
         String var7 = this.I1;
         ne.k.c(var7);
         var16.putRealAudioMap(var9, var7);
      }

      label81: {
         String var17 = this.I1;
         int var4 = 0;
         int var3 = 0;
         if (var17 != null && rb.a.g(var17)) {
            String var18 = this.I1;
            ne.k.c(var18);
            if (KtUtil.contains(var1, var18, false)) {
               var4 = var8.getAudioInfoList().size();

               while (true) {
                  if (var3 >= var4) {
                     break label81;
                  }

                  if (ne.k.a(var8.getAudioInfoList().get(var3).getLanguage(), this.I1)) {
                     var2.getSelectSource().setSelectAudio(var3);
                     AudioInfoUtil.INSTANCE.putAduioRecord(this.a1, var2);
                     break label81;
                  }

                  var3++;
               }
            }
         }

         ArrayList var20 = new ArrayList();
         String var19 = (String)xa.i1.b.d().f("key_setting_play_audio", i2.a.a.a().m());
         var20.add(0, var19);
         if (var19.equals("pt")) {
            var20.add("por");
         } else if (var19.equals("es")) {
            var20.add("spa");
         } else if (var19.equals("en")) {
            var20.add("eng");
         }

         for (String var21 : (List<String>) var20) {
            ne.k.e(var21, "item");
            if (KtUtil.contains(var1, var21, false)) {
               var19 = var21;
            }
         }

         if (!TextUtils.isEmpty(var19)) {
            int var5 = var8.getAudioInfoList().size();

            for (int var13 = var4; var13 < var5; var13++) {
               if (ne.k.a(var8.getAudioInfoList().get(var13).getLanguage(), var19)) {
                  var2.getSelectSource().setSelectAudio(var13);
                  break;
               }
            }
         }
      }

      label50: {
         AudioInfoBean var10 = var2.getSelectSource().getSelectAduio();
         if (var10 != null) {
            String var12 = var10.getLanguage();
            var1 = var12;
            if (var12 != null) {
               break label50;
            }
         }

         var1 = "";
      }

      this.s1 = var1;
   }

   public final void dc(List var1) {
      String var19;
      ne.k.f(var1, "list");
      ArrayList var10 = new ArrayList();
      ArrayList var9 = new ArrayList();
      AudioInfoUtil var11 = AudioInfoUtil.INSTANCE;
      Boolean var8 = var11.getSelectSwitch(this.a1);
      String var6 = null;
      Album var7 = null;
      Boolean var5 = var8;
      if (var8 == null) {
         Album var16 = this.H1;
         String var17;
         if (var16 != null) {
            var17 = var16.getSubLanguageSwitch();
         } else {
            var17 = null;
         }

         if (var17 != null && !ne.k.a(var17, "null") && rb.a.g(var17)) {
            var5 = var17.equals("true");
            var11.putSubtitleSwitch(this.a1, var5);
         } else {
            var5 = (Boolean)xa.i1.b.d().f("key_setting_subtitle_switch", var11.getSUBTITLE_SWITCH());
         }
      }

      label105: {
         this.o1 = var5;
         AssetData var18 = this.A0;
         if (var18 != null) {
            String var26 = var18.getContentId();
            var19 = var26;
            if (var26 != null) {
               break label105;
            }
         }

         var19 = "";
      }

      RecordSubtitleInfoBean var27 = var11.getSelectSubtitle(var19);
      if (var27 != null && !TextUtils.isEmpty(var27.getSubTitleLanguage())) {
         this.n1 = var27.getSubtitleIndex();
         this.r1 = var27.getSubTitleLanguage();
         if (var27.getSubtitleIndex() != -1) {
            SubTitleItemData var23 = (SubTitleItemData)ce.j.t(var1, var27.getSubtitleIndex());
            String var22 = null;
            if (var23 != null) {
               var22 = var23.getLanguage();
            }

            if (!ne.k.a(var22, var27.getSubTitleLanguage())) {
               int var15 = var1.size();

               for (int var14 = 0; var14 < var15; var14++) {
                  if (var27.getSubTitleLanguage().equals(((SubTitleItemData)var1.get(var14)).getLanguage())) {
                     if (var27.getSubtitleIndex() == var14) {
                        var10.add(var14);
                        this.n1 = var14;
                     }

                     var9.add(var14);
                  }
               }

               if (var10.isEmpty()) {
                  if (rb.a.h(var9)) {
                     Object var13 = var9.get(0);
                     ne.k.e(var13, "sameLanguage[0]");
                     this.n1 = ((Number)var13).intValue();
                  } else {
                     this.n1 = 0;
                  }
               }
            }
         }
      } else {
         Album var20 = this.H1;
         String var21;
         if (var20 != null) {
            var21 = var20.getSubLanguage();
         } else {
            var21 = null;
         }

         var7 = this.H1;
         int var2;
         if (var7 != null) {
            var2 = var7.getSubIndex();
         } else {
            var2 = 0;
         }

         if (var21 != null && !TextUtils.isEmpty(var21)) {
            this.n1 = var2;
            this.r1 = var21;
            var11.putSelectSubtitle(this.a1, var2, var21);
            SubTitleItemData var25 = (SubTitleItemData)ce.j.t(var1, var2);
            if (var25 != null) {
               var6 = var25.getLanguage();
            }

            if (!ne.k.a(var6, var21)) {
               int var4 = var1.size();

               for (int var3 = 0; var3 < var4; var3++) {
                  if (var21.equals(((SubTitleItemData)var1.get(var3)).getLanguage())) {
                     if (var2 == var3) {
                        var10.add(var3);
                        this.n1 = var3;
                     }

                     var9.add(var3);
                  }
               }

               if (var10.isEmpty()) {
                  if (rb.a.h(var9)) {
                     Object var12 = var9.get(0);
                     ne.k.e(var12, "sameLanguage[0]");
                     this.n1 = ((Number)var12).intValue();
                  } else {
                     this.n1 = 0;
                  }
               }
            }
         } else {
            this.n1 = 0;
         }
      }
   }

   @Override
   public void f3() {
   }

   @Override
   public void g8() {
      super.g8();
      eb.g var5 = this.v1;
      if (var5 != null) {
         if (var5 != null) {
            var5.y();
         }
      } else {
         Program var8 = this.l1;
         if (var8 != null) {
            ne.k.c(var8);
            String var7 = var8.getName();
            SimpleProgramList var9 = this.B0;
            Object var6 = null;
            String var10;
            if (var9 != null) {
               var10 = var9.getContentId();
            } else {
               var10 = null;
            }

            if (ne.k.a(var7, var10)) {
               ed.d var16 = this.z1;
               ed.d var11 = var16;
               if (var16 == null) {
                  ne.k.r("mVideoView");
                  var11 = null;
               }

               boolean var4 = var11.r();
               boolean var1 = true;
               if (!var4 && !this.g1) {
                  Program var12 = this.l1;
                  ne.k.c(var12);
                  long var2;
                  if (this.N1) {
                     var2 = 0L;
                  } else {
                     var2 = this.W0;
                  }

                  var12.setStart(var2);
                  Program var13 = this.l1;
                  ne.k.c(var13);
                  Fd(this, var13, false, true, 2, null);
               }

               ed.d var17 = this.z1;
               ed.d var14 = var17;
               if (var17 == null) {
                  ne.k.r("mVideoView");
                  var14 = null;
               }

               if (var14.getVisibility() != 8) {
                  var1 = false;
               }

               if (var1) {
                  ed.d var15 = this.z1;
                  if (var15 == null) {
                     ne.k.r("mVideoView");
                     var15 = (ed.d)var6;
                  }

                  var15.setVisibility(0);
               }
            }
         }
      }
   }

   public final void gd() {
      Observable.create(new a1(this)).compose(u2.f.b()).observeOn(AndroidSchedulers.mainThread()).subscribe(new b1(new n1$t(this)), new c1(n1$u.a));
   }

   @ye.m(threadMode = ThreadMode.MAIN)
   public final void handleSubtitleDownloadFailReport(SubtitleDownloadErrorEvent var1) {
      ne.k.f(var1, "event");
      String var3 = this.y0;
      StringBuilder var2 = new StringBuilder();
      var2.append("Download subtitle error message:");
      var2.append(var1.getErrorMessage());
      h2.b.b(var3, var2.toString());
      xa.m1.a.K(var1.getProgramId(), var1.getErrorMessage());
   }

   @Override
   public boolean i1() {
      return false;
   }

   @Override
   public void j8() {
      super.j8();
      this.Jd();
      this.g1 = false;
      this.b1 = false;
   }

   public final void jc(AwakenVoiceAssistEvent var1) {
      ne.k.f(var1, "event");
      boolean var3 = ne.k.a(var1.getVoiceMsg(), "Previous");
      Object var4 = null;
      if (var3) {
         int var14;
         label75: {
            AssetData var10 = this.A0;
            if (var10 != null) {
               List var11 = var10.getSimpleProgramList();
               if (var11 != null) {
                  var14 = var11.size();
                  break label75;
               }
            }

            var14 = 0;
         }

         if (var14 > 1 && this.G0 > 0) {
            this.Yb().g();
            td.h var12 = this.w1;
            if (var12 != null) {
               var12.p9();
            }

            Qc(this, false, 1, null);
            ((MFInfoBar)this.ua(R$id.mInfoBar)).setLoadingNext(true);
            this.Cc(this.G0 - 1, true);
         }
      } else if (ne.k.a(var1.getVoiceMsg(), "Next")) {
         int var13;
         label81: {
            AssetData var7 = this.A0;
            if (var7 != null) {
               List var8 = var7.getSimpleProgramList();
               if (var8 != null) {
                  var13 = var8.size();
                  break label81;
               }
            }

            var13 = 0;
         }

         if (var13 > 1 && this.G0 < var13 - 1) {
            this.Yb().g();
            td.h var9 = this.w1;
            if (var9 != null) {
               var9.p9();
            }

            Qc(this, false, 1, null);
            ((MFInfoBar)this.ua(R$id.mInfoBar)).setLoadingNext(true);
            this.Cc(this.G0 + 1, true);
         }
      } else {
         int var2 = R$id.mInfoBar;
         if (((MFInfoBar)this.ua(var2)).getState() != 7
            && ((MFInfoBar)this.ua(var2)).getState() != 6
            && ((MFInfoBar)this.ua(var2)).getState() != 4
            && ((MFInfoBar)this.ua(var2)).getState() != 0
            && ((MFInfoBar)this.ua(var2)).getState() != 9
            && ((MFInfoBar)this.ua(var2)).getState() != -1
            && ((MFInfoBar)this.ua(var2)).getState() != -3
            && ((MFInfoBar)this.ua(var2)).getState() != -2
            && ((MFInfoBar)this.ua(var2)).getState() != 10) {
            String var5 = var1.getVoiceMsg();
            switch (var5.hashCode()) {
               case -1850451749:
                  if (var5.equals("Rewind")) {
                     this.Sc(false);
                  }

                  return;
               case 2490196:
                  if (var5.equals("Play")) {
                     this.Oc();
                  }

                  return;
               case 2587682:
                  if (!var5.equals("Stop")) {
                     return;
                  }
                  break;
               case 76887510:
                  if (!var5.equals("Pause")) {
                     return;
                  }
                  break;
               case 771693225:
                  if (var5.equals("FastForward")) {
                     this.Sc(true);
                  }

                  return;
               default:
                  return;
            }

            ed.d var6 = this.z1;
            if (var6 == null) {
               ne.k.r("mVideoView");
               var6 = (ed.d)var4;
            }

            if (var6.r()) {
               this.Bc();
            }
         }
      }
   }

   @Override
   public void k0(int var1) {
      vc.b var2;
      if (var1 == 0) {
         var2 = vc.b.c;
      } else {
         var2 = vc.b.b;
      }

      ed.d var4 = this.z1;
      ed.d var3 = var4;
      if (var4 == null) {
         ne.k.r("mVideoView");
         var3 = null;
      }

      var3.y(var2, (Integer)null, true);
      dd.b.a.l(RangerPlayTag.VOD.getValue(), "", var2);
      ((MFInfoBar)this.ua(R$id.mInfoBar)).setStatus(10);
      this.X0 = false;
   }

   @Override
   public void k6(int var1) {
      this.Tc(var1);
   }

   @Override
   public void k8(View var1, Bundle var2) {
      ne.k.f(var1, "view");
      super.k8(var1, var2);
      if (!TextUtils.isEmpty(this.D0)) {
         this.Lc();
      }
   }

   public final void kd() {
      Observable.create(new z(this)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new k0(new n1$v(this)), new v0(n1$w.a));
   }

   public final void l6(boolean var1) {
      this.O0 = var1;
      int var3 = R$id.mInfoBar;
      ((MFInfoBar)this.ua(var3)).P(var1);
      this.kd();
      ImageView var4 = this.N0;
      if (var4 != null) {
         byte var2;
         if (var1) {
            var2 = 8;
         } else {
            var2 = 0;
         }

         var4.setVisibility(var2);
      }

      eb.g var7 = this.v1;
      if (var7 != null) {
         var7.setFullScreen(var1);
      }

      Object var5 = null;
      ed.d var8 = null;
      if (var1) {
         if (this.K1) {
            ((MFInfoBar)this.ua(var3)).W();
            ((MFInfoBar)this.ua(var3)).X();
            if (!this.J1) {
               this.K1 = false;
            }

            this.Vb();
            this.W3();
         }

         this.kc();
         if (this.v1 == null) {
            ((MFInfoBar)this.ua(var3)).A0();
            var5 = be.x.a;
         }

         if (!VodDetailsActivity.q0.a() && this.f1) {
            var5 = this.z1;
            if (var5 == null) {
               ne.k.r("mVideoView");
            } else {
               var8 = (ed.d)var5;
            }

            if (var8.s()) {
               this.qd();
            }
         }
      } else {
         ed.d var9 = this.z1;
         if (var9 == null) {
            ne.k.r("mVideoView");
            var9 = (ed.d)var5;
         }

         var9.setAspectRatio(0);
      }

      LayoutParams var10 = new LayoutParams(-2, -2);
      var10.gravity = 81;
      byte var6;
      if (var1) {
         var6 = 45;
      } else {
         var6 = 25;
      }

      var10.bottomMargin = zd.b.g(var6);
      ((TextView)this.ua(R$id.mTvSubtitle)).setLayoutParams(var10);
   }

   @Override
   public void m2() {
   }

   @Override
   public void m9() {
      this.R1.clear();
   }

   @Override
   public void n9() {
      this.lc();
      o3.g.h.a().v(new n1$b(this));
   }

   public final void od() {
      String var2;
      AudioInfoUtil var4;
      String var5;
      label26: {
         var4 = AudioInfoUtil.INSTANCE;
         AssetData var1 = this.A0;
         var2 = "";
         if (var1 != null) {
            String var3 = var1.getContentId();
            var5 = var3;
            if (var3 != null) {
               break label26;
            }
         }

         var5 = "";
      }

      if (ne.k.a(var4.getSelectSwitch(var5), Boolean.TRUE)) {
         ((TextView)this.ua(R$id.mTvSubtitle)).setVisibility(0);
         this.ed();
      } else {
         xa.m1 var7 = xa.m1.a;
         DefinitionBean var8 = this.Wb();
         var5 = var2;
         if (var8 != null) {
            SourceBean var9 = var8.getSelectSource();
            var5 = var2;
            if (var9 != null) {
               AudioInfoBean var10 = var9.getSelectAduio();
               var5 = var2;
               if (var10 != null) {
                  var5 = var10.getTransLanguage();
                  if (var5 == null) {
                     var5 = var2;
                  }
               }
            }
         }

         var7.u(false, var5);
         ((TextView)this.ua(R$id.mTvSubtitle)).setVisibility(8);
      }
   }

   public boolean onKeyDown(int var1, KeyEvent var2) {
      ne.k.f(var2, "event");
      var1 = R$id.mInfoBar;
      if (((MFInfoBar)this.ua(var1)).m0() || ((MFInfoBar)this.ua(var1)).l0()) {
         ((MFInfoBar)this.ua(var1)).s0();
      }

      eb.g var6 = this.v1;
      boolean var5 = false;
      if (var6 != null) {
         return false;
      }

      int var3 = var2.getKeyCode();
      if (var3 != 4) {
         var6 = null;
         Object var7 = null;
         Object var8 = null;
         if (var3 != 7) {
            if (var3 != 85) {
               switch (var3) {
                  case 19:
                     if (((MFInfoBar)this.ua(var1)).m0()) {
                        ((MFInfoBar)this.ua(var1)).w0();
                        return var5;
                     }

                     if (((MFInfoBar)this.ua(var1)).l0()) {
                        ((MFInfoBar)this.ua(var1)).U();
                     } else {
                        ((MFInfoBar)this.ua(var1)).A0();
                     }

                     return true;
                  case 20:
                     ed.d var13 = this.z1;
                     if (var13 == null) {
                        ne.k.r("mVideoView");
                        var13 = (ed.d)var8;
                     }

                     if (!var13.r() && ((MFInfoBar)this.ua(var1)).k0()) {
                        ((MFInfoBar)this.ua(var1)).setAdVisible(false);
                     } else {
                        if (((MFInfoBar)this.ua(var1)).m0()) {
                           ((MFInfoBar)this.ua(var1)).w0();
                           return var5;
                        }

                        boolean var23 = var5;
                        if (((MFInfoBar)this.ua(var1)).m0()) {
                           return var23;
                        }

                        ((MFInfoBar)this.ua(var1)).setSettingVisibility(true);
                     }

                     return true;
                  case 21:
                  case 22:
                     if (((MFInfoBar)this.ua(var1)).m0()) {
                        return var5;
                     }

                     boolean var21 = var5;
                     if (((MFInfoBar)this.ua(var1)).l0()) {
                        return var21;
                     }

                     ((MFInfoBar)this.ua(var1)).A0();
                     ((MFInfoBar)this.ua(var1)).x0();
                     return true;
                  case 23:
                     break;
                  default:
                     return var5;
               }
            }

            boolean var19 = var5;
            if (var2.getRepeatCount() != 0) {
               return var19;
            }

            if (((MFInfoBar)this.ua(var1)).m0()) {
               return var5;
            }

            if (((MFInfoBar)this.ua(var1)).getState() != 7
               && ((MFInfoBar)this.ua(var1)).getState() != 6
               && ((MFInfoBar)this.ua(var1)).getState() != 4
               && ((MFInfoBar)this.ua(var1)).getState() != 0
               && ((MFInfoBar)this.ua(var1)).getState() != 1
               && ((MFInfoBar)this.ua(var1)).getState() != 9
               && ((MFInfoBar)this.ua(var1)).getState() != -1
               && ((MFInfoBar)this.ua(var1)).getState() != -3
               && ((MFInfoBar)this.ua(var1)).getState() != -2
               && ((MFInfoBar)this.ua(var1)).getState() != 10) {
               var7 = this.z1;
               ed.d var11 = (ed.d)var7;
               if (var7 == null) {
                  ne.k.r("mVideoView");
                  var11 = null;
               }

               if (var11.r()) {
                  this.Bc();
                  this.g1 = true;
               } else {
                  this.Oc();
                  this.g1 = false;
                  if (this.N1) {
                     ((MFInfoBar)this.ua(var1)).X();
                     ed.d var12 = this.z1;
                     if (var12 == null) {
                        ne.k.r("mVideoView");
                        var12 = null;
                     }

                     var12.w(0L);
                     this.N1 = false;
                  }
               }
            }
         } else {
            ed.d var10 = this.z1;
            if (var10 == null) {
               ne.k.r("mVideoView");
               var10 = (ed.d)var7;
            }

            boolean var16 = var5;
            if (var10.r()) {
               return var16;
            }

            var16 = var5;
            if (!((MFInfoBar)this.ua(var1)).k0()) {
               return var16;
            }

            ((MFInfoBar)this.ua(var1)).N();
         }
      } else if (((MFInfoBar)this.ua(var1)).l0()) {
         ((MFInfoBar)this.ua(var1)).U();
      } else {
         boolean var4 = var5;
         if (!((MFInfoBar)this.ua(var1)).m0()) {
            return var4;
         }

         ((MFInfoBar)this.ua(var1)).setSettingVisibility(false);
      }

      return true;
   }

   public final void pc(HashMap var1, String var2) {
      com.module.basemvp.a var21;
      String var23;
      String var15;
      ne.k.f(var1, "map");
      if (!var1.isEmpty()) {
         cc.h0 var6 = cc.h0.a;
         h0.a var4 = ((cc.h0.a) null).c;
         List var5 = var6.i(var4);
         List var20 = var6.j(var4);
         int var3;
         if (var5 != null && !var5.isEmpty()) {
            var3 = 0;
         } else {
            var3 = 1;
         }

         if (var3 != 0) {
            var3 = cc.s.a.a();
            if (var3 == 0) {
               var3 = 20900;
            }

            label40: {
               androidx.fragment.app.e var12 = this.C6();
               ne.k.d(var12, "null cannot be cast to non-null type com.module.basemvp.BaseMVPActivity<*>");
               var21 = (com.module.basemvp.a)var12;
               xa.x var16 = xa.x.a;
               Context var13 = this.M8();
               ne.k.e(var13, "requireContext()");
               var23 = var16.b(var13, String.valueOf(var3), false);
               AssetData var14 = this.A0;
               if (var14 != null) {
                  var15 = var14.getContentId();
                  if (var15 != null) {
                     break label40;
                  }
               }

               var15 = "";
            }

            label35: {
               AssetData var17 = this.A0;
               if (var17 != null) {
                  var2 = var17.getName();
                  if (var2 != null) {
                     break label35;
                  }
               }

               var2 = "";
            }

            var21.Z5(var3, false, null, var23, "apk", "vod", var15, var2, "", "", (Integer)null);
            this.T0 = false;
            this.R0 = true;
            this.S0 = true;
         } else {
            ne.u var10 = new ne.u();
            ne.u var11 = new ne.u();
            ne.u var24 = new ne.u();
            ne.u var22 = new ne.u();
            ArrayList var9 = new ArrayList();
            ne.u var7 = new ne.u();
            var7.a = new ArrayList();
            this.Q0.clear();
            Disposable var8 = this.C1;
            if (var8 != null) {
               var8.dispose();
            }

            this.C1 = Observable.create(new m0(var1, var24, var22, this, var9, var11, var10, var20))
               .compose(u2.f.a())
               .subscribe(new n0(new n1$i(var7, var22, this, var9, var2)), new o0(n1$j.a), new p0());
         }
      }
   }

   @Override
   public void q4() {
      int var1 = R$id.mInfoBar;
      if (((MFInfoBar)this.ua(var1)).getState() == 1) {
         ((MFInfoBar)this.ua(var1)).setStatus(3);
      }
   }

   @Override
   protected void q9() {
   }

   @Override
   public void r4() {
      int var1 = R$id.mInfoBar;
      if (((MFInfoBar)this.ua(var1)).getState() != 0 && ((MFInfoBar)this.ua(var1)).getState() != 2) {
         ((MFInfoBar)this.ua(var1)).setStatus(1);
      }
   }

   @ye.m(threadMode = ThreadMode.MAIN)
   public final void stopVodPlayMessage(StopVodPlayEvent var1) {
      ne.k.f(var1, "event");
      this.Jd();
   }

   @ye.m(threadMode = ThreadMode.MAIN)
   public final void subTitleDowmloadCompleteMessage(SubtitleDownloadFinishEvent var1) {
      ne.k.f(var1, "event");
      if (ne.k.a(this.Z0, var1.getProgramId())) {
         this.ed();
      }
   }

   @Override
   public void t(String var1, String var2, long var3) {
      ne.k.f(var1, "adName");
      ne.k.f(var2, "path");
   }

   @Override
   public void u1() {
   }

   public View ua(int var1) {
      Map var4 = this.R1;
      View var3 = (View)var4.get(var1);
      View var2 = var3;
      if (var3 == null) {
         var2 = this.n7();
         if (var2 != null) {
            var2 = var2.findViewById(var1);
            if (var2 != null) {
               var4.put(var1, var2);
               return var2;
            }
         }

         var2 = null;
      }

      return var2;
   }

   @Override
   public void w0(int var1) {
      if (var1 == 0) {
         String var2 = ((MFInfoBar)this.ua(R$id.mInfoBar)).getProgramTitle();
         if (rb.a.g(var2)) {
            ha.c0 var3 = ha.c0.M0.b("vod", var2);
            androidx.fragment.app.o var4 = this.N8();
            ne.k.e(var4, "requireFragmentManager()");
            var3.E9(var4, "FeedbackDialog");
         }
      }
   }

   @Override
   public void w5(int var1) {
      if (this.G0 != var1) {
         Dc(this, var1, false, 2, null);
      }
   }

   @Override
   public void w6() {
      String var10;
      db.w0 var3 = this.P1;
      boolean var2 = false;
      boolean var1 = var2;
      if (var3 != null) {
         var1 = var2;
         if (var3.isShowing()) {
            var1 = true;
         }
      }

      if (var1) {
         var3 = this.P1;
         if (var3 != null) {
            var3.dismiss();
         }
      }

      xa.x0 var5 = xa.x0.a;
      if (!var5.z()) {
         ArrayList var6;
         String var7;
         label22: {
            var6 = new ArrayList();
            var7 = cc.h0.a.l();
            AssetData var9 = this.A0;
            if (var9 != null) {
               String var4 = var9.getName();
               var10 = var4;
               if (var4 != null) {
                  break label22;
               }
            }

            var10 = "";
         }

         var5.C(null, var6, false, var7, "EC11", "11", var10, "", ((cc.h0.a) null).c.b(), "", "");
         Context var11 = this.J6();
         ne.k.c(var11);
         var5.F(var11);
         var5.E(this.Q1);
      }
   }

   public final boolean wd() {
      String var6;
      String var10;
      if (!this.p9()) {
         return false;
      }

      if (!this.R0) {
         xa.p1.h(this.J6(), this.j7(R$string.load_audio_tip));
         return false;
      }

      if (!this.h1) {
         xa.p1.h(this.J6(), this.j7(R$string.play_not_vip));
         return false;
      }

      if (this.E1.isEmpty()) {
         xa.p1.h(this.J6(), this.k7(R$string.vod_play_no_source_available, xa.w.a.G()));
         return false;
      }

      td.h var1 = new td.h();
      this.w1 = var1;
      var1.Z9(this.Wb());
      var1 = this.w1;
      if (var1 != null) {
         var1.ca(this.m1);
      }

      td.h var3 = this.w1;
      if (var3 != null) {
         label49: {
            AssetData var5 = this.A0;
            if (var5 != null) {
               String var2 = var5.getContentId();
               var6 = var2;
               if (var2 != null) {
                  break label49;
               }
            }

            var6 = "";
         }

         var3.aa(var6);
      }

      var1 = this.w1;
      if (var1 != null) {
         var1.Y9(this.Z0);
      }

      var1 = this.w1;
      if (var1 != null) {
         var1.da(this.o1, this.n1, this.p1, this.q1);
      }

      var1 = this.w1;
      if (var1 != null) {
         var1.E9(this.I6(), "SelectSubTitleAndAudioDialog");
      }

      var1 = this.w1;
      if (var1 != null) {
         Dialog var11 = var1.r9();
         if (var11 != null) {
            var11.setOnDismissListener(new d0(this));
         }
      }

      var1 = this.w1;
      if (var1 != null) {
         var1.ba(new n1$y(this));
      }

      return true;
   }

   @Override
   public void x2() {
      db.w0 var3 = this.P1;
      boolean var2 = false;
      boolean var1 = var2;
      if (var3 != null) {
         var1 = var2;
         if (var3.isShowing()) {
            var1 = true;
         }
      }

      if (var1) {
         var3 = this.P1;
         if (var3 != null) {
            var3.dismiss();
         }
      }

      xa.x0.a.x(true);
   }

   @Override
   public void x4(int var1) {
      this.Xc(var1);
   }

   @Override
   public boolean x9() {
      return this.z0;
   }

   @Override
   public void z2() {
      this.cd();
   }

   static com.lzy.okgo.model.Progress Aa(ud.n1 p0) {
      return p0.y1;
   }

   static void Ab(ud.n1 p0, java.util.HashMap p1) {
      p0.dd(p1);
   }

   static java.lang.String Ba(ud.n1 p0) {
      return p0.s1;
   }

   static void Bb(ud.n1 p0, com.titan.ranger.bean.Program p1) {
      p0.j1 = p1;
   }

   static int Ca(ud.n1 p0) {
      return p0.q1;
   }

   static void Cb(ud.n1 p0, boolean p1) {
      p0.X0 = p1;
   }

   static int Da(ud.n1 p0) {
      return p0.p1;
   }

   static void Db(ud.n1 p0) {
      p0.ed();
   }

   static boolean Ea(ud.n1 p0) {
      return p0.o1;
   }

   static void Eb(ud.n1 p0, com.titan.ranger.bean.Program p1, com.advertlib.bean.AdInfoWrapper p2) {
      p0.ud(p1, p2);
   }

   static java.util.List Fa(ud.n1 p0) {
      return p0.Q0;
   }

   static void Fb(ud.n1 p0) {
      p0.vd();
   }

   static void G9(ud.n1 p0, io.reactivex.ObservableEmitter p1) {
      gc(p0, p1);
   }

   static java.lang.String Ga(ud.n1 p0) {
      return p0.a1;
   }

   static void Gb(ud.n1 p0, int p1) {
      p0.yd(p1);
   }

   static boolean H9(me.l p0, java.lang.Object p1) {
      return yc(p0, p1);
   }

   static com.request.result.AssetData Ha(ud.n1 p0) {
      return p0.A0;
   }

   static boolean Hb(ud.n1 p0, java.util.List p1, int p2) {
      return p0.Kd(p1, p2);
   }

   static void I9(me.l p0, java.lang.Object p1) {
      Ic(p0, p1);
   }

   static boolean Ia(ud.n1 p0) {
      return p0.O0;
   }

   static void Ib(ud.n1 p0, java.util.HashMap p1) {
      p0.Qd(p1);
   }

   static void J9(me.l p0, java.lang.Object p1) {
      sc(p0, p1);
   }

   static java.lang.String Ja(ud.n1 p0) {
      return p0.P0;
   }

   static void K9(me.l p0, java.lang.Object p1) {
      jd(p0, p1);
   }

   static db.w0 Ka(ud.n1 p0) {
      return p0.P1;
   }

   static void L9(java.util.HashMap p0, ne.u p1, ne.u p2, ud.n1 p3, java.util.ArrayList p4, ne.u p5, ne.u p6, java.util.List p7, io.reactivex.ObservableEmitter p8) {
      Hc(p0, p1, p2, p3, p4, p5, p6, p7, p8);
   }

   static com.titan.ranger.bean.Program La(ud.n1 p0) {
      return p0.l1;
   }

   static void M9(ud.n1 p0, io.reactivex.ObservableEmitter p1) {
      ld(p0, p1);
   }

   static td.d Ma(ud.n1 p0) {
      return p0.u1;
   }

   static boolean N9(me.l p0, java.lang.Object p1) {
      return Dd(p0, p1);
   }

   static java.util.List Na(ud.n1 p0) {
      return p0.E1;
   }

   static void O9(ud.n1 p0, android.view.View p1) {
      mc(p0, p1);
   }

   static int Oa(ud.n1 p0) {
      return p0.W0;
   }

   static void P9(me.l p0, java.lang.Object p1) {
      Od(p0, p1);
   }

   static int Pa(ud.n1 p0) {
      return p0.U0;
   }

   static void Q9(me.l p0, java.lang.Object p1) {
      ic(p0, p1);
   }

   static java.lang.String Qa(ud.n1 p0) {
      return p0.Z0;
   }

   static void R9(com.request.result.AssetData p0, int p1, ud.n1 p2, com.request.result.SimpleProgramList p3, int p4, ne.s p5) {
      Rc(p0, p1, p2, p3, p4, p5);
   }

   static int Ra(ud.n1 p0) {
      return p0.n1;
   }

   static void S9() {
      Kc();
   }

   static java.util.List Sa(ud.n1 p0) {
      return p0.G1;
   }

   static void T9(ne.u p0) {
      Tb(p0);
   }

   static bb.g Ta(ud.n1 p0) {
      return p0.Yb();
   }

   static void U9(ud.n1 p0) {
      td(p0);
   }

   static ed.d Ua(ud.n1 p0) {
      return p0.z1;
   }

   static void V9() {
      tc();
   }

   static com.module.bean.QualityBean Va(ud.n1 p0) {
      return p0.F1;
   }

   static void W9(me.l p0, java.lang.Object p1) {
      Pd(p0, p1);
   }

   static com.titan.ranger.bean.Program Wa(ud.n1 p0) {
      return p0.j1;
   }

   static void X9(me.l p0, java.lang.Object p1) {
      hc(p0, p1);
   }

   static java.lang.String Xa(ud.n1 p0) {
      return p0.y0;
   }

   static java.util.List Y9(ud.n1 p0, com.request.result.StartPlayVODResultData p1, ne.u p2, ne.u p3) {
      return wc(p0, p1, p2, p3);
   }

   static void Ya(ud.n1 p0, java.util.List p1, java.lang.String p2) {
      p0.ec(p1, p2);
   }

   static void Z9(me.l p0, java.lang.Object p1) {
      Hd(p0, p1);
   }

   static void Za(ud.n1 p0, com.module.bean.DefinitionBean p1) {
      p0.fc(p1);
   }

   static void aa(ud.n1 p0, io.reactivex.ObservableEmitter p1) {
      hd(p0, p1);
   }

   static void ab(ud.n1 p0) {
      p0.kc();
   }

   static void ba(me.l p0, java.lang.Object p1) {
      Id(p0, p1);
   }

   static boolean bb(ud.n1 p0) {
      return p0.i1;
   }

   static void ca(java.util.HashMap p0, ne.u p1, ne.u p2, ud.n1 p3, java.util.ArrayList p4, ne.u p5, ne.u p6, java.util.List p7, io.reactivex.ObservableEmitter p8) {
      qc(p0, p1, p2, p3, p4, p5, p6, p7, p8);
   }

   static boolean cb(ud.n1 p0) {
      return p0.x1;
   }

   static void da(me.l p0, java.lang.Object p1) {
      rc(p0, p1);
   }

   static boolean db(ud.n1 p0) {
      return p0.N1;
   }

   static void ea(me.l p0, java.lang.Object p1) {
      uc(p0, p1);
   }

   static void eb(ud.n1 p0, com.titan.ranger.bean.Program p1) {
      p0.Ec(p1);
   }

   static void fa(ud.n1 p0, java.lang.String p1, java.util.List p2, io.reactivex.ObservableEmitter p3) {
      Nd(p0, p1, p2, p3);
   }

   static void fb(ud.n1 p0) {
      p0.Uc();
   }

   static void ga(me.l p0, java.lang.Object p1) {
      id(p0, p1);
   }

   static void gb(ud.n1 p0) {
      p0.Vc();
   }

   static java.lang.Boolean ha(ud.n1 p0, com.titan.ranger.bean.Program p1) {
      return Gd(p0, p1);
   }

   static void hb(ud.n1 p0, io.reactivex.disposables.Disposable p1) {
      p0.M1 = p1;
   }

   static java.util.HashMap ia(me.l p0, java.lang.Object p1) {
      return zc(p0, p1);
   }

   static void ib(ud.n1 p0, boolean p1) {
      p0.h1 = p1;
   }

   static void ja(ud.n1 p0, io.reactivex.ObservableEmitter p1) {
      Pb(p0, p1);
   }

   static void jb(ud.n1 p0, eb.g p1) {
      p0.v1 = p1;
   }

   static void ka(me.l p0, java.lang.Object p1) {
      nd(p0, p1);
   }

   static void kb(ud.n1 p0, java.lang.String p1) {
      p0.s1 = p1;
   }

   static void la(me.l p0, java.lang.Object p1) {
      md(p0, p1);
   }

   static void lb(ud.n1 p0, int p1) {
      p0.q1 = p1;
   }

   static void ma(me.l p0, java.lang.Object p1) {
      vc(p0, p1);
   }

   static void mb(ud.n1 p0, int p1) {
      p0.p1 = p1;
   }

   static void na(me.l p0, java.lang.Object p1) {
      Jc(p0, p1);
   }

   static void nb(ud.n1 p0, boolean p1) {
      p0.o1 = p1;
   }

   static void oa(ud.n1 p0, android.content.DialogInterface p1) {
      xd(p0, p1);
   }

   static void ob(ud.n1 p0, boolean p1) {
      p0.T0 = p1;
   }

   static void pa(ud.n1 p0) {
      rd(p0);
   }

   static void pb(ud.n1 p0, boolean p1) {
      p0.S0 = p1;
   }

   static void qa(me.l p0, java.lang.Object p1) {
      Qb(p0, p1);
   }

   static void qb(ud.n1 p0, boolean p1) {
      p0.R0 = p1;
   }

   static void ra(ud.n1 p0, com.request.bean.SubTitleItemData p1) {
      fd(p0, p1);
   }

   static void rb(ud.n1 p0, db.w0 p1) {
      p0.P1 = p1;
   }

   static boolean sa(me.l p0, java.lang.Object p1) {
      return Ac(p0, p1);
   }

   static void sb(ud.n1 p0, int p1) {
      p0.W0 = p1;
   }

   static int ta(com.request.result.TotalMovieListItem p0, com.request.result.TotalMovieListItem p1) {
      return xc(p0, p1);
   }

   static void tb(ud.n1 p0, int p1) {
      p0.U0 = p1;
   }

   static void ub(ud.n1 p0, java.lang.String p1) {
      p0.r1 = p1;
   }

   static void va(ud.n1 p0, java.util.HashMap p1) {
      p0.Jb(p1);
   }

   static void vb(ud.n1 p0, int p1) {
      p0.n1 = p1;
   }

   static void wa(ud.n1 p0, com.titan.ranger.bean.Program p1) {
      p0.Ob(p1);
   }

   static void wb(ud.n1 p0, boolean p1) {
      p0.J1 = p1;
   }

   static boolean xa(ud.n1 p0, int p1) {
      return p0.Ub(p1);
   }

   static void xb(ud.n1 p0, boolean p1) {
      p0.i1 = p1;
   }

   static io.reactivex.disposables.Disposable ya(ud.n1 p0) {
      return p0.M1;
   }

   static void yb(ud.n1 p0, boolean p1) {
      p0.x1 = p1;
   }

   static eb.g za(ud.n1 p0) {
      return p0.v1;
   }

   static void zb(ud.n1 p0, boolean p1) {
      p0.N1 = p1;
   }

   static void Qc(n1 p0, boolean p1, int p2, Object p3) {
      if ((p2 & 1) != 0) {
         p1 = false;
      }
      p0.Pc(p1);
   }

   static void Fd(n1 p0, com.titan.ranger.bean.Program p1, boolean p2, boolean p3, int p4, Object p5) {
      if ((p4 & 2) != 0) {
         p2 = false;
      }
      if ((p4 & 4) != 0) {
         p3 = false;
      }
      p0.Ed(p1, p2, p3);
   }

   static void zd(n1 p0, int p1, int p2, Object p3) {
      if ((p2 & 1) != 0) {
         p1 = -1;
      }
      p0.yd(p1);
   }

   static void oc(n1 p0, boolean p1, int p2, Object p3) {
      if ((p2 & 1) != 0) {
         p1 = true;
      }
      p0.nc(p1);
   }

   static void Dc(n1 p0, int p1, boolean p2, int p3, Object p4) {
      if ((p3 & 2) != 0) {
         p2 = false;
      }
      p0.Cc(p1, p2);
   }

   static boolean Nb(n1 p0, com.titan.ranger.bean.Program p1, int p2, int p3, Object p4) {
      if ((p3 & 2) != 0) {
         p2 = -1;
      }
      return p0.Mb(p1, p2);
   }

   static void Gc(n1 p0, java.util.HashMap p1, String p2, boolean p3, int p4, Object p5) {
      if ((p4 & 4) != 0) {
         p3 = false;
      }
      p0.Fc(p1, p2, p3);
   }
}
