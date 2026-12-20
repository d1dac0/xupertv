package c8;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import cc.l0;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.live.bean.EpgDate;
import com.live.bean.ReserveDate;
import com.live.db.LiveEpgDao;
import com.live.db.LiveReserveDao;
import com.live.db.ReservationList;
import com.module.diagnostics.DiagnosticsLog;
import com.request.bean.BackProgram;
import com.request.bean.ChannelEpg;
import com.request.bean.EpgProgram;
import com.request.result.Channel;
import io.reactivex.Observable;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.functions.Consumer;
import io.reactivex.ObservableEmitter;
import java.io.File;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map.Entry;
import xa.o0;

public final class v implements xb.a {
   public static final v a;
   private static final String b;
   private static String c = "";
   private static HashMap d = new HashMap();
   private static final ArrayList e = new ArrayList();
   private static final ArrayList f = new ArrayList();
   private static int g = -1;
   private static String h;
   private static Channel i;
   private static Channel j;
   private static int k = -1;
   private static boolean l;
   private static HashMap m = new HashMap();

   static {
      v var0 = new v();
      a = var0;
      b = var0.getClass().getSimpleName();
   }

   private v() {
   }

   private final void A0() {
      i0.a.i();
   }

   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private final List E(String var1, String var2) {
      if (rb.a.d(var1)) {
         return null;
      }

      ChannelEpg var10 = new LiveEpgDao().queryByCodeAndDate(var1, var2);
      if (var10 != null && !rb.a.d(var10.getEpgJson())) {
         List var9;
         try {
            Gson var7 = u2.d.a();
            String var3 = var10.getEpgJson();
            v$c var11 = new v$c();
            Object var8 = var7.fromJson(var3, var11.getType());
            ne.k.e(var8, "getJsoner().fromJson(cha…t<EpgProgram>>() {}.type)");
            var9 = (List)var8;
            if (rb.a.e(var9)) {
               return null;
            }
         } catch (JsonSyntaxException var6) {
            var6.printStackTrace();
            DiagnosticsLog.append("Epg", "Failed to parse EPG JSON for channel " + var1 + " on " + var2 + ": " + Log.getStackTraceString(var6));
            return null;
         }

         Iterator var12;
         try {
            var12 = var9.iterator();
         } catch (JsonSyntaxException var5) {
            var5.printStackTrace();
            DiagnosticsLog.append("Epg", "Failed to iterate EPG programs for channel " + var1 + " on " + var2 + ": " + Log.getStackTraceString(var5));
            return null;
         }

         while (true) {
            try {
               if (!var12.hasNext()) {
                  return var9;
               }

               ((EpgProgram)var12.next()).setType("1");
            } catch (JsonSyntaxException var4) {
               var4.printStackTrace();
               DiagnosticsLog.append("Epg", "Failed to read EPG program entries for channel " + var1 + " on " + var2 + ": " + Log.getStackTraceString(var4));
               break;
            }
         }
      }

      return null;
   }

   private final ArrayList F(String var1, String var2) {
      ArrayList var5 = new LiveEpgDao().queryByDate(var1);
      if (rb.a.e(var5)) {
         return new ArrayList();
      }

      Gson var8 = u2.d.a();
      ne.k.e(var5, "queryChannelEpgs");

      for (ChannelEpg var7 : (ArrayList<ChannelEpg>)(ArrayList)var5) {
         if (!rb.a.d(var7.getEpgJson())) {
            Object var11 = var8.fromJson(var7.getEpgJson(), new v$d().getType());
            if (rb.a.h((List)var11)) {
               ne.k.c(var11);
               ArrayList var9 = (ArrayList)var11;

               for (int var3 = var9.size() - 1; -1 < var3; var3--) {
                  var11 = var9.get(var3);
                  ne.k.e(var11, "epgPrograms!![index]");
                  EpgProgram var10 = (EpgProgram)var11;
                  String var4 = var10.getEndTime();
                  String var13 = var4;
                  if (var4 == null) {
                     var13 = "";
                  }

                  if (var2.compareTo(var13) > 0) {
                     var9.remove(var10);
                  } else {
                     var10.setType("1");
                  }
               }

               var7.setProgramList(var9);
            }
         }
      }

      return var5;
   }

   public static final ArrayList l(v var0, String var1, String var2) {
      return var0.F(var1, var2);
   }

   public static final ArrayList m() {
      return f;
   }

   public static final String n() {
      return c;
   }

   public static final HashMap o() {
      return d;
   }

   public static final void p(HashMap var0) {
      d = var0;
   }

   private final boolean T(EpgProgram var1) {
      String var2 = var1.getDate();
      String var4 = var1.getStart();
      String var3 = var1.getStop();
      if (TextUtils.isEmpty(var3) || TextUtils.isEmpty(var2) || TextUtils.isEmpty(var4)) {
         return true;
      }

      if (!TextUtils.isEmpty(var3) && ne.k.a(var3, "00:00")) {
         return false;
      }

      var4 = var1.getStartTime();
      var3 = "";
      var2 = var4;
      if (var4 == null) {
         var2 = "";
      }

      String var5 = var1.getEndTime();
      if (var5 == null) {
         var5 = var3;
      }

      return var2.compareTo(var5) > 0;
   }

