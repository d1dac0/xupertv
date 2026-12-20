package com.vod.ui.activity;

import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewStub;
import android.view.View.OnKeyListener;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.TextView;
import be.x;
import ce.j;
import com.core.sysopt.mark.vod.category.VodCategoryRootView;
import com.module.view.LoadingView;
import com.open.leanback.widget.VerticalGridView;
import com.request.result.ChildColumn;
import com.request.result.GetShelveResult;
import com.request.result.RecommendColumnContentDataBean;
import com.vod.R$color;
import com.vod.R$id;
import com.vod.R$layout;
import com.vod.R$string;
import com.zhy.autolayout.AutoLinearLayout;
import fa.d;
import h2.b;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import k2.h;
import kd.l2;
import kd.v1;
import nd.m;
import ne.k;
import pd.u;
import sd.a1;
import sd.b1;
import sd.c1;
import sd.d1;
import sd.e1;
import sd.f1;
import sd.g1;
import sd.h1;
import sd.i1;
import sd.j1;
import sd.k1;
import sd.u0;
import sd.v0;
import sd.w0;
import sd.x0;
import sd.y0;
import sd.z0;
import u2.f;
import xa.b0;
import xa.l;
import xa.m1;
import xa.o0;
import xa.y;

public final class VodCategoryActivity extends com.module.basemvp.a implements m {
   public static final VodCategoryActivity$a C0 = new VodCategoryActivity$a(null);
   private final VodCategoryActivity$e A0;
   public Map B0;
   private final String E;
   private int F;
   private int G;
   private int H;
   private boolean I;
   public int J;
   public String K;
   public String L;
   private int M;
   private int N;
   private int O;
   private int V;
   private int W;
   private boolean X;
   private v1 Y;
   private l2 Z;
   private ArrayList g0;
   private ArrayList h0;
   private ChildColumn i0;
   public boolean j0;
   private boolean k0;
   private boolean l0;
   public int m0;
   public String n0;
   public String o0;
   private boolean p0;
   public String q0;
   private String r0;
   private List s0;
   public int t0;
   private HashMap u0;
   private Disposable v0;
   private final VodCategoryActivity$d w0;
   private final OnKeyListener x0;
   private final com.open.leanback.widget.a.c y0;
   private final VodCategoryActivity$f z0;

   public VodCategoryActivity() {
      super();
      this.B0 = new LinkedHashMap();
      this.E = VodCategoryActivity.class.getSimpleName();
      this.F = 1;
      this.G = 1;
      this.J = -1;
      this.K = "";
      this.L = "";
      this.M = 1;
      this.O = 1;
      this.W = -1;
      this.Z = new l2();
      this.g0 = new ArrayList();
      this.h0 = new ArrayList();
      this.l0 = true;
      this.n0 = "";
      this.o0 = "";
      this.q0 = "";
      this.t0 = -1;
      this.u0 = new HashMap();
      this.w0 = new VodCategoryActivity$d(this, Looper.getMainLooper());
      this.x0 = new f1(this);
      this.y0 = new g1(this);
      this.z0 = new VodCategoryActivity$f(this);
      this.A0 = new VodCategoryActivity$e(this);
   }

   private static final boolean O6(VodCategoryActivity var0, KeyEvent var1) {
      ne.k.f(var0, "this$0");
      if (var1.getKeyCode() == 19 && ((VerticalGridView)var0.C6(R$id.mGridProgram)).getSelectedPosition() < 6 && var0.F != 1) {
         if (var1.getAction() == 0 && !var0.I) {
            var0.I = true;
            var0.o7();
            return true;
         }

         if (var1.getAction() == 1) {
            var0.I = false;
         }
      }

      if (var1.getAction() == 0
         && var1.getKeyCode() == 21
         && (var0.Z.getItemCount() == 0 || ((VerticalGridView)var0.C6(R$id.mGridProgram)).getSelectedPosition() % 6 == 0)) {
         ((ImageView)var0.C6(R$id.mIvArrow)).setVisibility(8);
         int var2 = R$id.mVInterval;
         var0.C6(var2).setVisibility(0);
         String var3 = var0.E;
         StringBuilder var4 = new StringBuilder();
         var4.append("isFilter  ");
         var4.append(var0.p0);
         h2.b.b(var3, var4.toString());
         if (!var0.j0 && var0.p0) {
            ((AutoLinearLayout)var0.C6(R$id.mLlFilter)).requestFocus();
         } else {
            var0.C6(var2).post(new v0(var0));
            ((VerticalGridView)var0.C6(R$id.mGridCategory)).requestFocus();
         }

         return true;
      } else {
         return false;
      }
   }

