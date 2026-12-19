package com.module.db;

import ne.l;
import org.xutils.DbManager;

final class UmengPushDao$db$2 extends l implements me.a {
   final UmengPushDao this$0;

   UmengPushDao$db$2(UmengPushDao var1) {
      super(0);
      this.this$0 = var1;
   }

   public final DbManager invoke() {
      UmengPushDao var1 = this.this$0;
      return var1.getDbManager(UmengPushDao.access$getMESSAGE_DB_NAME$p(var1));
   }
}
