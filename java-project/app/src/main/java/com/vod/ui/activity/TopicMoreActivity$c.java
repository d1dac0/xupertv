package com.vod.ui.activity;

import android.widget.TextView;
import com.open.leanback.widget.VerticalGridView;
import com.vod.R$id;
import me.p;
import ne.l;

final class TopicMoreActivity$c extends l implements p {
   final TopicMoreActivity a;

   TopicMoreActivity$c(TopicMoreActivity var1) {
      super(2);
      this.a = var1;
   }

   public final void a(int var1, boolean var2) {
      TopicMoreActivity var4 = this.a;
      var1 = R$id.topicMoreGridview;
      if ((((VerticalGridView)var4.g6(var1)).getSelectedPosition() + 1) % TopicMoreActivity.j6(this.a) == 0) {
         var1 = (((VerticalGridView)this.a.g6(var1)).getSelectedPosition() + 1) / TopicMoreActivity.j6(this.a);
      } else {
         var1 = (((VerticalGridView)this.a.g6(var1)).getSelectedPosition() + 1) / TopicMoreActivity.j6(this.a) + 1;
      }

      int var3;
      if (TopicMoreActivity.h6(this.a).getItemCount() % TopicMoreActivity.j6(this.a) == 0) {
         var3 = TopicMoreActivity.h6(this.a).getItemCount() / TopicMoreActivity.j6(this.a);
      } else {
         var3 = TopicMoreActivity.h6(this.a).getItemCount() / TopicMoreActivity.j6(this.a) + 1;
      }

      TextView var5 = (TextView)this.a.g6(R$id.tvPageNum);
      StringBuilder var8 = new StringBuilder();
      var8.append(var1);
      var8.append('/');
      var8.append(var3);
      var5.setText(var8.toString());
   }

   @Override
   public /* bridge */ Object h(Object var1, Object var2) {
      this.a(((Integer) var1).intValue(), ((Boolean) var2).booleanValue());
      return be.x.a;
   }
}