   private final void g0(Gson var1, LiveEpgDao var2, ArrayList var3, HashMap var4, ChannelEpg var5, String var6) {
      if (var5 != null) {
         ArrayList var7 = var5.getProgramList();
         if (var7 != null) {
            ce.j.m(var7, new Comparator<EpgProgram>() {
               public int compare(EpgProgram var1x, EpgProgram var2x) {
                  return h0(var1x, var2x);
               }
            });
         }

         var7 = var5.getProgramList();
         if (var7 != null) {
            for (EpgProgram var9 : (ArrayList<EpgProgram>)(ArrayList)var7) {
               if (var9.getYearAndDate().compareTo(var6) >= 0) {
                  ArrayList var8 = (ArrayList)var4.get(var9.getDate());
                  var7 = var8;
                  if (var8 == null) {
                     var7 = new ArrayList(56);
                     var4.put(var9.getDate(), var7);
                  }

                  var7.add(var9);
               }
            }
         }

         for (Object var12x : var4.entrySet()) {
            Entry var12 = (Entry)var12x;
            var7 = (ArrayList)var12.getValue();
            ne.k.e(var7, "entry.value");
            var7 = var7;
            if (rb.a.h(var7)) {
               ChannelEpg var17 = d8.a.e();
               var17.setChannelCode(var5.getChannelCode());
               var17.setEpgDate((String)var12.getKey());
               var17.setEpgJson(var1.toJson(var7));
               var3.add(var17);
            }
         }

         var2.insertChannelEpg(var3);
      }
   }

   private static final int h0(EpgProgram var0, EpgProgram var1) {
      String var3 = var0.getStartTime();
      String var2 = "";
      String var4 = var3;
      if (var3 == null) {
         var4 = "";
      }

      String var5 = var1.getStartTime();
      if (var5 == null) {
         var5 = var2;
      }

      return var4.compareTo(var5);
   }

   private final void i0(File var1) {
      LiveEpgDao var2 = new LiveEpgDao();
      var2.deleteTable();
      Gson var8 = u2.d.a();
      String var5 = new SimpleDateFormat("yyyyMMdd", Locale.getDefault()).format(new Date());
      ArrayList var6 = new ArrayList(8);
      HashMap var4 = new HashMap(16);

      try {
         d8.b var7 = new d8.b();
         // c8.p is synthetic (invisible to javac); it only forwards to j0.
         d8.d var3 = new d8.d() {
            public void a(ChannelEpg var1x) {
               j0(var8, var2, var6, var4, var5, var1x);
            }
         };
         var7.c(var1, var3);
         d8.c.h();
         d8.a.h();
      } catch (Exception var9) {
         var9.printStackTrace();
         DiagnosticsLog.append("Epg", "Failed to import EPG file " + var1 + ": " + Log.getStackTraceString(var9));
      }
   }

   private static final void j0(Gson var0, LiveEpgDao var1, ArrayList var2, HashMap var3, String var4, ChannelEpg var5) {
      ne.k.f(var1, "$liveEpgDao");
      ne.k.f(var2, "$saveEpgList");
      ne.k.f(var3, "$everyDayEpg");
      v var6 = a;
      ne.k.e(var0, "gson");
      ne.k.e(var4, "today");
      var6.g0(var0, var1, var2, var3, var5, var4);
      d8.c.j(var5.getProgramList());
      d8.a.i(var5);
      Iterator var7 = var2.iterator();

      while (var7.hasNext()) {
         d8.a.i((ChannelEpg)var7.next());
      }

      var2.clear();
      a.x(var3);
   }

   private static final void s(ArrayList var0, int var1, ObservableEmitter var2) {
      ne.k.f(var2, "it");
      ArrayList var4 = new ArrayList();
      if (var0 != null) {
         Iterator var6 = var0.iterator();

         for (int var3 = 0; var6.hasNext(); var3++) {
            EpgProgram var5 = (EpgProgram)var6.next();
            if (var3 < 0) {
               ce.j.j();
            }

            var5 = var5;
            if (var3 >= var1 && a.V(var5) == 0) {
               var4.add(var5);
            }
         }
      }

      var2.onNext(var4);
      var2.onComplete();
   }

   private final void s0(ArrayList var1) {
      int var5 = k2.c.h();
      if (var1 != null && var1.size() > 0) {
         int var4 = var1.size();

         for (int var2 = 0; var2 < var4; var2++) {
            ReservationList var6 = (ReservationList)var1.get(var2);
            ne.k.e(var6, "reservationLists[i]");
            var6 = var6;
            String var8 = var6.getTime();
            boolean var3;
            if (var8 != null && var8.length() == 11) {
               var3 = true;
            } else {
               var3 = false;
            }

            if (var3) {
               String var7 = var8.substring(0, 5);
               ne.k.e(var7, "this as java.lang.String…ing(startIndex, endIndex)");
               Integer var10 = Integer.valueOf(var7.replace(":", ""));
               var8 = var8.substring(6, var8.length());
               ne.k.e(var8, "this as java.lang.String…ing(startIndex, endIndex)");
               Integer var12 = Integer.valueOf(var8.replace(":", ""));
               if (var10 > var12) {
                  if (var5 >= var10 || var5 < var12) {
                     var6.setPlaying(true);
                  }
               } else if (var5 >= var10 && var5 < var12) {
                  var6.setPlaying(true);
               }
            }
         }
      }
   }

