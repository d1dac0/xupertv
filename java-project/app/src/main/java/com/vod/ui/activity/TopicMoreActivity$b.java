package com.vod.ui.activity;

import com.request.result.ChildColumn;
import ne.k;
import ne.l;
import xa.y;

final class TopicMoreActivity$b extends l implements me.l {
   final TopicMoreActivity a;

   TopicMoreActivity$b(TopicMoreActivity var1) {
      super(1);
      this.a = var1;
   }

   public final void a(ChildColumn var1) {
      k.f(var1, "it");
      y.a.c(this.a.S4(), TopicActivity.class, null, new TopicMoreActivity$b$a(var1, this.a));
   }

   @Override
   public /* bridge */ Object f(Object var1) {
      this.a((ChildColumn) var1);
      return be.x.a;
   }
}
