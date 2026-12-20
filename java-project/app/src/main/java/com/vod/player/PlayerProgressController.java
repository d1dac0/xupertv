package com.vod.player;

import com.module.bean.Link;
import com.request.result.AssetData;
import com.request.result.SimpleProgramList;
import com.titan.ranger.bean.Program;
import io.reactivex.ObservableEmitter;
import me.l;
import ud.c0;
import ud.n1;

/**
 * Owns the VOD playback-position persistence: saving the current position and
 * the album history record when playback stops, loading the stored Link for a
 * program, and the resume dialog that restores the saved position before
 * playback starts.
 *
 * <p>State stays in the player fragment (ud.n1) and is reached through
 * {@link Host}, so the fragment keeps every field and method it exposes to the
 * binary classes while the persistence logic lives here.
 */
public final class PlayerProgressController {
   private final Host host;

   public PlayerProgressController(Host host) {
      ne.k.f(host, "host");
      this.host = host;
   }

   /** The player fragment state required by the progress persistence. */
   public interface Host {
      n1 fragment();

      String programId();

      AssetData assetData();

      SimpleProgramList currentProgram();

      int currentGroupIndex();

      ed.d videoView();

      int startPosition();

      void setStartPosition(int position);

      boolean isStopped();

      boolean isFragmentUsable();

      androidx.fragment.app.o fragmentManager();

      void setResumeOnStart(boolean resume);

      void startProgram(Program program);
   }

   /**
    * Saves the current playback position and updates the album history record.
    * A position within the last ten seconds (or {@code forceZero}) is stored as
    * zero so a finished program restarts from the beginning.
    */
   public final void save(boolean forceZero) {
      if (this.host.isStopped()) {
         return;
      }

      if (this.host.videoView() == null) {
         ne.k.r("mVideoView");
      }

      ed.d videoView = this.host.videoView();
      if (videoView == null) {
         ne.k.r("mVideoView");
         videoView = null;
      }

      int current = (int)videoView.getCurrentProgress();
      if (current == -1) {
         return;
      }

      ne.s holder = new ne.s();
      videoView = this.host.videoView();
      if (videoView == null) {
         ne.k.r("mVideoView");
         videoView = null;
      }

      int position;
      if (current >= (int)videoView.getDuration() - 10000) {
         position = 0;
      } else {
         position = current;
      }

      holder.a = position;
      if (forceZero) {
         holder.a = 0;
      }

      if (holder.a > 0) {
         this.host.setStartPosition(holder.a);
      }

      u2.g.c("save album", new c0(this.host.assetData(), current, this.host.fragment(), this.host.currentProgram(), this.host.currentGroupIndex(), holder), false);
   }

   /** Loads the stored Link for the current program and emits it. */
   public final void emitLink(ObservableEmitter emitter) {
      l2.g service = (l2.g)mc.i.e(l2.g.class);
      Link link;
      if (service != null) {
         link = service.c(this.host.programId());
      } else {
         link = null;
      }

      Link result = link;
      if (link == null) {
         result = new Link();
      }

      emitter.onNext(result);
      emitter.onComplete();
   }

   /** Shows the resume dialog for a stored position, if the player is usable. */
   public final void showResumeDialog(int recordTime, l callback) {
      if (this.host.isFragmentUsable()) {
         xa.b1.a.f(this.host.fragmentManager(), recordTime, callback);
      }
   }

   /** Starts the program from the beginning. */
   public final void startFromBeginning(Program program) {
      if (this.host.isFragmentUsable()) {
         this.host.setStartPosition(0);
         program.setStart(this.host.startPosition());
         this.host.startProgram(program);
      }
   }

   /** Applies the user's resume choice and starts the program. */
   public final void onResumeDecision(boolean resume, Link link, Program program) {
      this.host.setResumeOnStart(false);
      int start = resume ? link.getRecordTime() : 0;
      this.host.setStartPosition(start);
      program.setStart(this.host.startPosition());
      this.host.startProgram(program);
   }