   private static final void P6(VodCategoryActivity var0) {
      ne.k.f(var0, "this$0");
      ((HorizontalScrollView)var0.C6(R$id.mScrollView)).scrollTo(0, 0);
   }

   private static final void Q6(VodCategoryActivity var0) {
      ne.k.f(var0, "this$0");
      var0.n7();
   }

   private static final void R6(VodCategoryActivity var0, View var1) {
      ne.k.f(var0, "this$0");
      if (var0.l0) {
         var0.s7();
      }
   }

   private static final void S6(VodCategoryActivity var0, View var1) {
      ne.k.f(var0, "this$0");
      m1 var2 = m1.a;
      var2.o(9);
      var2.j();
      var2.D();
      xa.y.a.b(var0.S4(), FilterActivity.class);
   }

   public static boolean A6(VodCategoryActivity var0) {
      return m7(var0);
   }

   public static void B6(VodCategoryActivity var0, List var1) {
      l7(var0, var1);
   }

   public static void e6(me.l var0, Object var1) {
      j7(var0, var1);
   }

   public static boolean g6(VodCategoryActivity var0, View var1, int var2, KeyEvent var3) {
      return g7(var0, var1, var2, var3);
   }

   public static void h6(me.l var0, Object var1) {
      k7(var0, var1);
   }

   public static void i6(me.l var0, Object var1) {
      c7(var0, var1);
   }

   public static x j6(List var0, VodCategoryActivity var1) {
      return b7(var0, var1);
   }

   public static void l6(VodCategoryActivity var0) {
      Q6(var0);
   }

   public static void p6(VodCategoryActivity var0, View var1) {
      R6(var0, var1);
   }

   public static void q6(VodCategoryActivity var0) {
      P6(var0);
   }

   public static boolean r6(VodCategoryActivity var0, KeyEvent var1) {
      return O6(var0, var1);
   }

   public static void s6(VodCategoryActivity var0) {
      h7(var0);
   }

   public static void t6(me.l var0, Object var1) {
      d7(var0, var1);
   }

   public static boolean w6(VodCategoryActivity var0, KeyEvent var1) {
      return e7(var0, var1);
   }

   public static void x6(VodCategoryActivity var0) {
      f7(var0);
   }

   public static boolean y6(me.l var0, Object var1) {
      return i7(var0, var1);
   }

   public static void z6(VodCategoryActivity var0, View var1) {
      S6(var0, var1);
   }

   public static final v1 D6(VodCategoryActivity var0) {
      return var0.Y;
   }

   public static final HashMap E6(VodCategoryActivity var0) {
      return var0.u0;
   }

   public static final ChildColumn F6(VodCategoryActivity var0) {
      return var0.i0;
   }

   public static final int G6(VodCategoryActivity var0) {
      return var0.V;
   }

   public static final int H6(VodCategoryActivity var0) {
      return var0.N;
   }

   public static final int I6(VodCategoryActivity var0, int var1) {
      return var0.V6(var1);
   }

   public static final void J6(VodCategoryActivity var0, int var1) {
      var0.Z6(var1);
   }

   public static final void K6(VodCategoryActivity var0, int var1) {
      var0.p7(var1);
   }

   public static final void L6(VodCategoryActivity var0, int var1) {
      var0.W = var1;
   }

   public static final void M6(VodCategoryActivity var0, int var1) {
      var0.V = var1;
   }

   public static final void N6(VodCategoryActivity var0, int var1) {
      var0.H = var1;
   }

