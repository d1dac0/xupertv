package com.vod.ui.activity;

import android.content.Intent;
import com.request.result.ChildColumn;
import ne.k;
import ne.l;
import xa.o0;

final class TopicMoreActivity$b$a extends l implements me.l {
   final ChildColumn a;
   final TopicMoreActivity b;

   TopicMoreActivity$b$a(ChildColumn var1, TopicMoreActivity var2) {
      super(1);
      this.a = var1;
      this.b = var2;
   }

   public final Intent a(Intent var1) {
      k.f(var1, "intent");
      o0 var2 = o0.a;
      // o0.a names both the enum type and the singleton field; the cast
      // selects the type so the enum constants can be referenced.
      var1.putExtra("extra_topic_poster", var2.i(this.a.getPosterList(), ((o0.a) null).f));
      var1.putExtra("extra_topic_background", var2.i(this.a.getPosterList(), ((o0.a) null).h));
      var1.putExtra("extra_topic_column_id", String.valueOf(this.a.getId()));
      var1.putExtra("extra_topic_name", this.a.getName());
      var1.putExtra("extra_topic_alias", this.a.getAlias());
      var1 = var1.putExtra("extra_play_entrance", TopicMoreActivity.i6(this.b));
      k.e(var1, "intent.putExtra(TopicAct…_ENTRANCE, mPlayEntrance)");
      return var1;
   }

   @Override
   public /* bridge */ Object f(Object var1) {
      return this.a((Intent) var1);
   }
}
