package com.vod.player;

import android.content.Context;
import android.view.View;
import com.module.bean.AudioInfoUtil;
import com.module.bean.RecordAudioInfoBean;
import com.module.diagnostics.PlaybackErrorReporter;
import com.module.view.MFInfoBar;
import com.request.bean.SubTitleFileList;
import com.request.bean.SubTitleItemData;
import com.request.bean.SubtitleDownloadErrorEvent;
import com.request.bean.SubtitleDownloadFinishEvent;
import com.request.result.AssetData;
import com.titan.ranger.bean.Program;
import com.titans.entity.RangerPlayTag;
import com.vod.R$string;
import com.zhy.autolayout.AutoFrameLayout;
import db.w0;
import ed.d;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import com.lzy.okgo.model.Progress;

/**
 * Owns the VOD player's download and settings handoff: the subtitle download
 * state, the download/upgrade dialog, the settings view wiring and the
 * PlaySettingView callbacks that start episode/subtitle/audio/quality work.
 *
 * <p>State and binary-visible members stay in the player fragment (ud.n1) and
 * are reached through {@link Host}, so every field, method and synthetic
 * accessor the binary classes use keeps working while the handoff logic lives
 * here.
 */
public final class PlayerDownloadController {
   private final Host host;

   public PlayerDownloadController(Host host) {
      ne.k.f(host, "host");
      this.host = host;
   }

   /** The player fragment state and operations required by the handoff. */
   public interface Host {
      Context context();

      Context requireContext();

      AssetData assetData();

      String contentId();

      String currentProgramId();

      List subtitleList();

      void setSubtitleIndex(int index);

      void applySubtitleSelection();

      void setDownloadProgress(Progress progress);

      Progress findDownloadProgress(String key);

      w0 downloadDialog();

      xa.x0.a upgradeKeyListener();

      d videoView();

      MFInfoBar infoBar();

      int currentEpisode();

      String seriesType();

      void refreshInfoBarPlayState();

      void refreshPlayMenu();

      void registerInfoBarListeners();

      void setSwitchInProgress(boolean inProgress);

      void openSubtitleAudioSettings();

      void showFeedbackDialog(String title);

      void switchEpisode(int index);

      void selectQuality(int index);

      void logDownloadError(String message);

      boolean hasDownloadedSources();

      void startUpgradeDownload(HashMap map, String programName);

      void clearSourceDefinitions();

      Disposable downloadPlaylistSubscription();

      void setDownloadPlaylistSubscription(Disposable disposable);

      Disposable subscribeDefinitionBuild(HashMap map, String programId, boolean fromDialog);
   }

   /** Checks whether the srt file for the selected subtitle failed to download. */
   public final boolean isSubtitleDownloadFailed(int index) {
      boolean var2 = rb.a.e(host.subtitleList());
      boolean var3 = false;
      if (var2) {
         return false;
      }

      List var4 = host.subtitleList();
      SubTitleItemData var7;
      if (var4 != null) {
         var7 = (SubTitleItemData)ce.j.t(var4, index);
      } else {
         var7 = null;
      }

      var2 = var3;
      if (var7 != null) {
         var4 = var7.getFile();
         var2 = var3;
         if (var4 != null) {
            Iterator var9 = var4.iterator();

            while (true) {
               var2 = var3;
               if (!var9.hasNext()) {
                  break;
               }

               SubTitleFileList var5 = (SubTitleFileList)var9.next();
               if (ne.k.a(var5.getFileType(), "srt")) {
                  var2 = var3;
                  if (var5.getDownloadFinished()) {
                     var2 = var3;
                     if (var5.getDownloadError()) {
                        var2 = true;
                     }
                  }
                  break;
               }
            }
         }
      }

      return var2;
   }

   /** Selects a subtitle, warning instead when its srt download failed. */
   public final boolean selectSubtitle(int index) {
      if (isSubtitleDownloadFailed(index)) {
         xa.l1 var3 = xa.l1.a;
         Context var4 = host.requireContext();
         ne.k.e(var4, "requireContext()");
         String var2 = var4.getString(R$string.vod_download_subtitle_fail);
         ne.k.e(var2, "requireContext().getString(R.string.vod_download_subtitle_fail)");
         var3.b(var4, var2, 1, 80);
         return false;
      } else {
         host.setSubtitleIndex(index);
         host.applySubtitleSelection();
         return true;
      }
   }

   /** EventBus hook for a failed subtitle download report. */
   public final void onSubtitleDownloadError(SubtitleDownloadErrorEvent event) {
      ne.k.f(event, "event");
      PlaybackErrorReporter.record("subtitle-download", -1, -1, event.getErrorMessage(), null);
      host.logDownloadError("Download subtitle error message:" + event.getErrorMessage());
      xa.m1.a.K(event.getProgramId(), event.getErrorMessage());
   }

   /** EventBus hook for a finished subtitle download. */
   public final void onSubtitleDownloadFinish(SubtitleDownloadFinishEvent event) {
      ne.k.f(event, "event");
      if (ne.k.a(host.currentProgramId(), event.getProgramId())) {
         host.applySubtitleSelection();
      }
   }

