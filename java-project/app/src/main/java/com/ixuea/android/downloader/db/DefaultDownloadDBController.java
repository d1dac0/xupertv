package com.ixuea.android.downloader.db;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import com.module.diagnostics.DiagnosticsLog;
import java.util.ArrayList;
import java.util.List;
import y7.a;
import y7.b;

public final class DefaultDownloadDBController implements b {
   public static final String[] d = new String[]{"_id", "supportRanges", "createAt", "uri", "path", "size", "progress", "status", "breakPointCount"};
   public static final String[] e = new String[]{"_id", "threadId", "downloadInfoId", "uri", "start", "end", "progress"};
   public static final String f = String.format(
      "REPLACE INTO %s (_id,threadId,downloadInfoId,uri,start,end,progress) VALUES(?,?,?,?,?,?,?);", "download_thread_info"
   );
   public static final String g = String.format(
      "REPLACE INTO %s (_id,supportRanges,createAt,uri,path,size,progress,status,breakPointCount) VALUES(?,?,?,?,?,?,?,?,?);", "download_info"
   );
   public static final String h = String.format("UPDATE %s SET status=? WHERE status!=?;", "download_info");
   private final a a;
   private SQLiteDatabase b;

   public DefaultDownloadDBController(Context var1, u7.a var2) {
      // Only build the helper here; opening the database is disk I/O and is
      // deferred to the first use so the constructor stays cheap.
      this.a = new a(var1, var2);
   }

   // SQLiteOpenHelper hands back one shared connection, and every Cursor below
   // is closed explicitly. Synchronized so concurrent first uses open the
   // database exactly once.
   private synchronized SQLiteDatabase k() {
      if (this.b == null) {
         this.b = this.a.getWritableDatabase();
      }

      return this.b;
   }

   private void h(Cursor var1, z7.a var2) {
      var2.z(var1.getString(0));
      var2.E(var1.getInt(1));
      var2.u(var1.getLong(2));
      var2.G(var1.getString(3));
      var2.A(var1.getString(4));
      var2.C(var1.getLong(5));
      var2.B(var1.getLong(6));
      var2.D(var1.getInt(7));
      var2.t(var1.getInt(8));
   }

   private void i(Cursor var1, z7.b var2) {
      var2.k(var1.getInt(0));
      var2.n(var1.getInt(1));
      var2.i(var1.getString(2));
      var2.o(var1.getString(3));
      var2.m(var1.getLong(4));
      var2.j(var1.getLong(5));
      var2.l(var1.getLong(6));
   }

   @Override
   public void a(z7.b var1) {
      this.k().execSQL(f, new Object[]{var1.d(), var1.g(), var1.b(), var1.h(), var1.f(), var1.c(), var1.e()});
   }

   @Override
   public void b(z7.a var1) {
      SQLiteDatabase var2 = this.k();
      var2.delete("download_info", "_id=?", new String[]{String.valueOf(var1.h())});
      var2.delete("download_thread_info", "downloadInfoId=?", new String[]{String.valueOf(var1.h())});
   }

   @Override
   public List c() {
      ArrayList var1 = new ArrayList();
      Cursor var3 = null;
      try {
         var3 = this.k().query("download_info", d, "status!=?", new String[]{String.valueOf(5)}, null, null, "createAt desc");
         while (var3.moveToNext()) {
            z7.a var6 = new z7.a();
            var1.add(var6);
            this.h(var3, var6);
            var6.w(this.j(var6.h()));
         }
      } catch (Exception var9) {
         var9.printStackTrace();
         DiagnosticsLog.append("DownloadDb", "Failed to load download list: " + Log.getStackTraceString(var9));
      } finally {
         if (var3 != null) {
            var3.close();
         }
      }

      return var1;
   }

   private List j(Object var1) {
      ArrayList var5 = new ArrayList();
      Cursor var4 = null;
      try {
         var4 = this.k().query("download_thread_info", e, "downloadInfoId=?", new String[]{String.valueOf(var1)}, null, null, null);
         while (var4.moveToNext()) {
            z7.b var2 = new z7.b();
            var5.add(var2);
            this.i(var4, var2);
         }
      } catch (Exception var10) {
         var10.printStackTrace();
         DiagnosticsLog.append("DownloadDb", "Failed to load download threads for id " + var1 + ": " + Log.getStackTraceString(var10));
      } finally {
         if (var4 != null) {
            var4.close();
         }
      }

      return var5;
   }

   @Override
   public void d(z7.b var1) {
      this.k().delete("download_thread_info", "_id=?", new String[]{String.valueOf(var1.d())});
   }

   @Override
   public void e() {
      this.k().execSQL(h, new Object[]{4, 5});
   }

   @Override
   public z7.a f(String var1) {
      Cursor var4 = null;
      try {
         var4 = this.k().query("download_info", d, "_id=?", new String[]{var1}, null, null, "createAt desc");
         if (var4.moveToNext()) {
            z7.a var2 = new z7.a();
            this.h(var4, var2);
            return var2;
         }
      } catch (Exception var3) {
         var3.printStackTrace();
         DiagnosticsLog.append("DownloadDb", "Failed to load download info for id " + var1 + ": " + Log.getStackTraceString(var3));
      } finally {
         if (var4 != null) {
            var4.close();
         }
      }

      return null;
   }

   @Override
   public void g(z7.a var1) {
      this.k().execSQL(g, new Object[]{var1.h(), var1.m(), var1.c(), var1.n(), var1.i(), var1.k(), var1.j(), var1.l(), var1.b()});
   }
}