   private final String T6(ChildColumn var1) {
      String var3;
      if (var1 != null) {
         var3 = var1.getAlias();
      } else {
         var3 = null;
      }

      boolean var2 = rb.a.d(var3);
      String var4 = "";
      String var5;
      if (var2) {
         var3 = var4;
         if (var1 == null) {
            return var3;
         }

         var3 = var1.getName();
         var5 = var3;
         if (var3 == null) {
            var3 = var4;
            return var3;
         }
      } else {
         var3 = var4;
         if (var1 == null) {
            return var3;
         }

         var3 = var1.getAlias();
         var5 = var3;
         if (var3 == null) {
            var3 = var4;
            return var3;
         }
      }

      return var5;
   }

   private final void U6() {
      if (!super.B) {
         this.t0 = this.getIntent().getIntExtra("extra_parent_column_id", -1);
         this.J = this.getIntent().getIntExtra("extra_column_id", -1);
         String var3 = this.getIntent().getStringExtra("extra_column_code");
         String var2 = "";
         String var1 = var3;
         if (var3 == null) {
            var1 = "";
         }

         this.K = var1;
         var3 = this.getIntent().getStringExtra("extra_column_name");
         var1 = var3;
         if (var3 == null) {
            var1 = "";
         }

         this.L = var1;
         this.j0 = this.getIntent().getBooleanExtra("extra_restrict", false);
         var3 = this.getIntent().getStringExtra("extra_category_type");
         var1 = var3;
         if (var3 == null) {
            var1 = "";
         }

         this.o0 = var1;
         this.m0 = this.getIntent().getIntExtra("extra_category_index", 0);
         var3 = this.getIntent().getStringExtra("extra_play_entrance");
         var1 = var3;
         if (var3 == null) {
            var1 = "";
         }

         this.n0 = var1;
         var1 = this.getIntent().getStringExtra("extra_category_selected_alias");
         if (var1 == null) {
            var1 = var2;
         }

         this.q0 = var1;
      }

      this.k0 = ne.k.a(this.o0, fa.d.a.r());
   }

   private final int V6(int var1) {
      int var2 = var1 / 12;
      if (var1 % 12 == 0) {
         var1 = var2;
      } else {
         var1 = var2 + 1;
      }

      return var1 + (this.F - 1);
   }

   private final int X6(int var1) {
      int var2 = var1 / 12;
      if (var1 % 12 == 0) {
         var1 = var2;
      } else {
         var1 = var2 + 1;
      }

      return var1;
   }

   private final String Y6(ChildColumn var1) {
      if (!rb.a.d(this.n0)) {
         StringBuilder var4 = new StringBuilder();
         var4.append(this.n0);
         var4.append('/');
         var4.append(this.T6(var1));
         return var4.toString();
      }

      if (var1 != null) {
         String var2 = var1.getAlias();
         String var3 = var2;
         if (var2 != null) {
            return var3;
         }
      }

      return "";
   }

   private final void Z6(int var1) {
      if (var1 >= this.F && this.h0.size() > (var1 - this.F) * 12) {
         int var2 = R$id.mGridProgram;
         ((VerticalGridView)this.C6(var2)).scrollToPosition((var1 - this.F) * 12);
         ((VerticalGridView)this.C6(var2)).setSelectedPositionSmooth((var1 - this.F) * 12);
      } else {
         this.H = 1;
         this.G = var1;
         if (this.i0 != null) {
            this.X = true;
            u var4 = (u)this.r5();
            ChildColumn var3 = this.i0;
            ne.k.c(var3);
            var4.Y3(var3.getId(), 12, this.G, 24);
         }
      }
   }

   private final void a7(List var1) {
      Disposable var2 = this.v0;
      if (var2 != null) {
         var2.dispose();
      }

      this.v0 = Observable.fromCallable(new y0(var1, this))
         .compose(u2.f.b())
         .subscribe(new z0(new VodCategoryActivity$b(this)), new a1(VodCategoryActivity$c.a));
   }

