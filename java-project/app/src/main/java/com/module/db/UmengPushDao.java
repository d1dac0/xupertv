package com.module.db;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import be.h;
import be.i;
import com.module.diagnostics.DiagnosticsLog;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import ne.k;
import org.xutils.DbManager;
import org.xutils.DbManager.DaoConfig;
import org.xutils.x;
import org.xutils.common.util.KeyValue;
import org.xutils.db.sqlite.WhereBuilder;
import org.xutils.ex.DbException;

/**
 * DAO for the local Umeng push-message database.
 *
 * <p><b>Threading contract.</b> Every legacy public method in this class is
 * blocking: it opens and queries the SQLite database on the calling thread.
 * Callers with source access should use the {@code *Async} variants instead.
 * They run on a single shared background executor ({@link #DB_EXECUTOR}), so
 * both the database handle and the connection are only ever touched from that
 * one thread on the async path, and operations are serialized in submission
 * order across all {@code UmengPushDao} instances. Results are delivered back
 * on the main thread through {@link Callback}.
 *
 * <p>The blocking methods are kept unchanged for binary-only callers.
 */
public final class UmengPushDao {
   /**
    * Serial executor for asynchronous DB work. A single thread keeps the lazy
    * database handle confined to one thread and preserves operation order.
    */
   private static final ExecutorService DB_EXECUTOR = Executors.newSingleThreadExecutor(r -> {
      Thread thread = new Thread(r, "UmengPushDao-db");
      thread.setDaemon(true);
      return thread;
   });

   /** Delivers async results on the main thread. */
   private static final Handler MAIN_HANDLER = new Handler(Looper.getMainLooper());

   private final String MESSAGE_DB_NAME;
   private final String TAG = "UmengPushDao";
   private final h db$delegate;

   /**
    * Result callback for the asynchronous methods. Always invoked on the main
    * thread.
    *
    * @param <T> result type
    */
   public interface Callback<T> {
      void onResult(T result);
   }

   /**
    * Creates a DAO instance. The database handle is opened lazily on first use.
    */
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

   /**
    * Inserts or updates a message.
    *
    * <p><b>Blocking:</b> performs SQLite I/O on the calling thread. Call from a
    * worker thread, or use {@link #addMessageAsync(UmengPush)}.
    */
   public final void addMessage(UmengPush var1) {
      k.f(var1, "message");
      try {
         this.getDb().saveOrUpdate(var1);
      } catch (Exception var2) {
         var2.printStackTrace();
         DiagnosticsLog.append(this.TAG, "addMessage failed: " + Log.getStackTraceString(var2));
      }
   }

