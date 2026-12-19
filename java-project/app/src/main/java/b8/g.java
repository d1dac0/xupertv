package b8;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import com.live.R$color;
import com.live.R$drawable;
import com.live.R$layout;
import com.request.result.Channel;
import com.widget.custom.MemoryListView;
import com.widget.custom.adapter.BaseAdapterImpl;
import java.util.ArrayList;

public final class g extends BaseAdapter implements BaseAdapterImpl {
   private Context a;
   private MemoryListView b;
   private ArrayList c;
   private final int d;
   private final int e;
   private int f;
   private boolean g;
   private int h;
   private final Drawable i;

   public g(Context var1, MemoryListView var2) {
      super();
      ne.k.f(var1, "context");
      ne.k.f(var2, "listView");
      this.a = var1;
      this.b = var2;
      this.c = new ArrayList();
      this.d = this.a.getResources().getColor(R$color.selector_live_home_channel_color);
      this.e = this.a.getResources().getColor(R$color.color_font_common);
      // Load the placeholder once instead of on every bind.
      this.i = u2.c.a(var1, R$drawable.live_channel_default_icon);
      this.f = -1;
      this.g = true;
      this.h = -1;
   }

   public final void a() {
      View var1 = this.b.getSelectedView();
      if (var1 != null) {
         g$a var2 = (g$a)var1.getTag();
         ne.k.d(var2, "null cannot be cast to non-null type com.live.adapter.HomeChannelAdapter.HomeChannelViewHolder");
         var2 = var2;
         var2.c().setTextColor(this.d);
         if (var2.b().getVisibility() == 0) {
            var2.b().setImageResource(R$drawable.home_live_channel_play_normal);
         }
      }
   }

   public final ArrayList b() {
      return this.c;
   }

   public Channel c(int var1) {
      Object var2 = this.c.get(var1);
      ne.k.e(var2, "mChannelList[position]");
      return (Channel)var2;
   }

   public final int d() {
      return this.h;
   }

   public final void e(ArrayList var1) {
      ne.k.f(var1, "channelList");
      this.c.clear();
      this.c.addAll(var1);
      this.notifyDataSetChanged();
   }

   public final void f(boolean var1) {
      this.g = var1;
   }

   public final void g(int var1) {
      this.f = var1;
   }

   public int getCount() {
      return this.c.size();
   }

   public Object getItem(int var1) {
      return this.c.get(var1);
   }

   public long getItemId(int var1) {
      return var1;
   }

   public View getView(int var1, View var2, ViewGroup var3) {
      g$a var11;
      if (var2 == null) {
         var2 = LayoutInflater.from(this.a).inflate(R$layout.layout_home_channel_item, var3, false);
         var11 = new g$a(this, var2);
         var2.setTag(var11);
      } else {
         Object var12 = var2.getTag();
         ne.k.d(var12, "null cannot be cast to non-null type com.live.adapter.HomeChannelAdapter.HomeChannelViewHolder");
         var11 = (g$a)var12;
      }

      Object var5 = this.c.get(var1);
      ne.k.e(var5, "mChannelList[position]");
      Channel var10 = (Channel)var5;
      var11.c().setText(var10.getShowChannelName());
      Drawable var14 = this.i;
      com.bumptech.glide.k var6 = xa.b0.g(com.bumptech.glide.c.u(this.a), var10.getShowIconUrl(), true);
      ImageView var8 = var11.a();
      ne.k.e(var14, "defaultChannelIcon");
      ((com.bumptech.glide.k) var6.d0(var14).k(var14)).E0(var8);
      if (c8.f.a.F(var10.getChannelCode(), false)) {
         label32: {
            var11.b().setVisibility(0);
            if (!this.b.hasFocus()) {
               int var4 = this.f;
               if (var4 != -1 && var4 == var1) {
                  var11.c().setTextColor(this.e);
                  var11.b().setImageResource(R$drawable.home_live_channel_play_normal);
                  break label32;
               }
            }

            var11.c().setTextColor(this.d);
            var11.b().setImageResource(R$drawable.home_live_channel_play_normal);
         }

         if (this.h != var1) {
            this.h = var1;
            // Not inside getView(): setSelection() triggers layout and can
            // re-enter the adapter while it is binding.
            this.b.post(new Runnable() {
               @Override
               public void run() {
                  g.this.b.setSelection(var1);
               }
            });
         }
      } else {
         label27: {
            var11.b().setVisibility(8);
            if (!this.b.hasFocus()) {
               int var13 = this.f;
               if (var13 != -1 && var13 == var1) {
                  var11.c().setTextColor(this.e);
                  break label27;
               }
            }

            var11.c().setTextColor(this.d);
         }
      }

      ne.k.c(var2);
      return var2;
   }

   public final void h(g$a var1) {
      ne.k.f(var1, "holder");
      if (this.b.hasFocus()) {
         var1.c().setTextColor(this.d);
         if (var1.b().getVisibility() == 0) {
            var1.b().setImageResource(R$drawable.home_live_channel_play_normal);
         }
      } else {
         var1.c().setTextColor(this.e);
         if (var1.b().getVisibility() == 0) {
            var1.b().setImageResource(R$drawable.home_live_channel_play_focus);
         }
      }
   }

   @Override
   public void setSecondPosition(int var1) {
      boolean var5 = this.g;
      boolean var2 = true;
      if (var5) {
         this.f = var1;
         int var3 = this.b.getFirstVisiblePosition();
         int var4 = this.b.getLastVisiblePosition();
         if (var3 > var1 || var1 > var4) {
            var2 = false;
         }

         if (var2) {
            View var6 = this.b.getChildAt(var1 - var3);
            if (var6 != null) {
               Object var7 = var6.getTag();
               ne.k.d(var7, "null cannot be cast to non-null type com.live.adapter.HomeChannelAdapter.HomeChannelViewHolder");
               this.h((g$a)var7);
            }
         } else if (var1 == -1) {
            View var8 = this.b.getSelectedView();
            if (var8 != null) {
               Object var9 = var8.getTag();
               ne.k.d(var9, "null cannot be cast to non-null type com.live.adapter.HomeChannelAdapter.HomeChannelViewHolder");
               this.h((g$a)var9);
            }
         }
      } else {
         this.g = true;
      }
   }

   @Override
   public void setSelectPosition(int var1) {
   }
}