   private static final x b7(List var0, VodCategoryActivity var1) {
      ne.k.f(var0, "$list");
      ne.k.f(var1, "this$0");

      for (ChildColumn var2 : (List<ChildColumn>)var0) {
         l var3 = xa.l.a;
         String var5 = var3.e(var2.getPosterList(), ((o0.a) null).b.b());
         String var4 = var3.e(var2.getPosterList(), ((o0.a) null).d.b());
         if (var5 != null && var4 != null) {
            Drawable var8 = var3.c(var5);
            Drawable var7 = var3.c(var4);
            if (var8 != null && var7 != null) {
               var1.u0.put(var2.getId(), new db.f(var8, var7, var7));
            }
         }
      }

      return be.x.a;
   }

   private static final void c7(me.l var0, Object var1) {
      ne.k.f(var0, "$tmp0");
      var0.f(var1);
   }

   private static final void d7(me.l var0, Object var1) {
      ne.k.f(var0, "$tmp0");
      var0.f(var1);
   }

   private static final boolean e7(VodCategoryActivity var0, KeyEvent var1) {
      ne.k.f(var0, "this$0");
      int var2 = var1.getAction();
      boolean var3 = false;
      if (var2 == 0) {
         if (var1.getKeyCode() == 19 && ((VerticalGridView)var0.C6(R$id.mGridCategory)).getSelectedPosition() == 0) {
            if (var0.j0) {
               ((AutoLinearLayout)var0.C6(R$id.mLlSearch)).requestFocus();
            } else {
               ((AutoLinearLayout)var0.C6(R$id.mLlFilter)).requestFocus();
            }

            var3 = true;
         } else {
            var3 = false;
         }

         if (var1.getKeyCode() == 22) {
            var2 = R$id.mIvArrow;
            ((ImageView)var0.C6(var2)).setVisibility(0);
            var0.C6(R$id.mVInterval).setVisibility(8);
            ((ImageView)var0.C6(var2)).post(new b1(var0));
         }
      }

      return var3;
   }

   private static final void f7(VodCategoryActivity var0) {
      ne.k.f(var0, "this$0");
      int var1 = R$id.mScrollView;
      ((HorizontalScrollView)var0.C6(var1)).smoothScrollTo(((HorizontalScrollView)var0.C6(var1)).getWidth(), 0);
   }

   private static final boolean g7(VodCategoryActivity var0, View var1, int var2, KeyEvent var3) {
      ne.k.f(var0, "this$0");
      if (var3.getAction() == 0) {
         if (var2 != 19) {
            if (var2 != 20) {
               if (var2 == 22) {
                  var2 = R$id.mIvArrow;
                  ((ImageView)var0.C6(var2)).setVisibility(0);
                  var0.C6(R$id.mVInterval).setVisibility(8);
                  if (!var0.j0 && var1.getId() == R$id.mLlFilter) {
                     var0.p0 = true;
                     String var6 = var0.E;
                     StringBuilder var4 = new StringBuilder();
                     var4.append("isFilter  ");
                     var4.append(var0.p0);
                     var4.append("   mSearchFilterKeyListener ");
                     h2.b.b(var6, var4.toString());
                  }

                  ((ImageView)var0.C6(var2)).post(new w0(var0));
               }
            } else if (!var0.j0 && var1.getId() == R$id.mLlFilter) {
               var0.p0 = false;
               var0.p7(0);
            } else if (var0.j0 && var1.getId() == R$id.mLlSearch) {
               var0.p7(0);
            }
         } else if (!var0.j0 && var1.getId() == R$id.mLlFilter) {
            var0.p0 = false;
         }
      }

      return false;
   }

   private static final void h7(VodCategoryActivity var0) {
      ne.k.f(var0, "this$0");
      int var1 = R$id.mScrollView;
      ((HorizontalScrollView)var0.C6(var1)).smoothScrollTo(((HorizontalScrollView)var0.C6(var1)).getWidth(), 0);
   }

   private static final boolean i7(me.l var0, Object var1) {
      ne.k.f(var0, "$tmp0");
      return (Boolean)var0.f(var1);
   }

   private static final void j7(me.l var0, Object var1) {
      ne.k.f(var0, "$tmp0");
      var0.f(var1);
   }

   private static final void k7(me.l var0, Object var1) {
      ne.k.f(var0, "$tmp0");
      var0.f(var1);
   }

