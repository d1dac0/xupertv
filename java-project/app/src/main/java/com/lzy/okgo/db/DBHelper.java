package com.lzy.okgo.db;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.lzy.okgo.OkGo;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

class DBHelper extends SQLiteOpenHelper {
   private static final String DB_CACHE_NAME = "okgo.db";
   private static final int DB_CACHE_VERSION = 1;
   static final String TABLE_CACHE = "cache";
   static final String TABLE_COOKIE = "cookie";
   static final String TABLE_DOWNLOAD = "download";
   static final String TABLE_UPLOAD = "upload";
   static final Lock lock = new ReentrantLock();
   private TableEntity cacheTableEntity = new TableEntity("cache");
   private TableEntity cookieTableEntity = new TableEntity("cookie");
   private TableEntity downloadTableEntity = new TableEntity("download");
   private TableEntity uploadTableEntity = new TableEntity("upload");

   DBHelper() {
      this(OkGo.getInstance().getContext());
   }

   DBHelper(Context var1) {
      super(var1, "okgo.db", null, 1);
      this.cacheTableEntity
         .addColumn(new ColumnEntity("key", "VARCHAR", true, true))
         .addColumn(new ColumnEntity("localExpire", "INTEGER"))
         .addColumn(new ColumnEntity("head", "BLOB"))
         .addColumn(new ColumnEntity("data", "BLOB"));
      this.cookieTableEntity
         .addColumn(new ColumnEntity("host", "VARCHAR"))
         .addColumn(new ColumnEntity("name", "VARCHAR"))
         .addColumn(new ColumnEntity("domain", "VARCHAR"))
         .addColumn(new ColumnEntity("cookie", "BLOB"))
         .addColumn(new ColumnEntity("host", "name", "domain"));
      this.downloadTableEntity
         .addColumn(new ColumnEntity("tag", "VARCHAR", true, true))
         .addColumn(new ColumnEntity("url", "VARCHAR"))
         .addColumn(new ColumnEntity("folder", "VARCHAR"))
         .addColumn(new ColumnEntity("filePath", "VARCHAR"))
         .addColumn(new ColumnEntity("fileName", "VARCHAR"))
         .addColumn(new ColumnEntity("fraction", "VARCHAR"))
         .addColumn(new ColumnEntity("totalSize", "INTEGER"))
         .addColumn(new ColumnEntity("currentSize", "INTEGER"))
         .addColumn(new ColumnEntity("status", "INTEGER"))
         .addColumn(new ColumnEntity("priority", "INTEGER"))
         .addColumn(new ColumnEntity("date", "INTEGER"))
         .addColumn(new ColumnEntity("request", "BLOB"))
         .addColumn(new ColumnEntity("extra1", "BLOB"))
         .addColumn(new ColumnEntity("extra2", "BLOB"))
         .addColumn(new ColumnEntity("extra3", "BLOB"));
      this.uploadTableEntity
         .addColumn(new ColumnEntity("tag", "VARCHAR", true, true))
         .addColumn(new ColumnEntity("url", "VARCHAR"))
         .addColumn(new ColumnEntity("folder", "VARCHAR"))
         .addColumn(new ColumnEntity("filePath", "VARCHAR"))
         .addColumn(new ColumnEntity("fileName", "VARCHAR"))
         .addColumn(new ColumnEntity("fraction", "VARCHAR"))
         .addColumn(new ColumnEntity("totalSize", "INTEGER"))
         .addColumn(new ColumnEntity("currentSize", "INTEGER"))
         .addColumn(new ColumnEntity("status", "INTEGER"))
         .addColumn(new ColumnEntity("priority", "INTEGER"))
         .addColumn(new ColumnEntity("date", "INTEGER"))
         .addColumn(new ColumnEntity("request", "BLOB"))
         .addColumn(new ColumnEntity("extra1", "BLOB"))
         .addColumn(new ColumnEntity("extra2", "BLOB"))
         .addColumn(new ColumnEntity("extra3", "BLOB"));
   }

   public void onCreate(SQLiteDatabase var1) {
      var1.execSQL(this.cacheTableEntity.buildTableString());
      var1.execSQL(this.cookieTableEntity.buildTableString());
      var1.execSQL(this.downloadTableEntity.buildTableString());
      var1.execSQL(this.uploadTableEntity.buildTableString());
   }

   public void onDowngrade(SQLiteDatabase var1, int var2, int var3) {
      this.onUpgrade(var1, var2, var3);
   }

   public void onUpgrade(SQLiteDatabase var1, int var2, int var3) {
      if (DBUtils.isNeedUpgradeTable(var1, this.cacheTableEntity)) {
         var1.execSQL("DROP TABLE IF EXISTS cache");
      }

      if (DBUtils.isNeedUpgradeTable(var1, this.cookieTableEntity)) {
         var1.execSQL("DROP TABLE IF EXISTS cookie");
      }

      if (DBUtils.isNeedUpgradeTable(var1, this.downloadTableEntity)) {
         var1.execSQL("DROP TABLE IF EXISTS download");
      }

      if (DBUtils.isNeedUpgradeTable(var1, this.uploadTableEntity)) {
         var1.execSQL("DROP TABLE IF EXISTS upload");
      }

      this.onCreate(var1);
   }
}
