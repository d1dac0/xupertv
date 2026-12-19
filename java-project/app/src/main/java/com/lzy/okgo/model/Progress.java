package com.lzy.okgo.model;

import android.content.ContentValues;
import android.database.Cursor;
import android.os.SystemClock;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.request.base.Request;
import com.lzy.okgo.utils.IOUtils;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Progress implements Serializable {
   public static final String CURRENT_SIZE = "currentSize";
   public static final String DATE = "date";
   public static final int ERROR = 4;
   public static final String EXTRA1 = "extra1";
   public static final String EXTRA2 = "extra2";
   public static final String EXTRA3 = "extra3";
   public static final String FILE_NAME = "fileName";
   public static final String FILE_PATH = "filePath";
   public static final int FINISH = 5;
   public static final String FOLDER = "folder";
   public static final String FRACTION = "fraction";
   public static final int LOADING = 2;
   public static final int NONE = 0;
   public static final int PAUSE = 3;
   public static final String PRIORITY = "priority";
   public static final String REQUEST = "request";
   public static final String STATUS = "status";
   public static final String TAG = "tag";
   public static final String TOTAL_SIZE = "totalSize";
   public static final String URL = "url";
   public static final int WAITING = 1;
   private static final long serialVersionUID = 6353658567594109891L;
   public long currentSize;
   public long date;
   public Throwable exception;
   public Serializable extra1;
   public Serializable extra2;
   public Serializable extra3;
   public String fileName;
   public String filePath;
   public String folder;
   public float fraction;
   private transient long lastRefreshTime = SystemClock.elapsedRealtime();
   public int priority;
   public Request<?, ? extends Request> request;
   public transient long speed;
   private transient List<Long> speedBuffer;
   public int status;
   public String tag;
   private transient long tempSize;
   public long totalSize = -1L;
   public String url;

   public Progress() {
      this.priority = 0;
      this.date = System.currentTimeMillis();
      this.speedBuffer = new ArrayList<>();
   }

   private long bufferSpeed(long var1) {
      this.speedBuffer.add(var1);
      if (this.speedBuffer.size() > 10) {
         this.speedBuffer.remove(0);
      }

      Iterator var4 = this.speedBuffer.iterator();
      var1 = 0L;

      while (var4.hasNext()) {
         float var3 = (float)((Long)var4.next()).longValue();
         var1 = (long)((float)var1 + var3);
      }

      return var1 / this.speedBuffer.size();
   }

   public static ContentValues buildContentValues(Progress var0) {
      ContentValues var1 = new ContentValues();
      var1.put("tag", var0.tag);
      var1.put("url", var0.url);
      var1.put("folder", var0.folder);
      var1.put("filePath", var0.filePath);
      var1.put("fileName", var0.fileName);
      var1.put("fraction", var0.fraction);
      var1.put("totalSize", var0.totalSize);
      var1.put("currentSize", var0.currentSize);
      var1.put("status", var0.status);
      var1.put("priority", var0.priority);
      var1.put("date", var0.date);
      var1.put("request", IOUtils.toByteArray(var0.request));
      var1.put("extra1", IOUtils.toByteArray(var0.extra1));
      var1.put("extra2", IOUtils.toByteArray(var0.extra2));
      var1.put("extra3", IOUtils.toByteArray(var0.extra3));
      return var1;
   }

   public static ContentValues buildUpdateContentValues(Progress var0) {
      ContentValues var1 = new ContentValues();
      var1.put("fraction", var0.fraction);
      var1.put("totalSize", var0.totalSize);
      var1.put("currentSize", var0.currentSize);
      var1.put("status", var0.status);
      var1.put("priority", var0.priority);
      var1.put("date", var0.date);
      return var1;
   }

   public static Progress changeProgress(Progress var0, long var1, long var3, Progress$Action var5) {
      var0.totalSize = var3;
      var0.currentSize += var1;
      var0.tempSize += var1;
      long var9 = SystemClock.elapsedRealtime();
      var1 = var0.lastRefreshTime;
      boolean var6;
      if (var9 - var1 >= OkGo.REFRESH_TIME) {
         var6 = true;
      } else {
         var6 = false;
      }

      if (var6 || var0.currentSize == var3) {
         long var7 = var9 - var1;
         var1 = var7;
         if (var7 == 0L) {
            var1 = 1L;
         }

         var0.fraction = (float)var0.currentSize * 1.0F / (float)var3;
         var0.speed = var0.bufferSpeed(var0.tempSize * 1000L / var1);
         var0.lastRefreshTime = var9;
         var0.tempSize = 0L;
         if (var5 != null) {
            var5.call(var0);
         }
      }

      return var0;
   }

   public static Progress changeProgress(Progress var0, long var1, Progress$Action var3) {
      return changeProgress(var0, var1, var0.totalSize, var3);
   }

   public static Progress parseCursorToBean(Cursor var0) {
      Progress var1 = new Progress();
      var1.tag = var0.getString(var0.getColumnIndex("tag"));
      var1.url = var0.getString(var0.getColumnIndex("url"));
      var1.folder = var0.getString(var0.getColumnIndex("folder"));
      var1.filePath = var0.getString(var0.getColumnIndex("filePath"));
      var1.fileName = var0.getString(var0.getColumnIndex("fileName"));
      var1.fraction = var0.getFloat(var0.getColumnIndex("fraction"));
      var1.totalSize = var0.getLong(var0.getColumnIndex("totalSize"));
      var1.currentSize = var0.getLong(var0.getColumnIndex("currentSize"));
      var1.status = var0.getInt(var0.getColumnIndex("status"));
      var1.priority = var0.getInt(var0.getColumnIndex("priority"));
      var1.date = var0.getLong(var0.getColumnIndex("date"));
      var1.request = (Request<?, ? extends Request>)IOUtils.toObject(var0.getBlob(var0.getColumnIndex("request")));
      var1.extra1 = (Serializable)IOUtils.toObject(var0.getBlob(var0.getColumnIndex("extra1")));
      var1.extra2 = (Serializable)IOUtils.toObject(var0.getBlob(var0.getColumnIndex("extra2")));
      var1.extra3 = (Serializable)IOUtils.toObject(var0.getBlob(var0.getColumnIndex("extra3")));
      return var1;
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      }

      if (var1 != null && this.getClass() == var1.getClass()) {
         Progress var3 = (Progress)var1;
         String var4 = this.tag;
         String var5 = var3.tag;
         if (var4 != null) {
            var2 = var4.equals(var5);
         } else if (var5 != null) {
            var2 = false;
         }

         return var2;
      } else {
         return false;
      }
   }

   public void from(Progress var1) {
      this.totalSize = var1.totalSize;
      this.currentSize = var1.currentSize;
      this.fraction = var1.fraction;
      this.speed = var1.speed;
      this.lastRefreshTime = var1.lastRefreshTime;
      this.tempSize = var1.tempSize;
   }

   @Override
   public int hashCode() {
      String var2 = this.tag;
      int var1;
      if (var2 != null) {
         var1 = var2.hashCode();
      } else {
         var1 = 0;
      }

      return var1;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("Progress{fraction=");
      var1.append(this.fraction);
      var1.append(", totalSize=");
      var1.append(this.totalSize);
      var1.append(", currentSize=");
      var1.append(this.currentSize);
      var1.append(", speed=");
      var1.append(this.speed);
      var1.append(", status=");
      var1.append(this.status);
      var1.append(", priority=");
      var1.append(this.priority);
      var1.append(", folder=");
      var1.append(this.folder);
      var1.append(", filePath=");
      var1.append(this.filePath);
      var1.append(", fileName=");
      var1.append(this.fileName);
      var1.append(", tag=");
      var1.append(this.tag);
      var1.append(", url=");
      var1.append(this.url);
      var1.append('}');
      return var1.toString();
   }
}