   private static final void l7(VodCategoryActivity var0, List var1) {
      ne.k.f(var0, "this$0");
      if (var0.W == -1) {
         var0.W = ((ChildColumn)((ArrayList)var1).get(0)).getId();
      }
   }

   private static final boolean m7(VodCategoryActivity var0) {
      ne.k.f(var0, "this$0");
      int var2 = R$id.mGridProgram;
      int var1 = ((VerticalGridView)var0.C6(var2)).getSelectedPosition();
      if (var1 < 6) {
         return false;
      }

      ((VerticalGridView)var0.C6(var2)).setSelectedPositionSmooth(var1 - 6);
      return false;
   }

   private final void n7() {
      int var3 = this.V6(this.h0.size());
      this.M = var3;
      int var4 = this.O;
      int var5 = this.N;
      boolean var2 = false;
      boolean var1 = var2;
      if (var4 <= var3) {
         var1 = var2;
         if (var3 <= var5 - 1) {
            var1 = true;
         }
      }

      if (var1) {
         this.H = 2;
         this.O = var3 + 1;
         if (this.i0 != null) {
            u var6 = (u)this.r5();
            ChildColumn var7 = this.i0;
            ne.k.c(var7);
            var6.Y3(var7.getId(), 12, this.O, 24);
         }
      }
   }

   private final void o7() {
      int var1 = this.F;
      int var2 = var1 - 2;
      this.G = var2;
      if (var2 < 1) {
         this.G = 1;
      }

      var2 = this.G;
      this.H = 3;
      if (this.i0 != null) {
         u var4 = (u)this.r5();
         ChildColumn var3 = this.i0;
         ne.k.c(var3);
         var4.Y3(var3.getId(), 12, this.G, (var1 - var2) * 12);
      }
   }

   private final void p7(int var1) {
      if (var1 < this.g0.size()) {
         this.i0 = (ChildColumn)this.g0.get(var1);
         TextView var6 = (TextView)this.C6(R$id.mTextTitle);
         StringBuilder var5 = new StringBuilder();
         var5.append(this.r0);
         var5.append(" > ");
         ChildColumn var2 = this.i0;
         o0.a var4 = null;
         String var7;
         if (var2 != null) {
            var7 = var2.getName();
         } else {
            var7 = null;
         }

         ChildColumn var3 = this.i0;
         String var10;
         if (var3 != null) {
            var10 = var3.getAlias();
         } else {
            var10 = null;
         }

         var5.append(k2.h.c(var7, var10));
         var6.setText(var5.toString());
         o0 var11 = xa.o0.a;
         ChildColumn var14 = this.i0;
         List var8 = null;
         if (var14 != null) {
            var8 = var14.getPosterList();
         }

         var4 = ((o0.a) null).h;
         String var9 = var11.i(var8, var4);
         if (TextUtils.isEmpty(var9)) {
            var9 = var11.i(this.s0, var4);
         }

         VodCategoryRootView var13 = (VodCategoryRootView)this.C6(R$id.rlContent);
         ne.k.e(var13, "rlContent");
         var11.I(this, var9, var13, u2.c.a(this, R$color.color_0b0b0b), null, null, 0);
         this.h0.clear();
         this.Z.d();
         this.Z.C(this.Y6((ChildColumn)this.g0.get(var1)), ((ChildColumn)this.g0.get(var1)).getId());
         this.q7();
         if (this.l0) {
            ((u)this.r5()).F3();
            this.w0.removeMessages(10001);
            this.w0.sendEmptyMessageDelayed(10001, 100L);
         }
      }
   }

   private final void q7() {
      this.M = 1;
      this.O = 1;
      this.F = 1;
      this.H = 0;
      this.N = 0;
      ((TextView)this.C6(R$id.mTextTotal)).setText("");
      ((TextView)this.C6(R$id.mTextPage)).setText("");
      this.Z.E(0);
   }

