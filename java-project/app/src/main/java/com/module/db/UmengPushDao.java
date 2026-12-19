package com.module.db;

import be.h;
import be.i;
import java.util.ArrayList;
import java.util.List;
import ne.k;
import org.xutils.DbManager;
import org.xutils.DbManager.DaoConfig;
import org.xutils.x;
import org.xutils.common.util.KeyValue;
import org.xutils.db.sqlite.WhereBuilder;
import org.xutils.ex.DbException;

public final class UmengPushDao {
   private final String MESSAGE_DB_NAME;
   private final String TAG = "UmengPushDao";
   private final h db$delegate;

   public UmengPushDao() {
      this.MESSAGE_DB_NAME = "user_message.db";
      this.db$delegate = i.b(new UmengPushDao$db$2(this));
   }

   private final DbManager getDb() {
      return (DbManager)this.db$delegate.getValue();
   }

   private static final void getDbManager$lambda$0(DbManager var0, int var1, int var2) {
   }

   static String access$getMESSAGE_DB_NAME$p(UmengPushDao var0) {
      return var0.MESSAGE_DB_NAME;
   }

   public final void addMessage(UmengPush var1) {
      k.f(var1, "message");
      try {
         this.getDb().saveOrUpdate(var1);
      } catch (Exception var2) {
         var2.printStackTrace();
      }
   }

   public final void addOrUpdateUpgradeMessage(UmengPush var1) {
      k.f(var1, "message");
      try {
         String var2 = var1.getMsgId();
         k.e(var2, "message.msgId");
         if (this.queryMessageByMsgId(var2) == null) {
            this.getDb().save(var1);
         } else {
            DbManager var3 = this.getDb();
            WhereBuilder var6 = WhereBuilder.b("msgId", "=", var1.getMsgId());
            KeyValue var5 = new KeyValue("messageTime", var1.getMessageTime());
            KeyValue var4 = new KeyValue("status", var1.getStatus());
            KeyValue var8 = new KeyValue("text", var1.getText());
            var3.update(UmengPush.class, var6, var5, var4, var8);
         }
      } catch (Exception var7) {
         var7.printStackTrace();
      }
   }

   public final void deleteAllMessage() {
      try {
         this.getDb().delete(UmengPush.class);
      } catch (Exception var2) {
         var2.printStackTrace();
      }
   }

   public final void deleteMessage(UmengPush var1) {
      k.f(var1, "message");

      try {
         this.getDb().delete(var1);
      } catch (Exception var2) {
         var2.printStackTrace();
      }
   }

   public final void deleteMessageByMsgId(String var1) {
      k.f(var1, "msgId");

      try {
         WhereBuilder var3 = WhereBuilder.b("msgId", "=", var1);
         this.getDb().delete(UmengPush.class, var3);
      } catch (Exception var2) {
         var2.printStackTrace();
      }
   }

   public final DbManager getDbManager(String var1) {
      k.f(var1, "dbName");
      DbManager var2 = x.getDb(new DbManager.DaoConfig().setDbName(var1).setDbVersion(1).setDbUpgradeListener(new DbManager.DbUpgradeListener() {
         public void onUpgrade(DbManager var0, int var1x, int var2x) {
         }
      }));
      k.e(var2, "getDb(daoConfig)");
      return var2;
   }

   public final List<UmengPush> queryAllMessage() {
      List var1;
      try {
         var1 = this.getDb().selector(UmengPush.class).orderBy("messageTime", true).findAll();
      } catch (Exception var3) {
         var3.printStackTrace();
         var1 = null;
      }

      List var2 = var1;
      if (var1 == null) {
         var2 = new ArrayList();
      }

      return var2;
   }

   public final UmengPush queryMessageByMsgId(String var1) {
      k.f(var1, "msgId");
      UmengPush var3;

      try {
         var3 = this.getDb().selector(UmengPush.class).where("msgId", "=", var1).findFirst();
      } catch (Exception var2) {
         var2.printStackTrace();
         var3 = null;
      }

      return var3;
   }

   // Blocking DB call: invoke from a background thread.
   public final int queryMessageTotal() {
      try {
         return (int)this.getDb().selector(UmengPush.class).count();
      } catch (Exception var2) {
         var2.printStackTrace();
         return 0;
      }
   }

   // Blocking DB call: invoke from a background thread.
   public final int queryMessageUnReadSize() {
      try {
         return (int)this.getDb().selector(UmengPush.class).where("status", "=", "0").count();
      } catch (Exception var2) {
         var2.printStackTrace();
         return 0;
      }
   }

   public final void updateMessageStatusByMsgId(String var1, String var2) {
      k.f(var1, "msgId");
      k.f(var2, "status");

      try {
         DbManager var3 = this.getDb();
         WhereBuilder var6 = WhereBuilder.b("msgId", "=", var1);
         KeyValue var4 = new KeyValue("status", var2);
         var3.update(UmengPush.class, var6, var4);
      } catch (Exception var5) {
         var5.printStackTrace();
      }
   }
}