   /** Writes the album/audio/subtitle history record for the current program. */
   public static void persist(AssetData param0, int param1, n1 param2, SimpleProgramList param3, int param4, ne.s param5) {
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
      // 000: aload 2
      // 001: ldc_w "this$0"
      // 004: invokestatic ne/k.f (Ljava/lang/Object;Ljava/lang/String;)V
      // 007: aload 5
      // 009: ldc_w "$recordTime"
      // 00c: invokestatic ne/k.f (Ljava/lang/Object;Ljava/lang/String;)V
      // 00f: aload 0
      // 010: ifnull 4e7
      // 013: iload 1
      // 014: sipush 5000
      // 017: if_icmple 4e7
      // 01a: ldc ud/n1
      // 01c: monitorenter
      // 01d: ldc_w l2/g
      // 020: bipush 0
      // 021: anewarray 1179
      // 024: invokestatic mc/i.e (Ljava/lang/Class;[Ljava/lang/Object;)Ljava/lang/Object;
      // 027: checkcast l2/g
      // 02a: astore 6
      // 02c: aconst_null
      // 02d: astore 8
      // 02f: aload 6
      // 031: ifnull 04a
      // 034: aload 6
      // 036: aload 0
      // 037: invokevirtual com/request/result/AssetData.getContentId ()Ljava/lang/String;
      // 03a: getstatic fa/d.a Lfa/d;
      // 03d: invokevirtual fa/d.x0 ()I
      // 040: invokeinterface l2/g.g (Ljava/lang/String;I)Lcom/module/bean/Album; 3
      // 045: astore 6
      // 047: goto 04d
      // 04a: aconst_null
      // 04b: astore 6
      // 04d: aload 6
      // 04f: astore 7
      // 051: aload 6
      // 053: ifnonnull 074
      // 056: new com/module/bean/Album
      // 059: astore 7
      // 05b: aload 7
      // 05d: invokespecial com/module/bean/Album.<init> ()V
      // 060: aload 7
      // 062: getstatic fa/d.a Lfa/d;
      // 065: invokevirtual fa/d.x0 ()I
      // 068: invokevirtual com/module/bean/Album.setTypeId (I)V
      // 06b: aload 7
      // 06d: aload 0
      // 06e: invokevirtual com/request/result/AssetData.getContentId ()Ljava/lang/String;
      // 071: invokevirtual com/module/bean/Album.setContentId (Ljava/lang/String;)V
      // 074: aload 7
      // 076: aload 0
      // 077: invokevirtual com/request/result/AssetData.getProgramType ()Ljava/lang/String;
      // 07a: invokevirtual com/module/bean/Album.setAlbumType (Ljava/lang/String;)V
      // 07d: aload 7
      // 07f: aload 2
      // 080: getfield ud/n1.E0 Ljava/lang/String;
      // 083: invokevirtual com/module/bean/Album.setShelveType (Ljava/lang/String;)V
      // 086: aload 7
      // 088: aload 0
      // 089: invokevirtual com/request/result/AssetData.getName ()Ljava/lang/String;
      // 08c: invokevirtual com/module/bean/Album.setAlbumTitle (Ljava/lang/String;)V
      // 08f: aload 7
      // 091: getstatic xa/o0.a Lxa/o0;
      // 094: aload 0
      // 095: invokevirtual com/request/result/AssetData.getPosterList ()Ljava/util/List;
      // 098: getstatic xa/o0$a.d Lxa/o0$a;
      // 09b: invokevirtual xa/o0.i (Ljava/util/List;Lxa/o0$a;)Ljava/lang/String;
      // 09e: invokevirtual com/module/bean/Album.setAlbumPic (Ljava/lang/String;)V
      // 0a1: aload 7
      // 0a3: aload 0
      // 0a4: invokevirtual com/request/result/AssetData.getScore ()F
      // 0a7: invokevirtual com/module/bean/Album.setMovieRate (F)V
      // 0aa: aload 3
      // 0ab: ifnull 0ba
      // 0ae: aload 3
      // 0af: invokevirtual com/request/result/SimpleProgramList.getSeriesNumber ()I
      // 0b2: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 0b5: astore 6
      // 0b7: goto 0bd
      // 0ba: aconst_null
      // 0bb: astore 6
      // 0bd: aload 7
      // 0bf: aload 6
      // 0c1: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 0c4: invokevirtual com/module/bean/Album.setPlayIndexTitle (Ljava/lang/String;)V
      // 0c7: aload 7
      // 0c9: iload 4
      // 0cb: invokevirtual com/module/bean/Album.setPostiveplayIndex (I)V
      // 0ce: aload 0
      // 0cf: invokevirtual com/request/result/AssetData.getSimpleProgramList ()Ljava/util/List;
      // 0d2: astore 6
      // 0d4: aload 6
      // 0d6: ifnull 0e4
      // 0d9: aload 6
      // 0db: invokeinterface java/util/List.size ()I 1
      // 0e0: istore 1
      // 0e1: goto 0e6
      // 0e4: bipush 0
      // 0e5: istore 1
      // 0e6: aload 7
      // 0e8: iload 1
      // 0e9: invokevirtual com/module/bean/Album.setStreamNumber (I)V
      // 0ec: aload 7
      // 0ee: aload 0
      // 0ef: invokevirtual com/request/result/AssetData.getUpdateCount ()I
      // 0f2: invokevirtual com/module/bean/Album.setAlbumState (I)V
      // 0f5: aload 7
      // 0f7: aload 0
      // 0f8: invokevirtual com/request/result/AssetData.getVolumnCount ()I
      // 0fb: invokevirtual com/module/bean/Album.setTotalNum (I)V
      // 0fe: aload 7
      // 100: invokestatic xa/p1.d ()Ljava/lang/String;
      // 103: invokevirtual com/module/bean/Album.setTime (Ljava/lang/String;)V
      // 106: aload 7
      // 108: aload 0
      // 109: invokevirtual com/request/result/AssetData.getAlias ()Ljava/lang/String;
      // 10c: invokevirtual com/module/bean/Album.setAlias (Ljava/lang/String;)V
      // 10f: aload 0
      // 110: invokevirtual com/request/result/AssetData.getContentType ()Ljava/lang/String;
      // 113: astore 9
      // 115: aload 9
      // 117: astore 6
      // 119: aload 9
      // 11b: ifnonnull 122
      // 11e: ldc ""
      // 120: astore 6
      // 122: aload 7
      // 124: aload 6
      // 126: invokevirtual com/module/bean/Album.setContentType (Ljava/lang/String;)V
      // 129: getstatic com/module/bean/AudioInfoUtil.INSTANCE Lcom/module/bean/AudioInfoUtil;
      // 12c: astore 10
      // 12e: aload 2
      // 12f: getfield ud/n1.A0 Lcom/request/result/AssetData;
      // 132: astore 6
      // 134: aload 6
      // 136: ifnull 149
      // 139: aload 6
      // 13b: invokevirtual com/request/result/AssetData.getContentId ()Ljava/lang/String;
      // 13e: astore 9
      // 140: aload 9
      // 142: astore 6
      // 144: aload 9
      // 146: ifnonnull 14d
      // 149: ldc ""
      // 14b: astore 6
      // 14d: aload 10
      // 14f: aload 6
      // 151: invokevirtual com/module/bean/AudioInfoUtil.getSelectSwitch (Ljava/lang/String;)Ljava/lang/Boolean;
      // 154: astore 9
      // 156: aload 9
      // 158: astore 6
      // 15a: aload 9
      // 15c: ifnonnull 163
      // 15f: ldc ""
      // 161: astore 6
      // 163: aload 7
      // 165: aload 6
      // 167: invokevirtual java/lang/Object.toString ()Ljava/lang/String;
      // 16a: invokevirtual com/module/bean/Album.setSubLanguageSwitch (Ljava/lang/String;)V
      // 16d: aload 2
      // 16e: getfield ud/n1.A0 Lcom/request/result/AssetData;
      // 171: astore 6
      // 173: aload 6
      // 175: ifnull 188
      // 178: aload 6
      // 17a: invokevirtual com/request/result/AssetData.getContentId ()Ljava/lang/String;
      // 17d: astore 9
      // 17f: aload 9
      // 181: astore 6
      // 183: aload 9
      // 185: ifnonnull 18c
      // 188: ldc ""
      // 18a: astore 6
      // 18c: aload 10
      // 18e: aload 6
      // 190: invokevirtual com/module/bean/AudioInfoUtil.getSelectSubtitle (Ljava/lang/String;)Lcom/module/bean/RecordSubtitleInfoBean;
      // 193: astore 6
      // 195: aload 6
      // 197: ifnull 1a4
      // 19a: aload 6
      // 19c: invokevirtual com/module/bean/RecordSubtitleInfoBean.getSubTitleLanguage ()Ljava/lang/String;
      // 19f: astore 6
      // 1a1: goto 1a7
      // 1a4: aconst_null
      // 1a5: astore 6
      // 1a7: aload 7
      // 1a9: aload 6
      // 1ab: invokevirtual com/module/bean/Album.setSubLanguage (Ljava/lang/String;)V
      // 1ae: aload 2
      // 1af: getfield ud/n1.A0 Lcom/request/result/AssetData;
      // 1b2: astore 6
      // 1b4: aload 6
      // 1b6: ifnull 1c9
      // 1b9: aload 6
      // 1bb: invokevirtual com/request/result/AssetData.getContentId ()Ljava/lang/String;
      // 1be: astore 9
      // 1c0: aload 9
      // 1c2: astore 6
      // 1c4: aload 9
      // 1c6: ifnonnull 1cd
      // 1c9: ldc ""
      // 1cb: astore 6
      // 1cd: aload 10
      // 1cf: aload 6
      // 1d1: invokevirtual com/module/bean/AudioInfoUtil.getSelectSubtitle (Ljava/lang/String;)Lcom/module/bean/RecordSubtitleInfoBean;
      // 1d4: astore 6
      // 1d6: bipush -1
      // 1d7: istore 4
      // 1d9: aload 6
      // 1db: ifnull 1e7
      // 1de: aload 6
      // 1e0: invokevirtual com/module/bean/RecordSubtitleInfoBean.getSubtitleIndex ()I
      // 1e3: istore 1
      // 1e4: goto 1e9
      // 1e7: bipush -1
      // 1e8: istore 1
      // 1e9: aload 7
      // 1eb: iload 1
      // 1ec: invokevirtual com/module/bean/Album.setSubIndex (I)V
      // 1ef: aload 2
      // 1f0: getfield ud/n1.A0 Lcom/request/result/AssetData;
      // 1f3: astore 6
      // 1f5: aload 6
      // 1f7: ifnull 20a
      // 1fa: aload 6
      // 1fc: invokevirtual com/request/result/AssetData.getContentId ()Ljava/lang/String;
      // 1ff: astore 9
      // 201: aload 9
      // 203: astore 6
      // 205: aload 9
      // 207: ifnonnull 20e
      // 20a: ldc ""
      // 20c: astore 6
      // 20e: aload 10
      // 210: aload 6
      // 212: invokevirtual com/module/bean/AudioInfoUtil.getSubtitleSize (Ljava/lang/String;)Ljava/lang/Integer;
      // 215: astore 6
      // 217: aload 6
      // 219: ifnull 225
      // 21c: aload 6
      // 21e: invokevirtual java/lang/Integer.intValue ()I
      // 221: istore 1
      // 222: goto 227
      // 225: bipush -1
      // 226: istore 1
      // 227: aload 7
      // 229: iload 1
      // 22a: invokevirtual com/module/bean/Album.setSubSize (I)V
      // 22d: aload 2
      // 22e: getfield ud/n1.A0 Lcom/request/result/AssetData;
      // 231: astore 6
      // 233: aload 6
      // 235: ifnull 248
      // 238: aload 6
      // 23a: invokevirtual com/request/result/AssetData.getContentId ()Ljava/lang/String;
      // 23d: astore 9
      // 23f: aload 9
      // 241: astore 6
      // 243: aload 9
      // 245: ifnonnull 24c
      // 248: ldc ""
      // 24a: astore 6
      // 24c: aload 10
      // 24e: aload 6
      // 250: invokevirtual com/module/bean/AudioInfoUtil.getSubtitleColor (Ljava/lang/String;)Ljava/lang/Integer;
      // 253: astore 6
      // 255: iload 4
      // 257: istore 1
      // 258: aload 6
      // 25a: ifnull 263
      // 25d: aload 6
      // 25f: invokevirtual java/lang/Integer.intValue ()I
      // 262: istore 1
      // 263: aload 7
      // 265: iload 1
      // 266: invokevirtual com/module/bean/Album.setSubStyle (I)V
      // 269: aload 2
      // 26a: getfield ud/n1.A0 Lcom/request/result/AssetData;
      // 26d: astore 2
      // 26e: aload 2
      // 26f: ifnull 280
      // 272: aload 2
      // 273: invokevirtual com/request/result/AssetData.getContentId ()Ljava/lang/String;
      // 276: astore 6
      // 278: aload 6
      // 27a: astore 2
      // 27b: aload 6
      // 27d: ifnonnull 283
      // 280: ldc ""
      // 282: astore 2
      // 283: aload 10
      // 285: aload 2
      // 286: invokevirtual com/module/bean/AudioInfoUtil.getRealAudioMap (Ljava/lang/String;)Ljava/lang/String;
      // 289: astore 6
      // 28b: aload 6
      // 28d: astore 2
      // 28e: aload 6
      // 290: ifnonnull 296
      // 293: ldc ""
      // 295: astore 2
      // 296: aload 7
      // 298: aload 2
      // 299: invokevirtual com/module/bean/Album.setRealAudio (Ljava/lang/String;)V
      // 29c: ldc_w l2/g
      // 29f: bipush 0
      // 2a0: anewarray 1179
      // 2a3: invokestatic mc/i.e (Ljava/lang/Class;[Ljava/lang/Object;)Ljava/lang/Object;
      // 2a6: checkcast l2/g
      // 2a9: astore 2
      // 2aa: aload 2
      // 2ab: ifnull 2b6
      // 2ae: aload 2
      // 2af: aload 7
      // 2b1: invokeinterface l2/g.e (Lcom/module/bean/Album;)V 2
      // 2b6: ldc_w l2/g
      // 2b9: bipush 0
      // 2ba: anewarray 1179
      // 2bd: invokestatic mc/i.e (Ljava/lang/Class;[Ljava/lang/Object;)Ljava/lang/Object;
      // 2c0: checkcast l2/g
      // 2c3: astore 7
      // 2c5: aload 7
      // 2c7: ifnull 2eb
      // 2ca: aload 3
      // 2cb: ifnull 2dc
      // 2ce: aload 3
      // 2cf: invokevirtual com/request/result/SimpleProgramList.getContentId ()Ljava/lang/String;
      // 2d2: astore 6
      // 2d4: aload 6
      // 2d6: astore 2
      // 2d7: aload 6
      // 2d9: ifnonnull 2df
      // 2dc: ldc ""
      // 2de: astore 2
      // 2df: aload 7
      // 2e1: aload 2
      // 2e2: invokeinterface l2/g.c (Ljava/lang/String;)Lcom/module/bean/Link; 2
      // 2e7: astore 2
      // 2e8: goto 2ed
      // 2eb: aconst_null
      // 2ec: astore 2
      // 2ed: aload 2
      // 2ee: astore 6
      // 2f0: aload 2
      // 2f1: ifnonnull 319
      // 2f4: new com/module/bean/Link
      // 2f7: astore 6
      // 2f9: aload 6
      // 2fb: invokespecial com/module/bean/Link.<init> ()V
      // 2fe: aload 6
      // 300: aload 0
      // 301: invokevirtual com/request/result/AssetData.getContentId ()Ljava/lang/String;
      // 304: invokevirtual com/module/bean/Link.setProgramId (Ljava/lang/String;)V
      // 307: aload 8
      // 309: astore 0
      // 30a: aload 3
      // 30b: ifnull 313
      // 30e: aload 3
      // 30f: invokevirtual com/request/result/SimpleProgramList.getContentId ()Ljava/lang/String;
      // 312: astore 0
      // 313: aload 6
      // 315: aload 0
      // 316: invokevirtual com/module/bean/Link.setContentId (Ljava/lang/String;)V
      // 319: aload 6
      // 31b: aload 5
      // 31d: getfield ne/s.a I
      // 320: invokevirtual com/module/bean/Link.setRecordTime (I)V
      // 323: ldc_w l2/g
      // 326: bipush 0
      // 327: anewarray 1179
      // 32a: invokestatic mc/i.e (Ljava/lang/Class;[Ljava/lang/Object;)Ljava/lang/Object;
      // 32d: checkcast l2/g
      // 330: astore 0
      // 331: aload 0
      // 332: ifnull 33d
      // 335: aload 0
      // 336: aload 6
      // 338: invokeinterface l2/g.f (Lcom/module/bean/Link;)V 2
      // 33d: getstatic i2/a.a Li2/a;
      // 340: invokevirtual i2/a.a ()Li2/b;
      // 343: invokevirtual i2/b.y ()Z
      // 346: ifeq 4d7
      // 349: invokestatic k2/b.e ()Ljava/lang/String;
      // 34c: astore 0
      // 34d: aload 0
      // 34e: ldc_w "getEnglishAppName()"
      // 351: invokestatic ne/k.e (Ljava/lang/Object;Ljava/lang/String;)V
      // 354: aload 0
      // 355: ldc_w " "
      // 358: ldc ""
      // 35a: bipush 0
      // 35b: bipush 4
      // 35c: aconst_null
      // 35d: invokestatic ue/k.o (Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;
      // 360: astore 2
      // 361: getstatic java/util/Locale.US Ljava/util/Locale;
      // 364: astore 0
      // 365: aload 0
      // 366: ldc_w "US"
      // 369: invokestatic ne/k.e (Ljava/lang/Object;Ljava/lang/String;)V
      // 36c: aload 2
      // 36d: aload 0
      // 36e: invokevirtual java/lang/String.toLowerCase (Ljava/util/Locale;)Ljava/lang/String;
      // 371: astore 6
      // 373: aload 6
      // 375: ldc_w "this as java.lang.String).toLowerCase(locale)"
      // 378: invokestatic ne/k.e (Ljava/lang/Object;Ljava/lang/String;)V
      // 37b: new java/lang/StringBuilder
      // 37e: astore 0
      // 37f: aload 0
      // 380: invokespecial java/lang/StringBuilder.<init> ()V
      // 383: aload 0
      // 384: invokestatic android/os/Environment.getExternalStorageDirectory ()Ljava/io/File;
      // 387: invokevirtual java/io/File.getAbsolutePath ()Ljava/lang/String;
      // 38a: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 38d: pop
      // 38e: aload 0
      // 38f: ldc_w "/user_vod.db_"
      // 392: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 395: pop
      // 396: aload 0
      // 397: aload 6
      // 399: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 39c: pop
      // 39d: aload 0
      // 39e: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 3a1: astore 3
      // 3a2: getstatic y9/d.d Ly9/d$a;
      // 3a5: astore 5
      // 3a7: aload 5
      // 3a9: invokevirtual y9/d$a.a ()Landroid/content/Context;
      // 3ac: astore 7
      // 3ae: ldc_w l2/g
      // 3b1: bipush 0
      // 3b2: anewarray 1179
      // 3b5: invokestatic mc/i.e (Ljava/lang/Class;[Ljava/lang/Object;)Ljava/lang/Object;
      // 3b8: checkcast l2/g
      // 3bb: astore 0
      // 3bc: aload 0
      // 3bd: ifnull 3cd
      // 3c0: aload 0
      // 3c1: invokeinterface l2/g.a ()Ljava/lang/String; 1
      // 3c6: astore 2
      // 3c7: aload 2
      // 3c8: astore 0
      // 3c9: aload 2
      // 3ca: ifnonnull 3d0
      // 3cd: ldc ""
      // 3cf: astore 0
      // 3d0: aload 7
      // 3d2: aload 0
      // 3d3: invokevirtual android/content/Context.getDatabasePath (Ljava/lang/String;)Ljava/io/File;
      // 3d6: invokevirtual java/io/File.getPath ()Ljava/lang/String;
      // 3d9: astore 8
      // 3db: new java/lang/StringBuilder
      // 3de: astore 0
      // 3df: aload 0
      // 3e0: invokespecial java/lang/StringBuilder.<init> ()V
      // 3e3: aload 0
      // 3e4: invokestatic android/os/Environment.getExternalStorageDirectory ()Ljava/io/File;
      // 3e7: invokevirtual java/io/File.getAbsolutePath ()Ljava/lang/String;
      // 3ea: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 3ed: pop
      // 3ee: aload 0
      // 3ef: ldc_w "/user_vod.db-shm_"
      // 3f2: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 3f5: pop
      // 3f6: aload 0
      // 3f7: aload 6
      // 3f9: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 3fc: pop
      // 3fd: aload 0
      // 3fe: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 401: astore 0
      // 402: aload 5
      // 404: invokevirtual y9/d$a.a ()Landroid/content/Context;
      // 407: ldc_w "user_vod.db-shm"
      // 40a: invokevirtual android/content/Context.getDatabasePath (Ljava/lang/String;)Ljava/io/File;
      // 40d: invokevirtual java/io/File.getPath ()Ljava/lang/String;
      // 410: astore 7
      // 412: new java/lang/StringBuilder
      // 415: astore 2
      // 416: aload 2
      // 417: invokespecial java/lang/StringBuilder.<init> ()V
      // 41a: aload 2
      // 41b: invokestatic android/os/Environment.getExternalStorageDirectory ()Ljava/io/File;
      // 41e: invokevirtual java/io/File.getAbsolutePath ()Ljava/lang/String;
      // 421: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 424: pop
      // 425: aload 2
      // 426: ldc_w "/user_vod.db-wal_"
      // 429: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 42c: pop
      // 42d: aload 2
      // 42e: aload 6
      // 430: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 433: pop
      // 434: aload 2
      // 435: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 438: astore 2
      // 439: aload 5
      // 43b: invokevirtual y9/d$a.a ()Landroid/content/Context;
      // 43e: ldc_w "user_vod.db-wal"
      // 441: invokevirtual android/content/Context.getDatabasePath (Ljava/lang/String;)Ljava/io/File;
      // 444: invokevirtual java/io/File.getPath ()Ljava/lang/String;
      // 447: astore 5
      // 449: ldc_w l2/g
      // 44c: bipush 0
      // 44d: anewarray 1179
      // 450: invokestatic mc/i.e (Ljava/lang/Class;[Ljava/lang/Object;)Ljava/lang/Object;
      // 453: checkcast l2/g
      // 456: astore 6
      // 458: aload 6
      // 45a: ifnull 46f
      // 45d: aload 8
      // 45f: ldc_w "oldPath"
      // 462: invokestatic ne/k.e (Ljava/lang/Object;Ljava/lang/String;)V
      // 465: aload 6
      // 467: aload 8
      // 469: aload 3
      // 46a: invokeinterface l2/g.d (Ljava/lang/String;Ljava/lang/String;)V 3
      // 46f: new java/io/File
      // 472: astore 3
      // 473: aload 3
      // 474: aload 7
      // 476: invokespecial java/io/File.<init> (Ljava/lang/String;)V
      // 479: aload 3
      // 47a: invokevirtual java/io/File.exists ()Z
      // 47d: ifeq 4a3
      // 480: ldc_w l2/g
      // 483: bipush 0
      // 484: anewarray 1179
      // 487: invokestatic mc/i.e (Ljava/lang/Class;[Ljava/lang/Object;)Ljava/lang/Object;
      // 48a: checkcast l2/g
      // 48d: astore 3
      // 48e: aload 3
      // 48f: ifnull 4a3
      // 492: aload 7
      // 494: ldc_w "oldPath1"
      // 497: invokestatic ne/k.e (Ljava/lang/Object;Ljava/lang/String;)V
      // 49a: aload 3
      // 49b: aload 7
      // 49d: aload 0
      // 49e: invokeinterface l2/g.d (Ljava/lang/String;Ljava/lang/String;)V 3
      // 4a3: new java/io/File
      // 4a6: astore 0
      // 4a7: aload 0
      // 4a8: aload 5
      // 4aa: invokespecial java/io/File.<init> (Ljava/lang/String;)V
      // 4ad: aload 0
      // 4ae: invokevirtual java/io/File.exists ()Z
      // 4b1: ifeq 4d7
      // 4b4: ldc_w l2/g
      // 4b7: bipush 0
      // 4b8: anewarray 1179
      // 4bb: invokestatic mc/i.e (Ljava/lang/Class;[Ljava/lang/Object;)Ljava/lang/Object;
      // 4be: checkcast l2/g
      // 4c1: astore 0
      // 4c2: aload 0
      // 4c3: ifnull 4d7
      // 4c6: aload 5
      // 4c8: ldc_w "oldPath2"
      // 4cb: invokestatic ne/k.e (Ljava/lang/Object;Ljava/lang/String;)V
      // 4ce: aload 0
      // 4cf: aload 5
      // 4d1: aload 2
      // 4d2: invokeinterface l2/g.d (Ljava/lang/String;Ljava/lang/String;)V 3
      // 4d7: getstatic be/x.a Lbe/x;
      // 4da: astore 0
      // 4db: ldc ud/n1
      // 4dd: monitorexit
      // 4de: goto 4e7
      // 4e1: astore 0
      // 4e2: ldc ud/n1
      // 4e4: monitorexit
      // 4e5: aload 0
      // 4e6: athrow
      // 4e7: return
      // try (13 -> 19): 571 null
      // try (23 -> 30): 571 null
      // try (37 -> 49): 571 null
      // try (49 -> 72): 571 null
      // try (74 -> 78): 571 null
      // try (81 -> 91): 571 null
      // try (93 -> 96): 571 null
      // try (99 -> 120): 571 null
      // try (126 -> 134): 571 null
      // try (136 -> 139): 571 null
      // try (145 -> 149): 571 null
      // try (155 -> 162): 571 null
      // try (164 -> 167): 571 null
      // try (173 -> 177): 571 null
      // try (179 -> 182): 571 null
      // try (185 -> 191): 571 null
      // try (193 -> 196): 571 null
      // try (202 -> 206): 571 null
      // try (210 -> 213): 571 null
      // try (216 -> 222): 571 null
      // try (224 -> 227): 571 null
      // try (233 -> 237): 571 null
      // try (239 -> 242): 571 null
      // try (245 -> 251): 571 null
      // try (253 -> 256): 571 null
      // try (262 -> 266): 571 null
      // try (270 -> 273): 571 null
      // try (273 -> 279): 571 null
      // try (281 -> 284): 571 null
      // try (290 -> 294): 571 null
      // try (300 -> 309): 571 null
      // try (311 -> 314): 571 null
      // try (314 -> 320): 571 null
      // try (324 -> 327): 571 null
      // try (333 -> 337): 571 null
      // try (344 -> 352): 571 null
      // try (356 -> 359): 571 null
      // try (359 -> 362): 571 null
      // try (362 -> 372): 571 null
      // try (374 -> 377): 571 null
      // try (377 -> 437): 571 null
      // try (439 -> 442): 571 null
      // try (448 -> 511): 571 null
      // try (513 -> 520): 571 null
      // try (520 -> 534): 571 null
      // try (536 -> 543): 571 null
      // try (543 -> 557): 571 null
      // try (559 -> 566): 571 null
      // try (566 -> 568): 571 null
   }
}