   private final void r7(ArrayList var1) {
      int var3 = var1.size();
      int var2 = 0;

      while (true) {
         if (var2 >= var3) {
            var2 = -1;
            break;
         }

         if (ne.k.a(this.K, ((ChildColumn)var1.get(var2)).getCode())) {
            break;
         }

         var2++;
      }

      if (var2 != -1) {
         Object var4 = var1.remove(var2);
         ne.k.e(var4, "list.removeAt(index)");
         var1.add(0, (ChildColumn)var4);
      }
   }

   private final void s7() {
      m1 var1 = m1.a;
      var1.o(10);
      if (this.j0) {
         xa.y.a.b(this.S4(), RestrictLevelSearchActivity.class);
      } else {
         var1.o(7);
         xa.y.a.c(this.S4(), VodSearchActivity.class, null, VodCategoryActivity$l.a);
      }
   }

   public View C6(int var1) {
      Map var4 = this.B0;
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
   public void F() {
      ((LoadingView)this.C6(R$id.mLoadingView)).setVisibility(8);
   }

   @Override
   public void H() {
      Disposable var1 = this.v0;
      if (var1 != null) {
         var1.dispose();
      }
   }

   @Override
   public void P(String var1, int var2) {
      ne.k.f(var1, "errCode");
      this.X = false;
      this.O = this.M;
      this.U5(var1, false, "", "", "", "", "");
   }

   @Override
   public void Q(RecommendColumnContentDataBean var1) {
      ne.k.f(var1, "bean");
      this.r0 = var1.getFirstLevelColumnName();
      this.s0 = var1.getParentPosterList();
      List var6 = var1.getColumnList();
      ne.k.d(
         var6,
         "null cannot be cast to non-null type java.util.ArrayList<com.request.result.ChildColumn>{ kotlin.collections.TypeAliasesKt.ArrayList<com.request.result.ChildColumn> }"
      );
      ArrayList var7 = (ArrayList)var6;
      this.g0 = var7;
      if (this.k0) {
         this.r7(var7);
      }

      Iterator var8 = var6.iterator();
      int var2 = 0;
      int var3 = 0;

      while (var8.hasNext()) {
         Object var4 = var8.next();
         if (var2 < 0) {
            ce.j.j();
         }

         if (ne.k.a(((ChildColumn)var4).getAlias(), this.q0)) {
            var3 = var2;
         }

         var2++;
      }

      v1 var9 = new v1();
      this.Y = var9;
      var9.l(ne.y.b(var6));
      v1 var5 = this.Y;
      Object var13 = null;
      v1 var10 = var5;
      if (var5 == null) {
         ne.k.r("mCategoryAdapter");
         var10 = null;
      }

      var10.v(new VodCategoryActivity$h(this));
      var2 = R$id.mGridCategory;
      VerticalGridView var14 = (VerticalGridView)this.C6(var2);
      v1 var11 = this.Y;
      if (var11 == null) {
         ne.k.r("mCategoryAdapter");
         var11 = (v1)var13;
      }

      var14.setAdapter(var11);
      if (var3 != 0) {
         ((VerticalGridView)this.C6(var2)).setSelectedPosition(var3);
      }

      ((VerticalGridView)this.C6(var2)).requestFocus();
      Observable.fromIterable(var6)
         .filter(new h1(VodCategoryActivity$i.a))
         .take(1L)
         .compose(u2.f.a())
         .subscribe(new i1(new VodCategoryActivity$j(this)), new j1(VodCategoryActivity$k.a), new k1(this, var6));
      this.a7(var6);
   }

   @Override
   public void Q0(int var1) {
      this.J = var1;
   }

   @Override
   public void T(String var1, boolean var2) {
      ne.k.f(var1, "errCode");
      if (var2) {
         ChildColumn var6 = new ChildColumn();
         var6.setId(this.J);
         var6.setName(this.L);
         var6.setAlias(this.L);
         this.g0 = ce.j.c(var6);
         v1 var7 = new v1();
         this.Y = var7;
         var7.n(this.g0);
         v1 var5 = this.Y;
         Object var4 = null;
         v1 var8 = var5;
         if (var5 == null) {
            ne.k.r("mCategoryAdapter");
            var8 = null;
         }

         var8.v(new VodCategoryActivity$g(this));
         int var3 = R$id.mGridCategory;
         VerticalGridView var10 = (VerticalGridView)this.C6(var3);
         v1 var9 = this.Y;
         if (var9 == null) {
            ne.k.r("mCategoryAdapter");
            var9 = (v1)var4;
         }

         var10.setAdapter(var9);
         ((VerticalGridView)this.C6(var3)).requestFocus();
         this.W = this.J;
      } else {
         this.U5(var1, false, "", "", "", "", "");
      }
   }

   public ca.a s5() {
      return this.W6();
   }

   public u W6() {
      return new u(this, this);
   }

   @Override
   public void X(GetShelveResult var1, int var2) {
      ne.k.f(var1, "getShelveDataResult");
      if (!rb.a.e(var1.getData().getAssetList())) {
         var2 = this.H;
         if (var2 != 1) {
            if (var2 != 2) {
               if (var2 != 3) {
                  this.F = 1;
                  List var3 = var1.getData().getAssetList();
                  ne.k.c(var3);
                  ArrayList var17 = (ArrayList)var3;
                  this.h0 = var17;
                  this.Z.n(var17);
                  var2 = var1.getData().getAssetListTotalSize();
                  this.Z.E(var2);
                  this.N = this.X6(var2);
                  TextView var5 = (TextView)this.C6(R$id.mTextTotal);
                  ne.x var18 = ne.x.a;
                  String var19 = this.getString(R$string.total, new Object[]{var2});
                  ne.k.e(var19, "getString(R.string.total, totalSize)");
                  String var20 = String.format(var19, Arrays.copyOf(new Object[0], 0));
                  ne.k.e(var20, "format(format, *args)");
                  var5.setText(var20);
                  TextView var6 = (TextView)this.C6(R$id.mTextPage);
                  StringBuilder var21 = new StringBuilder();
                  var21.append(this.M);
                  var21.append('/');
                  var21.append(this.N);
                  var6.setText(var21.toString());
               } else {
                  this.I = false;
                  this.F = this.G;
                  ArrayList var22 = this.h0;
                  List var4 = var1.getData().getAssetList();
                  ne.k.d(var4, "null cannot be cast to non-null type java.util.ArrayList<com.request.result.AssetList>");
                  var22.addAll(0, (ArrayList)var4);
                  l2 var23 = this.Z;
                  List var7 = var1.getData().getAssetList();
                  ne.k.c(var7);
                  var23.notifyItemRangeInserted(0, var7.size());
                  Looper.myQueue().addIdleHandler(new x0(this));
               }
            } else {
               ArrayList var28 = this.h0;
               List var24 = var1.getData().getAssetList();
               ne.k.d(var24, "null cannot be cast to non-null type java.util.ArrayList<com.request.result.AssetList>");
               var28.addAll((ArrayList)var24);
               l2 var25 = this.Z;
               var2 = this.h0.size();
               List var8 = var1.getData().getAssetList();
               ne.k.c(var8);
               var25.notifyItemRangeChanged(var2 - var8.size() - 1, this.h0.size());
            }
         } else {
            this.F = this.G;
            this.h0.clear();
            ArrayList var26 = this.h0;
            List var9 = var1.getData().getAssetList();
            ne.k.d(var9, "null cannot be cast to non-null type java.util.ArrayList<com.request.result.AssetList>");
            var26.addAll((ArrayList)var9);
            this.Z.notifyDataSetChanged();
            TextView var27 = (TextView)this.C6(R$id.mTextPage);
            StringBuilder var10 = new StringBuilder();
            var10.append(this.F);
            var10.append('/');
            var10.append(this.N);
            var27.setText(var10.toString());
            var2 = R$id.mGridProgram;
            ((VerticalGridView)this.C6(var2)).scrollToPosition(0);
            ((VerticalGridView)this.C6(var2)).setSelectedPositionSmooth(0);
         }

         var2 = this.V6(this.h0.size());
         this.M = var2;
         this.O = var2;
      } else {
         if (this.h0.size() == 0) {
            this.h0.clear();
            this.Z.d();
            this.Z.E(0);
            this.q7();
         }

         var2 = this.V6(this.h0.size());
         this.M = var2;
         this.O = var2;
      }
   }

   @Override
   protected void g5() {
      u2.e.e(6, "g");
      this.U6();
      ((VodCategoryRootView)this.C6(R$id.rlContent)).setBackgroundDrawable(u2.c.a(this, R$color.color_0b0b0b));
      if (this.j0) {
         ((ViewStub)this.C6(R$id.mVsBlSearch)).inflate();
         ((TextView)this.C6(R$id.mTvAdultTips)).setVisibility(0);
      } else {
         ((ViewStub)this.C6(R$id.mVsNormalSearch)).inflate();
         ((TextView)this.C6(R$id.mTvAdultTips)).setVisibility(8);
      }

      int var2 = R$id.mLlSearch;
      ((AutoLinearLayout)this.C6(var2)).setOnKeyListener(this.x0);
      int var3 = R$id.mGridCategory;
      VerticalGridView var4 = (VerticalGridView)this.C6(var3);
      ne.k.e(var4, "mGridCategory");
      xa.b0.k(var4, true, false, null);
      int var1 = R$id.mGridProgram;
      var4 = (VerticalGridView)this.C6(var1);
      ne.k.e(var4, "mGridProgram");
      xa.b0.k(var4, true, false, null);
      ((VerticalGridView)this.C6(var3)).setOnKeyInterceptListener(this.y0);
      ((VerticalGridView)this.C6(var1)).setOnChildViewHolderSelectedListener(this.z0);
      ((VerticalGridView)this.C6(var3)).setOnChildSelectedListener(this.A0);
      xa.f1.a((VerticalGridView)this.C6(var1));
      ((VerticalGridView)this.C6(var1)).setOnKeyInterceptListener(new u0(this));
      ((VerticalGridView)this.C6(var1)).setAdapter(this.Z);
      ((VerticalGridView)this.C6(var1)).setWindowAlignmentOffsetPercent(25.0F);
      this.Z.I(this.o0);
      this.Z.D(this.k0);
      this.Z.F(this.j0);
      ((VerticalGridView)this.C6(var1)).setOnLoadMoreListener(new c1(this));
      ((AutoLinearLayout)this.C6(var2)).setOnClickListener(new d1(this));
      if (!this.j0) {
         var1 = R$id.mLlFilter;
         ((AutoLinearLayout)this.C6(var1)).setOnKeyListener(this.x0);
         ((AutoLinearLayout)this.C6(var1)).setOnClickListener(new e1(this));
      }

      u2.e.e(7, "h");
   }

   @Override
   public void h() {
      if (this.J > 0) {
         ((u)this.r5()).J3(this.J, null, 1);
      } else {
         ((u)this.r5()).W3(this.t0, null, 1, this.K);
      }
   }

   @Override
   public boolean onKeyDown(int var1, KeyEvent var2) {
      ne.k.f(var2, "event");
      StringBuilder var4 = new StringBuilder();
      var4.append('d');
      var4.append(var1);
      u2.e.e(3, var4.toString());
      if (((VerticalGridView)this.C6(R$id.mGridProgram)).getFocusedChild() != null) {
         switch (var1) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
               this.V = this.V * 10 + (var1 - 7);
               int var3 = R$id.mTextInputNumber;
               ((TextView)this.C6(var3)).setVisibility(0);
               ((TextView)this.C6(var3)).setText(String.valueOf(this.V));
               this.w0.removeMessages(10002);
               this.w0.sendEmptyMessageDelayed(10002, 3000L);
         }
      }

      return super.onKeyDown(var1, var2);
   }

   @Override
   protected void onDestroy() {
      // The 3 s numeric-input message and the 100 ms focus message must not run
      // after the Activity is gone.
      this.w0.removeCallbacksAndMessages(null);
      super.onDestroy();
   }

   public void setContentView(int var1) {
      u2.e.e(5, "f");
      super.setContentView(var1);
   }

   @Override
   public void x() {
      ((LoadingView)this.C6(R$id.mLoadingView)).setVisibility(0);
   }

   @Override
   protected int z5() {
      return R$layout.activity_vodcategory;
   }
}