   /** Returns true when the episode/source is already downloaded and present. */
   public final boolean hasDownloadedEpisode(Program program, int sourceIndex) {
      host.setDownloadProgress(null);
      o3.g.a var5 = o3.g.h;
      if (var5.a().q()) {
         int var3 = sourceIndex;
         if (sourceIndex == -1) {
            RecordAudioInfoBean var4 = AudioInfoUtil.INSTANCE.getAduioRecord(host.contentId());
            if (var4 != null) {
               var3 = var4.getSourceIndex();
            } else {
               var3 = -1;
            }
         }

         String var7;
         if (program != null) {
            String var11 = program.getName();
            var7 = var11;
            if (var11 != null) {
               var7 = var11;
            } else {
               var7 = "";
            }
         } else {
            var7 = "";
         }

         String var8 = var7 + '_' + var3;
         Progress var12 = host.findDownloadProgress(var8);
         host.setDownloadProgress(var12);
         if (var12 != null && var12.status == 5) {
            if (new File(var5.a().l() + '/' + var12.filePath).exists()) {
               return true;
            }
         }
      }

      return false;
   }

   /** Shows the download/upgrade dialog and wires its key listener. */
   public final void showDownloadDialog() {
      w0 var3 = host.downloadDialog();
      if (var3 != null && var3.isShowing()) {
         var3.dismiss();
      }

      xa.x0 var5 = xa.x0.a;
      if (!var5.z()) {
         ArrayList var6 = new ArrayList();
         String var7 = cc.h0.a.l();
         AssetData var9 = host.assetData();
         String var10 = "";
         if (var9 != null && var9.getName() != null) {
            var10 = var9.getName();
         }

         var5.C(null, var6, false, var7, "EC11", "11", var10, "", ((cc.h0.a)null).c.b(), "", "");
         Context var11 = host.context();
         ne.k.c(var11);
         var5.F(var11);
         var5.E(host.upgradeKeyListener());
      }
   }

   /** Dismisses the download/upgrade dialog. */
   public final void dismissDownloadDialog() {
      w0 var3 = host.downloadDialog();
      if (var3 != null && var3.isShowing()) {
         var3.dismiss();
      }

      xa.x0.a.x(true);
   }

   /** Wires the info bar and the settings/play-menu listeners. */
   public final void bindSettings() {
      if (host.assetData() != null) {
         MFInfoBar var2 = host.infoBar();
         ne.k.e(var2, "mInfoBar");
         AssetData var3 = host.assetData();
         ne.k.c(var3);
         MFInfoBar.v0(var2, var3, host.currentEpisode(), host.seriesType(), false, 8, null);
         host.refreshInfoBarPlayState();
         host.refreshPlayMenu();
      }

      host.registerInfoBarListeners();
   }

   /** Toggles the settings panel the same way the info bar does. */
   public final void toggleSettings(View view) {
      MFInfoBar var1 = host.infoBar();
      if (var1.m0()) {
         var1.setSettingVisibility(false);
      } else if (var1.l0()) {
         var1.U();
      } else {
         var1.A0();
      }
   }

   /** Empty PlaySettingView/bd.a callback kept for binary compatibility. */
   public final void onSettingFunction() {
   }

   /** PlaySettingView callback: opens the subtitle/audio settings dialog. */
   public final void onSettingsAction(int type) {
      host.openSubtitleAudioSettings();
   }

   /** PlaySettingView callback: applies and persists the aspect ratio. */
   public final void onAspectRatioSelected(int ratio) {
      int var2 = xa.e1.a.c(ratio);
      host.videoView().setAspectRatio(var2);
      xa.i1.b.d().h("play_ratio", ratio);
   }

   /** PlaySettingView callback: switches the player/decoder. */
   public final void onPlayerSelected(int index) {
      vc.b var2;
      if (index == 0) {
         var2 = vc.b.c;
      } else {
         var2 = vc.b.b;
      }

      host.videoView().y(var2, (Integer)null, true);
      dd.b.a.l(RangerPlayTag.VOD.getValue(), "", var2);
      host.infoBar().setStatus(10);
      host.setSwitchInProgress(false);
   }

   /** PlaySettingView callback: selects a subtitle track. */
   public final void onSubtitleSelected(int index) {
      selectSubtitle(index);
   }

   /** PlaySettingView callback: opens the feedback dialog. */
   public final void onFeedbackSelected(int index) {
      if (index == 0) {
         String var2 = host.infoBar().getProgramTitle();
         if (rb.a.g(var2)) {
            host.showFeedbackDialog(var2);
         }
      }
   }

   /** PlaySettingView callback: switches the episode. */
   public final void onEpisodeSelected(int index) {
      if (host.currentEpisode() != index) {
         host.switchEpisode(index);
      }
   }

   /** PlaySettingView callback: selects a quality. */
   public final void onQualitySelected(int index) {
      host.selectQuality(index);
   }

   /**
    * Starts playback or the download/upgrade pipeline for a quality map,
    * depending on whether the media is already downloaded.
    */
   public final void startPlayOrDownload(HashMap map, String programId, boolean autoPlay) {
      if (!map.isEmpty()) {
         if (!host.hasDownloadedSources()) {
            host.startUpgradeDownload(map, programId);
         } else {
            host.clearSourceDefinitions();
            Disposable var23 = host.downloadPlaylistSubscription();
            if (var23 != null) {
               var23.dispose();
            }

            host.setDownloadPlaylistSubscription(host.subscribeDefinitionBuild(map, programId, false));
         }
      }
   }

   /** Same handoff as {@link #startPlayOrDownload}, entered from the download dialog. */
   public final void startPlayOrDownloadFromDialog(HashMap map, String programId) {
      if (!map.isEmpty()) {
         if (!host.hasDownloadedSources()) {
            host.startUpgradeDownload(map, programId);
         } else {
            host.clearSourceDefinitions();
            Disposable var8 = host.downloadPlaylistSubscription();
            if (var8 != null) {
               var8.dispose();
            }

            host.setDownloadPlaylistSubscription(host.subscribeDefinitionBuild(map, programId, true));
         }
      }
   }
}
