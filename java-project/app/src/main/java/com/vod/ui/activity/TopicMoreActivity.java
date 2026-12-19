package com.vod.ui.activity;

import android.content.Intent;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import be.h;
import be.i;
import com.module.view.LoadingView;
import com.open.leanback.widget.VerticalGridView;
import com.request.result.GetColumnContentsResultData;
import com.vod.R$color;
import com.vod.R$id;
import com.vod.R$layout;
import com.vod.R$mipmap;
import com.vod.R$string;
import com.zhy.autolayout.AutoFrameLayout;
import com.zhy.autolayout.AutoLinearLayout;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kd.r1;
import nd.l;
import ne.k;
import ne.y;
import pd.q;
import xa.b0;
import xa.p1;

public final class TopicMoreActivity extends com.module.basemvp.a implements l {
   public static final TopicMoreActivity$a L = new TopicMoreActivity$a();
   private final h E;
   private final int F;
   private int G;
   private int H;
   private String I;
   private final Runnable J;
   public Map K;

   public TopicMoreActivity() {
      super();
      this.K = new LinkedHashMap();
      this.E = be.i.b(TopicMoreActivity$d.a);
      this.F = 6;
      this.I = "";
      this.J = new Runnable() {
         @Override
         public void run() {
            TopicMoreActivity.r6(TopicMoreActivity.this);
         }
      };
   }

   private final r1 l6() {
      return (r1)this.E.getValue();
   }

   private final void q6(int var1) {
      int var2 = R$id.topicMoreGridview;
      VerticalGridView var3 = (VerticalGridView)this.g6(var2);
      var3.scrollToPosition(this.F * --var1);
      ((VerticalGridView)this.g6(var2)).setSelectedPositionSmooth(var1 * this.F);
   }

   private static final void r6(TopicMoreActivity var0) {
      ne.k.f(var0, "this$0");
      int var1 = var0.G;
      if (var1 != 0 && var1 <= var0.H) {
         var0.q6(var1);
      } else {
         p1.h(var0.S4(), var0.getString(R$string.tip_invalid_pro_number));
      }

      var0.G = 0;
      var1 = R$id.mTextInputNumber;
      ((TextView)var0.g6(var1)).setText("");
      ((TextView)var0.g6(var1)).setVisibility(8);
   }

   private final void s6(List var1) {
      if (!ne.y.j(var1)) {
         var1 = null;
      }

      this.l6().l(var1);
      ((TextView)this.g6(R$id.tvTotalNum)).setText(this.getString(R$string.total_movelist_number, new Object[]{this.l6().getItemCount()}));
      int var2;
      if (this.l6().getItemCount() % this.F == 0) {
         var2 = this.l6().getItemCount() / this.F;
      } else {
         var2 = this.l6().getItemCount() / this.F + 1;
      }

      this.H = var2;
      TextView var4 = (TextView)this.g6(R$id.tvPageNum);
      StringBuilder var3 = new StringBuilder();
      var3.append("1/");
      var3.append(this.H);
      var4.setText(var3.toString());
      var2 = R$id.topicMoreGridview;
      ((VerticalGridView)this.g6(var2)).setAdapter(this.l6());
      VerticalGridView var5 = (VerticalGridView)this.g6(var2);
      ne.k.e(var5, "topicMoreGridview");
      b0.k(var5, true, false, null);
   }

   @Override
   public void a() {
      ((LoadingView)this.g6(R$id.loading)).setVisibility(0);
   }

   @Override
   public void b() {
      ((LoadingView)this.g6(R$id.loading)).setVisibility(8);
   }

   @Override
   public void f2() {
      p1.h(this.S4(), this.getResources().getString(R$string.search_result_hint), R$mipmap.toast_err);
   }

   @Override
   protected void g5() {
      ((AutoFrameLayout)this.g6(R$id.mian_layout)).setBackgroundDrawable(u2.c.a(this, R$color.color_0b0b0b));
      String var2 = this.getIntent().getStringExtra("extra_play_entrance");
      String var1 = var2;
      if (var2 == null) {
         var1 = "";
      }

      this.I = var1;
      this.l6().v(new TopicMoreActivity$b(this));
      this.l6().u(new TopicMoreActivity$c(this));
   }

   public View g6(int var1) {
      Map var4 = this.K;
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
   public void o3(GetColumnContentsResultData var1) {
      ne.k.f(var1, "data");
      ((AutoLinearLayout)this.g6(R$id.llContainer)).setVisibility(0);
      List var2 = var1.getChildColumnList();
      if (var2 != null) {
         this.s6(var2);
      }
   }

   @Override
   protected void onNewIntent(Intent var1) {
      super.onNewIntent(var1);
      // singleTask: a new topic intent arrives here instead of onCreate.
      // Keep it as the current intent and rebuild the screen state from it.
      this.setIntent(var1);
      this.recreate();
   }

   @Override
   public boolean onKeyDown(int var1, KeyEvent var2) {
      ne.k.f(var2, "event");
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
            this.G = this.G * 10 + (var1 - 7);
            int var3 = R$id.mTextInputNumber;
            ((TextView)this.g6(var3)).setVisibility(0);
            ((TextView)this.g6(var3)).setText(String.valueOf(this.G));
            ((TextView)this.g6(var3)).removeCallbacks(this.J);
            ((TextView)this.g6(var3)).postDelayed(this.J, 3000L);
         default:
            return super.onKeyDown(var1, var2);
      }
   }

   public nd.k s5() {
      return new q(this, this);
   }

   static int j6(TopicMoreActivity var0) {
      return var0.F;
   }

   static r1 h6(TopicMoreActivity var0) {
      return var0.l6();
   }

   static String i6(TopicMoreActivity var0) {
      return var0.I;
   }

   @Override
   protected int z5() {
      return R$layout.activity_topicmore;
   }
}