   private static final void t(me.l var0, Object var1) {
      ne.k.f(var0, "$tmp0");
      var0.f(var1);
   }

   private static final void u(me.l var0, Object var1) {
      ne.k.f(var0, "$tmp0");
      var0.f(var1);
   }

   private static final int u0(me.p var0, Object var1, Object var2) {
      ne.k.f(var0, "$tmp0");
      return ((Number)var0.h(var1, var2)).intValue();
   }

   private final void v0() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IndexOutOfBoundsException: Index -1 out of bounds for length 0
      //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
      //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
      //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
      //   at java.base/java.util.Objects.checkIndex(Objects.java:385)
      //   at java.base/java.util.ArrayList.remove(ArrayList.java:551)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.removeExceptionInstructionsEx(FinallyProcessor.java:1065)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.verifyFinallyEx(FinallyProcessor.java:566)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:90)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:185)
      //
      // Bytecode:
      // 00: getstatic xb/d.a Lxb/d;
      // 03: invokevirtual xb/d.k ()Z
      // 06: ifne 0e
      // 09: aload 0
      // 0a: invokevirtual c8/v.D ()V
      // 0d: return
      // 0e: new java/text/SimpleDateFormat
      // 11: dup
      // 12: ldc_w "yyyyMMddHHmmss"
      // 15: invokestatic java/util/Locale.getDefault ()Ljava/util/Locale;
      // 18: invokespecial java/text/SimpleDateFormat.<init> (Ljava/lang/String;Ljava/util/Locale;)V
      // 1b: new java/util/Date
      // 1e: dup
      // 1f: invokespecial java/util/Date.<init> ()V
      // 22: invokevirtual java/text/DateFormat.format (Ljava/util/Date;)Ljava/lang/String;
      // 25: astore 3
      // 26: getstatic c8/v.c Ljava/lang/String;
      // 29: astore 2
      // 2a: aload 2
      // 2b: monitorenter
      // 2c: aload 3
      // 2d: ldc_w "curTime"
      // 30: invokestatic ne/k.e (Ljava/lang/Object;Ljava/lang/String;)V
      // 33: aload 3
      // 34: bipush 0
      // 35: bipush 8
      // 37: invokevirtual java/lang/String.substring (II)Ljava/lang/String;
      // 3a: astore 4
      // 3c: aload 4
      // 3e: ldc_w "this as java.lang.String…ing(startIndex, endIndex)"
      // 41: invokestatic ne/k.e (Ljava/lang/Object;Ljava/lang/String;)V
      // 44: getstatic c8/v.c Ljava/lang/String;
      // 47: aload 4
      // 49: invokestatic ne/k.a (Ljava/lang/Object;Ljava/lang/Object;)Z
      // 4c: ifeq 86
      // 4f: getstatic c8/v.f Ljava/util/ArrayList;
      // 52: astore 3
      // 53: aload 3
      // 54: invokestatic rb/a.e (Ljava/util/List;)Z
      // 57: istore 1
      // 58: iload 1
      // 59: ifeq 5f
      // 5c: aload 2
      // 5d: monitorexit
      // 5e: return
      // 5f: aload 3
      // 60: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 65: astore 3
      // 66: aload 3
      // 67: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 6c: ifeq 83
      // 6f: aload 3
      // 70: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 75: checkcast c8/k
      // 78: getstatic c8/v.d Ljava/util/HashMap;
      // 7b: invokeinterface c8/k.Y0 (Ljava/lang/Object;)V 2
      // 80: goto 66
      // 83: aload 2
      // 84: monitorexit
      // 85: return
      // 86: aload 4
      // 88: putstatic c8/v.c Ljava/lang/String;
      // 8b: getstatic be/x.a Lbe/x;
      // 8e: astore 4
      // 90: aload 2
      // 91: monitorexit
      // 92: aload 3
      // 93: invokestatic io/reactivex/Observable.just (Ljava/lang/Object;)Lio/reactivex/Observable;
      // 96: new c8/l
      // 99: dup
      // 9a: getstatic c8/v$f.a Lc8/v$f;
      // 9d: invokespecial c8/l.<init> (Lme/l;)V
      // a0: invokevirtual io/reactivex/Observable.map (Lio/reactivex/functions/Function;)Lio/reactivex/Observable;
      // a3: new c8/m
      // a6: dup
      // a7: getstatic c8/v$g.a Lc8/v$g;
      // aa: invokespecial c8/m.<init> (Lme/l;)V
      // ad: invokevirtual io/reactivex/Observable.map (Lio/reactivex/functions/Function;)Lio/reactivex/Observable;
      // b0: invokestatic u2/f.b ()Lio/reactivex/ObservableTransformer;
      // b3: invokevirtual io/reactivex/Observable.compose (Lio/reactivex/ObservableTransformer;)Lio/reactivex/Observable;
      // b6: new c8/n
      // b9: dup
      // ba: getstatic c8/v$h.a Lc8/v$h;
      // bd: invokespecial c8/n.<init> (Lme/l;)V
      // c0: new c8/o
      // c3: dup
      // c4: getstatic c8/v$i.a Lc8/v$i;
      // c7: invokespecial c8/o.<init> (Lme/l;)V
      // ca: invokevirtual io/reactivex/Observable.subscribe (Lio/reactivex/functions/Consumer;Lio/reactivex/functions/Consumer;)Lio/reactivex/disposables/Disposable;
      // cd: pop
      // ce: return
      // cf: astore 3
      // d0: aload 2
      // d1: monitorexit
      // d2: goto d7
      // d5: aload 3
      // d6: athrow
      // d7: goto d5
      // try (20 -> 40): 91 null
      // try (45 -> 48): 91 null
      // try (48 -> 56): 91 null
      // try (60 -> 64): 91 null
   }

   public static void b(me.l var0, Object var1) {
      z0(var0, var1);
   }

   public static HashMap c(me.l var0, Object var1) {
      return x0(var0, var1);
   }

   public static void d(me.l var0, Object var1) {
      t(var0, var1);
   }

   public static int e(me.p var0, Object var1, Object var2) {
      return u0(var0, var1, var2);
   }

   public static ArrayList g(me.l var0, Object var1) {
      return w0(var0, var1);
   }

   private static final ArrayList w0(me.l var0, Object var1) {
      ne.k.f(var0, "$tmp0");
      return (ArrayList)var0.f(var1);
   }

   private final void x(HashMap var1) {
      if (var1.size() > 0) {
         Collection var3 = var1.values();
         ne.k.e(var3, "everyDayEpg.values");

         for (ArrayList var4 : (Collection<ArrayList>)var3) {
            if (rb.a.h(var4)) {
               var4.clear();
            }
         }
      }
   }

   private static final HashMap x0(me.l var0, Object var1) {
      ne.k.f(var0, "$tmp0");
      return (HashMap)var0.f(var1);
   }

   private final boolean y(boolean var1) {
      String var3 = k2.c.g("yyyyMMddHHmm");
      LiveReserveDao var4 = LiveReserveDao.INSTANCE;
      ne.k.e(var3, "curDate");
      boolean var2 = var4.deleteExpireData(Long.parseLong(var3));
      if (var1) {
         this.A0();
      }

      return var2;
   }

   private static final void y0(me.l var0, Object var1) {
      ne.k.f(var0, "$tmp0");
      var0.f(var1);
   }

   private static final void z0(me.l var0, Object var1) {
      ne.k.f(var0, "$tmp0");
      var0.f(var1);
   }

   public final boolean A(String var1) {
      ne.k.f(var1, "date");
      boolean var2 = LiveReserveDao.INSTANCE.deleteByDate(var1);
      this.A0();
      return var2;
   }

   public final void B(ReservationList var1) {
      if (var1 != null) {
         LiveReserveDao.INSTANCE.deleteItemById(var1.getChannelCode(), var1.getContent(), var1.getTime());
         this.A0();
      }
   }

   public final void B0(k var1) {
      ne.k.f(var1, "callback");
      ArrayList var2 = f;
      if (var2.contains(var1)) {
         var2.remove(var1);
      }
   }

   public final void C(Channel var1, EpgProgram var2) {
      LiveReserveDao var6 = LiveReserveDao.INSTANCE;
      Object var5 = null;
      String var8;
      if (var1 != null) {
         var8 = var1.getChannelCode();
      } else {
         var8 = null;
      }

      String var3;
      if (var2 != null) {
         var3 = var2.getProgramName();
      } else {
         var3 = null;
      }

      StringBuilder var7 = new StringBuilder();
      String var4;
      if (var2 != null) {
         var4 = var2.getStart();
      } else {
         var4 = null;
      }

      var7.append(var4);
      var7.append('-');
      var4 = (String)var5;
      if (var2 != null) {
         var4 = var2.getStop();
      }

      var7.append(var4);
      var6.deleteItemById(var8, var3, var7.toString());
   }

   public final void C0(ReservationList var1) {
      ne.k.f(var1, "reserve");
      LiveReserveDao.INSTANCE.updateItemByDCT(var1.getChannelCode(), var1.getDate(), var1.getContent(), var1.getTime(), var1.isRestore());
      this.A0();
   }

   public final void D() {
      xb.d.a.s();
   }

   public final void D0(ReservationList var1) {
      ne.k.f(var1, "reserve");
      LiveReserveDao.INSTANCE.updateNotifyByDCT(var1.getChannelCode(), var1.getDate(), var1.getContent(), var1.getTime(), var1.isNotified());
   }

   public final boolean G() {
      return l;
   }

   public final Channel H() {
      return i;
   }

   public final String I() {
      String var2 = h;
      String var1 = var2;
      if (var2 == null) {
         var1 = "";
      }

      return var1;
   }

   public final int J() {
      return g;
   }

   public final int K() {
      return k;
   }

   public final ArrayList L(String var1) {
      if (var1 == null) {
         return new ArrayList();
      }

      BackProgram var3 = (BackProgram)m.get(var1);
      if (var3 != null) {
         ArrayList var2 = var3.getBackProgramList();
         ArrayList var4 = var2;
         if (var2 != null) {
            return var4;
         }
      }

      return new ArrayList();
   }

   public final long M(String var1) {
      ne.k.f(var1, "channelCode");
      BackProgram var4 = (BackProgram)m.get(var1);
      long var2;
      if (var4 != null) {
         var2 = var4.getRequestTime();
      } else {
         var2 = 0L;
      }

      return var2;
   }

   public final ArrayList N(String var1, EpgDate var2) {
      ArrayList var3 = new ArrayList();
      if (!xb.d.a.k()) {
         this.D();
         return var3;
      }

      if (!rb.a.d(var1) && var2 != null) {
         List var7 = this.E(var1, var2.getYearInfo());
         String var4 = new SimpleDateFormat("yyyyMMddHHmmss", Locale.getDefault()).format(new Date());
         if (rb.a.h(var7) && var7 != null) {
            for (EpgProgram var5 : (List<EpgProgram>)var7) {
               String var9 = var5.getEndTime();
               var1 = var9;
               if (var9 == null) {
                  var1 = "";
               }

               if (var4.compareTo(var1) < 0) {
                  var3.add(var5);
               }
            }
         }
      }

      return var3;
   }

   public final ArrayList O(EpgDate var1, List var2) {
      ne.k.f(var2, "epgPrograms");
      ArrayList var3 = new ArrayList();
      String var5 = k2.c.g("yyyy-MM-dd");
      if (var1 != null && !rb.a.e(var2) && var5.compareTo(var1.getYearInfo()) >= 0) {
         String var4 = new SimpleDateFormat("HH:mm", Locale.getDefault()).format(new Date());
         StringBuilder var6 = new StringBuilder();
         var6.append(var5);
         var6.append(var4);
         var4 = var6.toString();

         for (EpgProgram var9 : (List<EpgProgram>)var2) {
            if (ne.k.a(var9.getDate(), var1.getYearInfo())) {
               var6 = new StringBuilder();
               var6.append(var9.getDate());
               var6.append(var9.getStart());
               if (var4.compareTo(var6.toString()) > 0) {
                  var6 = new StringBuilder();
                  var6.append(var9.getDate());
                  var6.append(var9.getStop());
                  if (var4.compareTo(var6.toString()) > 0) {
                     var3.add(var9);
                  }
               }
            }
         }
      }

      return var3;
   }

   public final Channel P() {
      return j;
   }

   public final ArrayList Q() {
      return e;
   }

   public final void R(Context var1, int var2) {
      ne.k.f(var1, "context");
      xb.d var3 = xb.d.a;
      var3.i(var1, var2);
      var3.v(this);
   }

   public final void S(Channel var1, EpgDate var2, EpgProgram var3) {
      ne.k.f(var2, "epgDate");
      ne.k.f(var3, "epg");
      if (var1 != null) {
         LiveReserveDao var4 = LiveReserveDao.INSTANCE;
         String var5 = var1.getChannelCode();
         String var6 = var1.getName();
         String var7 = var2.getYearInfo();
         StringBuilder var9 = new StringBuilder();
         var9.append(var3.getStart());
         var9.append('-');
         var9.append(var3.getStop());
         String var8 = var9.toString();
         String var11 = var3.getProgramName();
         String var10 = var11;
         if (var11 == null) {
            var10 = "";
         }

         var4.insert(new ReservationList(var5, var6, var7, var8, var10, o0.a.i(var1.getPosterList(), ((o0.a) null).d), 1));
         this.A0();
      }
   }

   public final boolean U() {
      return xb.d.a.j();
   }

   public final int V(EpgProgram var1) {
      ne.k.f(var1, "epgResultData");
      long var9 = new Date().getTime();
      String var11 = var1.getDate();
      String var12 = var1.getStart();
      String var15 = var1.getStop();
      StringBuilder var13 = new StringBuilder();
      var13.append(var11);
      var13.append(' ');
      var13.append(var12);
      var12 = var13.toString();
      var13 = new StringBuilder();
      var13.append(var11);
      var13.append(' ');
      var13.append(var15);
      String var16 = var13.toString();
      byte var2 = 0;

      long var5;
      long var7;
      try {
         SimpleDateFormat var17 = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault());
         var7 = var17.parse(var12).getTime();
         var5 = var17.parse(var16).getTime();
      } catch (ParseException var14) {
         var14.printStackTrace();
         DiagnosticsLog.append("Epg", "Failed to parse EPG time range '" + var12 + "' - '" + var16 + "': " + Log.getStackTraceString(var14));
         return var2;
      }

      long var3 = var5;
      if (var7 > var5) {
         var3 = var5 + 86400000L;
      }

      if (var3 >= var9) {
         if (var9 >= var7 && var9 <= var3) {
            var2 = 1;
         } else if (var9 < var7) {
            var2 = 2;
         }
      }

      return var2;
   }

   public final boolean W(String var1) {
      if (rb.a.d(var1)) {
         return false;
      }

      Channel var2 = j;
      String var3;
      if (var2 != null) {
         var3 = var2.getChannelCode();
      } else {
         var3 = null;
      }

      return ne.k.a(var1, var3);
   }

   public final void X(d0 var1) {
      ne.k.f(var1, "callback");
      i0.a.h(var1);
   }

   public final ArrayList Y(String var1) {
      ArrayList var5 = new ArrayList();
      if (!xb.d.a.k()) {
         return var5;
      }

      String var4 = new SimpleDateFormat("yyyyMMddHHmmss", Locale.getDefault()).format(new Date());
      StringBuilder var2 = new StringBuilder();
      ne.k.e(var4, "curTime");
      String var3 = var4.substring(0, 4);
      ne.k.e(var3, "this as java.lang.String…ing(startIndex, endIndex)");
      var2.append(var3);
      var2.append('-');
      var3 = var4.substring(4, 6);
      ne.k.e(var3, "this as java.lang.String…ing(startIndex, endIndex)");
      var2.append(var3);
      var2.append('-');
      var3 = var4.substring(6, 8);
      ne.k.e(var3, "this as java.lang.String…ing(startIndex, endIndex)");
      var2.append(var3);
      List var8 = this.E(var1, var2.toString());
      if (rb.a.h(var8)) {
         ne.k.c(var8);

         for (EpgProgram var7 : (List<EpgProgram>)var8) {
            if (!rb.a.d(var7.getProgramName())) {
               var3 = var7.getStartTime();
               String var12 = "";
               var1 = var3;
               if (var3 == null) {
                  var1 = "";
               }

               if (var4.compareTo(var1) >= 0) {
                  var3 = var7.getEndTime();
                  var1 = var3;
                  if (var3 == null) {
                     var1 = "";
                  }

                  if (var4.compareTo(var1) <= 0) {
                     var5.add(var7);
                     continue;
                  }
               }

               var1 = var7.getStartTime();
               if (var1 == null) {
                  var1 = var12;
               }

               if (var4.compareTo(var1) < 0) {
                  var5.add(var7);
                  break;
               }
            }
         }
      }

      return var5;
   }

   public final ArrayList Z(long var1, boolean var3) {
      int var4;
      if (var3) {
         var4 = -6;
      } else {
         var4 = 0;
      }

      ArrayList var5 = new ArrayList();
      SimpleDateFormat var8 = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());

      while (var4 < 7) {
         String var7 = var8.format(new Date(var4 * 24 * 3600000 + var1));
         ne.k.e(var7, "yearInfo");
         String var6 = var7.substring(5);
         ne.k.e(var6, "this as java.lang.String).substring(startIndex)");
         var5.add(new EpgDate(var6, var7));
         var4++;
      }

      return var5;
   }

   @Override
   public void a(File var1) {
      ne.k.f(var1, "epgFile");
      if (var1.exists()) {
         try {
            this.i0(var1);
         } catch (Exception var2) {
            var2.printStackTrace();
            DiagnosticsLog.append("Epg", "Failed to load EPG file " + var1 + ": " + Log.getStackTraceString(var2));
         }
      }
   }

   public final void a0(List var1, String var2) {
      ne.k.f(var1, "epgPrograms");
      if (!rb.a.e(var1) && !rb.a.d(var2)) {
         // One disk query for the whole list instead of one per EPG program.
         ArrayList var7 = LiveReserveDao.INSTANCE.queryAll();
         HashSet var8 = new HashSet();
         if (var7 != null) {
            Iterator var9 = var7.iterator();

            while (var9.hasNext()) {
               ReservationList var10 = (ReservationList)var9.next();
               String var11 = var10.getChannelCode();
               String var12 = var10.getContent();
               String var13 = var10.getTime();
               String var14 = var10.getDate();
               if (var11 != null && var12 != null && !var12.isEmpty() && var13 != null && var14 != null && var11.equals(var2)) {
                  var8.add(var11 + '\u0001' + var12 + '\u0001' + var13 + '\u0001' + var14);
               }
            }
         }

         for (Object var6x : var1) {
            EpgProgram var6 = (EpgProgram)var6x;
            String var15 = var6.getProgramName();
            String var16 = var6.getStart() + '-' + var6.getStop();
            String var17 = var6.getDate();
            if (var15 != null && var6.getStart() != null && var6.getStop() != null && var17 != null
                  && var8.contains(var2 + '\u0001' + var15 + '\u0001' + var16 + '\u0001' + var17)) {
               var6.setFlag(1);
            } else {
               var6.setFlag(0);
            }
         }
      }
   }

   public final ArrayList b0(EpgDate var1, EpgProgram var2) {
      ne.k.f(var1, "epgDate");
      ne.k.f(var2, "epg");
      ArrayList var3 = LiveReserveDao.INSTANCE.queryStartTime(var2.getStart(), var1.getYearInfo());
      ne.k.e(var3, "INSTANCE.queryStartTime(…tart(), epgDate.yearInfo)");
      return var3;
   }

   public final ArrayList c0() {
      this.y(false);
      String var2 = k2.c.g("yyyy-MM-dd HH:mm");
      ne.k.e(var2, "date");
      String var1 = var2.substring(0, 10);
      ne.k.e(var1, "this as java.lang.String…ing(startIndex, endIndex)");
      var2 = var2.substring(11);
      ne.k.e(var2, "this as java.lang.String).substring(startIndex)");
      ArrayList var3 = LiveReserveDao.INSTANCE.queryReserveNotifyList(var1, var2);
      ne.k.e(var3, "INSTANCE.queryReserveNotifyList(curDate, curTime)");
      return var3;
   }

   public final ArrayList d0(long var1) {
      ArrayList var8 = new ArrayList();

      for (int var3 = 0; var3 < 7; var3++) {
         Date var6 = new Date(var3 * 24 * 3600000 + var1);
         Calendar var5 = Calendar.getInstance();
         var5.setTime(var6);
         int var4 = var5.get(1);
         String var12 = String.valueOf(var5.get(2) + 1);
         String var7 = String.valueOf(var5.get(5));
         Integer var9 = Integer.valueOf(var12);
         ne.k.e(var9, "valueOf(month)");
         String var10 = var12;
         if (var9.intValue() < 10) {
            StringBuilder var11 = new StringBuilder();
            var11.append('0');
            var11.append(var12);
            var10 = var11.toString();
         }

         var9 = Integer.valueOf(var7);
         ne.k.e(var9, "valueOf(day)");
         String var13 = var7;
         if (var9.intValue() < 10) {
            StringBuilder var14 = new StringBuilder();
            var14.append('0');
            var14.append(var7);
            var13 = var14.toString();
         }

         StringBuilder var15 = new StringBuilder();
         var15.append(var10);
         var15.append('-');
         var15.append(var13);
         var7 = var15.toString();
         StringBuilder var18 = new StringBuilder();
         var18.append(String.valueOf(var4));
         var18.append('-');
         var18.append(var10);
         var18.append('-');
         var18.append(var13);
         var8.add(new ReserveDate(var7, var18.toString()));
      }

      return var8;
   }

   public final ArrayList e0(String var1) {
      ne.k.f(var1, "date");
      this.y(false);
      ArrayList var2 = LiveReserveDao.INSTANCE.queryByDate(var1);
      this.s0(var2);
      ne.k.e(var2, "reserveList");
      return var2;
   }

   public final void f0(k var1) {
      ne.k.f(var1, "callback");
      ArrayList var2 = f;
      if (!var2.contains(var1)) {
         var2.add(var1);
         this.v0();
      }
   }

   public final void k0(boolean var1) {
      l = var1;
   }

   public final void l0(Channel var1) {
      ne.k.f(var1, "backChannel");
      i = var1;
   }

   public final void m0(String var1) {
      ne.k.f(var1, "backChannelCode");
      h = var1;
   }

   public final void n0(int var1) {
      g = var1;
   }

   public final void o0(int var1) {
      k = var1;
   }

   @Override
   public void onFinished() {
      if (!rb.a.e(f)) {
         this.v0();
      }
   }

   public final void p0(String var1, ArrayList var2) {
      ne.k.f(var1, "channelCode");
      ne.k.f(var2, "epgPrograms");
      m.put(var1, new BackProgram(var1, var2, System.currentTimeMillis()));
   }

   public final ArrayList q(List var1) {
      ne.k.f(var1, "epgPrograms");
      ArrayList var4 = new ArrayList();
      if (rb.a.e(var1)) {
         return var4;
      }

      for (EpgProgram var6 : (List<EpgProgram>)var1) {
         if (!ne.k.a(var6.getType(), "1")) {
            String var3 = var6.getStart();
            String var8 = var6.getStop();
            if ((!ne.k.a(var6.getType(), "0") || !a.T(var6)) && !rb.a.d(var3) && !rb.a.d(var8)) {
               String var2 = var6.getDate();
               l0 var7 = l0.a;
               StringBuilder var10 = new StringBuilder();
               var10.append(var2);
               var10.append(' ');
               var10.append(var3);
               String var11 = var7.e(var10.toString(), "yyyy-MM-dd HH:mm");
               if (!rb.a.d(var11)) {
                  StringBuilder var27 = new StringBuilder();
                  var27.append(var2);
                  var27.append(' ');
                  var27.append(var8);
                  var2 = var7.e(var27.toString(), "yyyy-MM-dd HH:mm");
                  if (!rb.a.d(var2)) {
                     var3 = var11.substring(0, 10);
                     ne.k.e(var3, "this as java.lang.String…ing(startIndex, endIndex)");
                     String var9s = var2.substring(0, 10);
                     ne.k.e(var9s, "this as java.lang.String…ing(startIndex, endIndex)");
                     if (ne.k.a(var3, var9s)) {
                        var3 = var11.substring(0, 10);
                        ne.k.e(var3, "this as java.lang.String…ing(startIndex, endIndex)");
                        var6.setDate(var3);
                        String var20 = var11.substring(11);
                        ne.k.e(var20, "this as java.lang.String).substring(startIndex)");
                        var6.setStart(var20);
                        String var21 = var2.substring(11);
                        ne.k.e(var21, "this as java.lang.String).substring(startIndex)");
                        var6.setStop(var21);
                        var4.add(var6);
                     } else {
                        String var14;
                        StringBuilder var9;
                        label60: {
                           var2 = var11.substring(0, 10);
                           ne.k.e(var2, "this as java.lang.String…ing(startIndex, endIndex)");
                           var6.setDate(var2);
                           String var12 = var11.substring(11);
                           ne.k.e(var12, "this as java.lang.String).substring(startIndex)");
                           var6.setStart(var12);
                           var6.setStop("23:59");
                           var4.add(var6);
                           var9 = new StringBuilder();
                           String var13 = var6.getEndTime();
                           var2 = "";
                           if (var13 != null) {
                              var3 = var13.substring(0, 4);
                              ne.k.e(var3, "this as java.lang.String…ing(startIndex, endIndex)");
                              var14 = var3;
                              if (var3 != null) {
                                 break label60;
                              }
                           }

                           var14 = "";
                        }

                        String var16;

                        label55: {
                           var9.append(var14);
                           var9.append('-');
                           String var15 = var6.getEndTime();
                           if (var15 != null) {
                              var3 = var15.substring(4, 6);
                              ne.k.e(var3, "this as java.lang.String…ing(startIndex, endIndex)");
                              var16 = var3;
                              if (var3 != null) {
                                 break label55;
                              }
                           }

                           var16 = "";
                        }

                        var9.append(var16);
                        var9.append('-');
                        var3 = var6.getEndTime();
                        String var17 = var2;
                        if (var3 != null) {
                           var17 = var3.substring(6, 8);
                           ne.k.e(var17, "this as java.lang.String…ing(startIndex, endIndex)");
                           if (var17 == null) {
                              var17 = var2;
                           }
                        }

                        var9.append(var17);
                        var9.append(' ');
                        var9.append(var8);
                        String var18 = var7.e(var9.toString(), "yyyy-MM-dd HH:mm");
                        var2 = var18.substring(11);
                        ne.k.e(var2, "this as java.lang.String).substring(startIndex)");
                        if (!ne.k.a(var2, "00:00")) {
                           EpgProgram var26 = var6.clone();
                           var3 = var18.substring(0, 10);
                           ne.k.e(var3, "this as java.lang.String…ing(startIndex, endIndex)");
                           var26.setDate(var3);
                           var26.setStart("00:00");
                           String var19 = var18.substring(11);
                           ne.k.e(var19, "this as java.lang.String).substring(startIndex)");
                           var26.setStop(var19);
                           var4.add(var26);
                        }
                     }
                  }
               }
            }
         }
      }

      return var4;
   }

   public final void q0(Channel var1) {
      j = var1;
   }

   public final void r(ArrayList var1, int var2, String var3) {
      if (!rb.a.e(var1)) {
         Observable.create(new ObservableOnSubscribe<Object>() {
            public void subscribe(ObservableEmitter<Object> var1x) {
               s(var1, var2, var1x);
            }
         }).compose(u2.f.b()).subscribe(new Consumer<Object>() {
            public void accept(Object var1x) {
               new v$a(var3).f(var1x);
            }
         }, new Consumer<Throwable>() {
            public void accept(Throwable var1x) {
               v$b.a.f(var1x);
            }
         });
      }
   }

   public final void r0(ArrayList var1) {
      ne.k.f(var1, "playingEpgs");
      ArrayList var2 = e;
      var2.clear();
      if (!rb.a.e(var1)) {
         var2.addAll(var1);
      }
   }

   public final void t0(List var1) {
      if (!rb.a.e(var1)) {
         try {
            v$e var2 = v$e.a;
            Comparator<EpgProgram> var3 = new Comparator<EpgProgram>() {
               public int compare(EpgProgram var1x, EpgProgram var2x) {
                  return var2.a(var1x, var2x);
               }
            };
            Collections.sort(var1, var3);
         } catch (Exception var4) {
            var4.printStackTrace();
            DiagnosticsLog.append("Epg", "Failed to sort EPG programs: " + Log.getStackTraceString(var4));
         }
      }
   }

   public final void v() {
      i0.a.f();
   }

   public final void w(String var1) {
      if (var1 != null) {
         BackProgram var2 = (BackProgram)m.get(var1);
         if (var2 != null) {
            ArrayList var3 = var2.getBackProgramList();
            if (var3 != null) {
               var3.clear();
            }
         }
      }
   }

   public final void z(ReservationList var1) {
      ne.k.f(var1, "reserve");
      LiveReserveDao.INSTANCE.deleteItemByDCT(var1.getChannelCode(), var1.getDate(), var1.getContent(), var1.getTime());
      this.A0();
   }
}