   /**
    * Inserts an upgrade message, or updates the existing row with the same
    * {@code msgId}.
    *
    * <p><b>Blocking:</b> performs SQLite I/O on the calling thread. Call from a
    * worker thread.
    */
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
         DiagnosticsLog.append(this.TAG, "addOrUpdateUpgradeMessage failed: " + Log.getStackTraceString(var7));
      }
   }

   /**
    * Deletes every message.
    *
    * <p><b>Blocking:</b> performs SQLite I/O on the calling thread. Call from a
    * worker thread.
    */
   public final void deleteAllMessage() {
      try {
         this.getDb().delete(UmengPush.class);
      } catch (Exception var2) {
         var2.printStackTrace();
         DiagnosticsLog.append(this.TAG, "deleteAllMessage failed: " + Log.getStackTraceString(var2));
      }
   }

   /**
    * Deletes one message.
    *
    * <p><b>Blocking:</b> performs SQLite I/O on the calling thread. Call from a
    * worker thread.
    */
   public final void deleteMessage(UmengPush var1) {
      k.f(var1, "message");

      try {
         this.getDb().delete(var1);
      } catch (Exception var2) {
         var2.printStackTrace();
         DiagnosticsLog.append(this.TAG, "deleteMessage failed: " + Log.getStackTraceString(var2));
      }
   }

   /**
    * Deletes the message with the given {@code msgId}.
    *
    * <p><b>Blocking:</b> performs SQLite I/O on the calling thread. Call from a
    * worker thread.
    */
   public final void deleteMessageByMsgId(String var1) {
      k.f(var1, "msgId");

      try {
         WhereBuilder var3 = WhereBuilder.b("msgId", "=", var1);
         this.getDb().delete(UmengPush.class, var3);
      } catch (Exception var2) {
         var2.printStackTrace();
         DiagnosticsLog.append(this.TAG, "deleteMessageByMsgId failed for " + var1 + ": " + Log.getStackTraceString(var2));
      }
   }

   /**
    * Opens (or returns) a database manager for an arbitrary database name.
    *
    * <p><b>Blocking:</b> may open a SQLite database on the calling thread. Call
    * from a worker thread.
    */
   public final DbManager getDbManager(String var1) {
      k.f(var1, "dbName");
      DbManager var2 = x.getDb(new DbManager.DaoConfig().setDbName(var1).setDbVersion(1).setDbUpgradeListener(new DbManager.DbUpgradeListener() {
         public void onUpgrade(DbManager var0, int var1x, int var2x) {
         }
      }));
      k.e(var2, "getDb(daoConfig)");
      return var2;
   }

   /**
    * Returns all messages, newest first.
    *
    * <p><b>Blocking:</b> performs SQLite I/O on the calling thread. Call from a
    * worker thread, or use {@link #queryAllMessageAsync(Callback)}.
    */
   public final List<UmengPush> queryAllMessage() {
      List var1;
      try {
         var1 = this.getDb().selector(UmengPush.class).orderBy("messageTime", true).findAll();
      } catch (Exception var3) {
         var3.printStackTrace();
         DiagnosticsLog.append(this.TAG, "queryAllMessage failed: " + Log.getStackTraceString(var3));
         var1 = null;
      }

      List var2 = var1;
      if (var1 == null) {
         var2 = new ArrayList();
      }

      return var2;
   }

   /**
    * Returns the first message with the given {@code msgId}, or null.
    *
    * <p><b>Blocking:</b> performs SQLite I/O on the calling thread. Call from a
    * worker thread.
    */
   public final UmengPush queryMessageByMsgId(String var1) {
      k.f(var1, "msgId");
      UmengPush var3;

      try {
         var3 = this.getDb().selector(UmengPush.class).where("msgId", "=", var1).findFirst();
      } catch (Exception var2) {
         var2.printStackTrace();
         DiagnosticsLog.append(this.TAG, "queryMessageByMsgId failed for " + var1 + ": " + Log.getStackTraceString(var2));
         var3 = null;
      }

      return var3;
   }

   /**
    * Returns the total number of messages.
    *
    * <p><b>Blocking:</b> performs SQLite I/O on the calling thread. Call from a
    * worker thread.
    */
   public final int queryMessageTotal() {
      try {
         return (int)this.getDb().selector(UmengPush.class).count();
      } catch (Exception var2) {
         var2.printStackTrace();
         DiagnosticsLog.append(this.TAG, "queryMessageTotal failed: " + Log.getStackTraceString(var2));
         return 0;
      }
   }

   /**
    * Returns the number of unread messages.
    *
    * <p><b>Blocking:</b> performs SQLite I/O on the calling thread. Call from a
    * worker thread, or use {@link #queryMessageUnReadSizeAsync(Callback)}.
    */
   public final int queryMessageUnReadSize() {
      try {
         return (int)this.getDb().selector(UmengPush.class).where("status", "=", "0").count();
      } catch (Exception var2) {
         var2.printStackTrace();
         DiagnosticsLog.append(this.TAG, "queryMessageUnReadSize failed: " + Log.getStackTraceString(var2));
         return 0;
      }
   }

   /**
    * Updates the status of the message with the given {@code msgId}.
    *
    * <p><b>Blocking:</b> performs SQLite I/O on the calling thread. Call from a
    * worker thread.
    */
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
         DiagnosticsLog.append(this.TAG, "updateMessageStatusByMsgId failed for " + var1 + ": " + Log.getStackTraceString(var5));
      }
   }

   /**
    * Inserts or updates a message on the shared DB executor.
    *
    * <p>The database handle is opened and used only on that executor thread.
    *
    * @param message message to persist
    */
   public final void addMessageAsync(UmengPush message) {
      k.f(message, "message");
      DB_EXECUTOR.execute(() -> this.addMessage(message));
   }

   /**
    * Loads all messages on the shared DB executor and delivers them on the main
    * thread.
    *
    * @param callback receives the (never null) message list on the main thread
    */
   public final void queryAllMessageAsync(Callback<List<UmengPush>> callback) {
      k.f(callback, "callback");
      DB_EXECUTOR.execute(() -> {
         List<UmengPush> result = this.queryAllMessage();
         MAIN_HANDLER.post(() -> callback.onResult(result));
      });
   }

   /**
    * Counts unread messages on the shared DB executor and delivers the count on
    * the main thread.
    *
    * @param callback receives the unread count on the main thread
    */
   public final void queryMessageUnReadSizeAsync(Callback<Integer> callback) {
      k.f(callback, "callback");
      DB_EXECUTOR.execute(() -> {
         int result = this.queryMessageUnReadSize();
         MAIN_HANDLER.post(() -> callback.onResult(result));
      });
   }
}
