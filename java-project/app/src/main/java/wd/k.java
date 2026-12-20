package wd;

import android.app.Activity;
import android.text.SpannableString;
import android.text.style.TextAppearanceSpan;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager.LayoutParams;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.module.db.UmengPush;
import com.module.db.UmengPushDao;
import com.module.event.MsgUnReadSizeUpdateEvent;
import com.vod.R$id;
import com.vod.R$layout;
import com.vod.R$string;
import com.vod.R$style;
import com.vod.view.MainFocusListView;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kd.z0;

public final class k extends PopupWindow {
   private Activity a;
   private TextView b;
   private MainFocusListView c;
   private TextView d;
   private FrameLayout e;
   private final be.h f;
   private final be.h g;
   private hb.c h;
   private md.d i;
   private Disposable j;
   private md.b k;
   Runnable focusRunnable;

   static void j(k var0, int var1) {
      var0.z(var1);
   }

   public k(Activity var1) {
      super();
      ne.k.f(var1, "activity");
      this.a = var1;
      this.f = be.i.b(k$e.a);
      this.g = be.i.b(k$d.a);
      var1 = this.a;
      ne.k.d(var1, "null cannot be cast to non-null type android.content.Context");
      this.setContentView(LayoutInflater.from(var1).inflate(R$layout.layout_news, null));
      this.setWidth(zd.b.j(580));
      this.setHeight(-1);
      this.setFocusable(true);
      View var3 = this.getContentView().findViewById(R$id.mTextMessageNumber);
      ne.k.d(var3, "null cannot be cast to non-null type android.widget.TextView");
      this.b = (TextView)var3;
      View var4 = this.getContentView().findViewById(R$id.mListViewMessage);
      ne.k.d(var4, "null cannot be cast to non-null type com.vod.view.MainFocusListView");
      this.c = (MainFocusListView)var4;
      View var5 = this.getContentView().findViewById(R$id.mTextEmpty);
      ne.k.d(var5, "null cannot be cast to non-null type android.widget.TextView");
      this.d = (TextView)var5;
      View var6 = this.getContentView().findViewById(R$id.mFocusBorderView);
      ne.k.d(var6, "null cannot be cast to non-null type android.widget.FrameLayout");
      this.e = (FrameLayout)var6;
      this.s();
   }

   private final void B(UmengPush var1) {
      Activity var4 = this.a;
      ne.k.d(var4, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
      androidx.fragment.app.o var6 = ((androidx.fragment.app.e)var4).d4();
      ne.k.e(var6, "activity as FragmentActi…y).supportFragmentManager");
      md.b var5 = this.k;
      boolean var3 = false;
      boolean var2 = var3;
      if (var5 != null) {
         var2 = var3;
         if (var5.D7()) {
            var2 = true;
         }
      }

      if (var2) {
         var5 = this.k;
         if (var5 != null) {
            var5.o9();
         }

         var5 = this.k;
         if (var5 != null) {
            var5.L9(var6, "pushUpgradeDialog", var1);
         }
      } else {
         var5 = new md.b();
         this.k = var5;
         var5.L9(var6, "pushUpgradeDialog", var1);
      }
   }

   private static final k$a m(k var0) {
      ne.k.f(var0, "this$0");
      String var1 = k2.b.m(var0.a);
      UmengPushDao var2 = var0.r();
      ne.k.e(var1, "versionName");
      var2.deleteMessageByMsgId(var1);
      List var3 = var0.r().queryAllMessage();
      ne.k.d(var3, "null cannot be cast to non-null type kotlin.collections.MutableList<com.module.db.UmengPush>");
      return new k$a(ne.y.b(var3), var0.r().queryMessageUnReadSize());
   }

   private static final void n(me.l var0, Object var1) {
      ne.k.f(var0, "$tmp0");
      var0.f(var1);
   }

   private static final void o(me.l var0, Object var1) {
      ne.k.f(var0, "$tmp0");
      var0.f(var1);
   }

   private static final void t(k var0, AdapterView var1, View var2, int var3, long var4) {
      ne.k.f(var0, "this$0");
      UmengPush var6 = (UmengPush)var0.q().getItem(var3);
      if (var6 != null) {
         String var7 = var6.getMessageType();
         if (ne.k.a(var7, UmengPush.TYPE_ORDER)) {
            var0.D(var6);
         } else if (ne.k.a(var7, UmengPush.TYPE_UPGRADE)) {
            var0.E(var6);
         } else if (ne.k.a(var7, UmengPush.TYPE_LOGIN)) {
            var0.C(var6);
         } else if (ne.k.a(var7, UmengPush.TYPE_EVENT)) {
            var0.B(var6);
         }

         if (!ne.k.a(var6.getStatus(), UmengPush.ALREADY_READ)) {
            u2.g.c("update msg status", () -> u(var0, var6), false);
            var6.setStatus(UmengPush.ALREADY_READ);
            var0.q().i(var0.c, var3);
            var0.z(var0.q().h());
         }
      }
   }

   private static final void u(k var0, UmengPush var1) {
      ne.k.f(var0, "this$0");
      ne.k.f(var1, "$message");
      UmengPushDao var2 = var0.r();
      String var3 = var1.getMsgId();
      ne.k.e(var3, "message.msgId");
      var2.updateMessageStatusByMsgId(var3, UmengPush.ALREADY_READ);
   }

   private static final void v(k var0, View var1) {
      ne.k.f(var0, "this$0");
      u2.g.c("delete msg", () -> w(var0), false);
      var0.z(0);
      var0.q().a();
   }

   private static final void w(k var0) {
      ne.k.f(var0, "this$0");
      var0.r().deleteAllMessage();
   }

   private static final boolean x(k var0, View var1, int var2, KeyEvent var3) {
      ne.k.f(var0, "this$0");
      boolean var4;
      if (var3.getAction() == 0 && var2 == 4) {
         var0.dismiss();
         var4 = true;
      } else {
         var4 = false;
      }

      return var4;
   }

   private static final boolean y(k var0, View var1, int var2, KeyEvent var3) {
      ne.k.f(var0, "this$0");
      boolean var4;
      if (var3.getAction() == 0 && var2 == 4) {
         var0.dismiss();
         var4 = true;
      } else {
         var4 = false;
      }

      return var4;
   }

   private final void z(int var1) {
      String var5 = this.a.getString(R$string.message_number_hint);
      ne.k.e(var5, "activity.getString(R.string.message_number_hint)");
      Activity var4 = this.a;
      int var2;
      if (var1 > 1) {
         var2 = R$string.message_number_hint_end_complex;
      } else {
         var2 = R$string.message_number_hint_end;
      }

      String var6 = var4.getString(var2);
      ne.k.e(var6, "if (it >1)activity.getSt….message_number_hint_end)");
      boolean var3 = false;
      boolean var8 = var3;
      if (1 <= var1) {
         var8 = var3;
         if (var1 < 10) {
            var8 = true;
         }
      }

      StringBuilder var9;
      if (var8) {
         var9 = new StringBuilder();
         var9.append('0');
      } else {
         var9 = new StringBuilder();
         var9.append("");
      }

      var9.append(var1);
      String var10 = var9.toString();
      StringBuilder var7 = new StringBuilder();
      var7.append(var5);
      var7.append(var10);
      var7.append(var6);
      SpannableString var11 = new SpannableString(var7.toString());
      var11.setSpan(new TextAppearanceSpan(this.a, R$style.style_msg_size_color), var5.length() - 1, var5.length() + var10.length(), 33);
      this.b.setText(var11);
   }

   public final void A() {
      if (this.a == null) {
         this.a = (Activity)this.getContentView().getContext();
      }

      this.setAnimationStyle(R$style.message_pop_style);
      this.showAtLocation(this.a.getWindow().getDecorView().findViewById(16908290), 3, 0, 0);
      this.l();
   }

   public final void C(UmengPush var1) {
      ne.k.f(var1, "message");
   }

   public final void D(UmengPush var1) {
      ne.k.f(var1, "message");
      Activity var4 = this.a;
      ne.k.d(var4, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
      androidx.fragment.app.o var6 = ((androidx.fragment.app.e)var4).d4();
      ne.k.e(var6, "activity as FragmentActi…y).supportFragmentManager");
      hb.c var5 = this.h;
      boolean var3 = false;
      boolean var2 = var3;
      if (var5 != null) {
         var2 = var3;
         if (var5.D7()) {
            var2 = true;
         }
      }

      if (var2) {
         var5 = this.h;
         if (var5 != null) {
            var5.o9();
         }

         var5 = this.h;
         if (var5 != null) {
            var5.N9(var6, "pushProgramDialog", var1);
         }
      } else {
         var5 = new hb.c();
         this.h = var5;
         var5.N9(var6, "pushProgramDialog", var1);
      }
   }

   public final void E(UmengPush var1) {
      ne.k.f(var1, "message");
      Activity var4 = this.a;
      ne.k.d(var4, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
      androidx.fragment.app.o var6 = ((androidx.fragment.app.e)var4).d4();
      ne.k.e(var6, "activity as FragmentActi…y).supportFragmentManager");
      md.d var5 = this.i;
      boolean var3 = false;
      boolean var2 = var3;
      if (var5 != null) {
         var2 = var3;
         if (var5.D7()) {
            var2 = true;
         }
      }

      if (var2) {
         var5 = this.i;
         if (var5 != null) {
            var5.o9();
         }

         var5 = this.i;
         if (var5 != null) {
            var5.S9(var6, "pushUpgradeDialog", var1);
         }
      } else {
         var5 = new md.d();
         this.i = var5;
         var5.S9(var6, "pushUpgradeDialog", var1);
      }
   }

   public void dismiss() {
      if (this.focusRunnable != null) {
         this.c.removeCallbacks(this.focusRunnable);
         this.focusRunnable = null;
      }

      ye.c.d().m(new MsgUnReadSizeUpdateEvent());
      this.e.setVisibility(8);
      super.dismiss();
      if (this.a != null) {
         this.k(1.0F);
      }

      Disposable var2 = this.j;
      if (var2 != null && !var2.isDisposed()) {
         var2.dispose();
      }

      this.a = null;
   }

   public final void k(float var1) {
      LayoutParams var2 = this.a.getWindow().getAttributes();
      var2.alpha = var1;
      this.a.getWindow().setAttributes(var2);
   }

   public final void l() {
      this.q().a();
      k$b var2 = new k$b(this);
      k$c var3 = new k$c(this);
      this.j = Observable.fromCallable(() -> m(this)).compose(u2.f.b()).subscribe(var1 -> var2.d((k$a)var1), var1 -> var3.a((Throwable)var1));
   }

   public final MainFocusListView p() {
      return this.c;
   }

   public final z0 q() {
      return (z0)this.g.getValue();
   }

   public final UmengPushDao r() {
      return (UmengPushDao)this.f.getValue();
   }

   public final void s() {
      this.c.setAdapter(this.q());
      this.c.setFocusable(true);
      this.c.setFocusableInTouchMode(true);
      this.c.setOnItemClickListener((var1, var2, var3, var4) -> t(this, var1, var2, var3, var4));
      this.d.setOnClickListener(var1 -> v(this, var1));
      this.d.setOnKeyListener((var1, var2, var3) -> x(this, var1, var2, var3));
      this.c.setOnKeyListener((var1, var2, var3) -> y(this, var1, var2, var3));
   }
}
