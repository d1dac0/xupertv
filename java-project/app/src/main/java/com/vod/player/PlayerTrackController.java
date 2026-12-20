package com.vod.player;

import android.content.Context;
import android.text.TextUtils;
import android.widget.TextView;
import com.module.bean.Album;
import com.module.bean.AudioInfoBean;
import com.module.bean.AudioInfoUtil;
import com.module.bean.DefinitionBean;
import com.module.bean.RecordAudioInfoBean;
import com.module.bean.RecordSubtitleInfoBean;
import com.module.bean.SourceBean;
import com.request.bean.SubTitleItemData;
import com.request.result.AssetData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ud.KtUtil;

/**
 * Owns the VOD subtitle/audio track selection: default track matching, the
 * AudioInfoUtil-backed persisted choices, applying the selected audio track to
 * the player, and the subtitle overlay state.
 *
 * <p>State stays in the player fragment (ud.n1) and is reached through
 * {@link Host}, so the fragment keeps every field and method it exposes to the
 * binary classes while the selection logic lives here.
 */
public final class PlayerTrackController {
   private final Host host;

   public PlayerTrackController(Host host) {
      ne.k.f(host, "host");
      this.host = host;
   }

   /** The player fragment state and views required by the track selection. */
   public interface Host {
      Context context();

      Context requireContext();

      TextView subtitleTextView();

      ed.d videoView();

      bb.g subtitleRenderer();

      bc.l2 downloadHelper();

      DefinitionBean selectedDefinition();

      AssetData assetData();

      String contentId();

      List subtitleList();

      Album album();

      void setAlbum(Album album);

      int subtitleIndex();

      void setSubtitleIndex(int index);

      boolean subtitleEnabled();

      void setSubtitleEnabled(boolean enabled);

      String subtitleLanguage();

      void setSubtitleLanguage(String language);

      String realAudioLanguage();

      void setRealAudioLanguage(String language);

      void setSelectedAudioLanguage(String language);

      boolean isActivityUsable();

      void postSelectSubtitleItem(SubTitleItemData item);
   }

   /**
    * Moves the subtitle matching the saved language setting to the front and
    * hands the list to the subtitle download dialog.
    */
   public final void orderSubtitleList(List var1, String var2) {
      if (var1 != null && var1.size() > 0) {
         oa.n.f.a(0);
         String var7 = (String)xa.i1.b.d().f("key_setting_subtitle", i2.a.a.a().m());
         Iterator var8 = var1.iterator();

         SubTitleItemData var4;
         while (true) {
            boolean var3 = var8.hasNext();
            var4 = null;
            if (!var3) {
               break;
            }

            SubTitleItemData var5 = (SubTitleItemData)var8.next();
            String var6 = var5.getLanguage();
            String var9 = var6;
            if (var6 == null) {
               var9 = "";
            }

            if (KtUtil.contains(var7, var9, false)) {
               var4 = var5;
               break;
            }
         }

         if (var4 != null) {
            var1.remove(var4);
            var1.add(0, var4);
         }

         bc.l2 var10 = this.host.downloadHelper();
         Context var11 = this.host.requireContext();
         ne.k.e(var11, "requireContext()");
         var10.i(var11, var2, var1, be.t.a(Boolean.FALSE, ""));
      }
   }

   /**
    * Picks the audio track for a definition: the persisted real-audio choice
    * first, then the language setting, and records the result.
    */
   public final void selectAudioTrack(String var1, DefinitionBean var2) {
      ne.k.f(var1, "audioTag");
      ne.k.f(var2, "definitionBean");
      SourceBean var8 = var2.getSelectSource();
      Album var6 = this.host.album();
      String var15;
      if (var6 != null) {
         var15 = var6.getRealAudio();
      } else {
         var15 = null;
      }

      this.host.setRealAudioLanguage(var15);
      if (var15 != null && rb.a.g(var15)) {
         AudioInfoUtil var16 = AudioInfoUtil.INSTANCE;
         String var9 = this.host.contentId();
         String var7 = this.host.realAudioLanguage();
         ne.k.c(var7);
         var16.putRealAudioMap(var9, var7);
      }

      label81: {
         String var17 = this.host.realAudioLanguage();
         int var4 = 0;
         int var3 = 0;
         if (var17 != null && rb.a.g(var17)) {
            String var18 = this.host.realAudioLanguage();
            ne.k.c(var18);
            if (KtUtil.contains(var1, var18, false)) {
               var4 = var8.getAudioInfoList().size();

               while (true) {
                  if (var3 >= var4) {
                     break label81;
                  }

                  if (ne.k.a(var8.getAudioInfoList().get(var3).getLanguage(), this.host.realAudioLanguage())) {
                     var2.getSelectSource().setSelectAudio(var3);
                     AudioInfoUtil.INSTANCE.putAduioRecord(this.host.contentId(), var2);
                     break label81;
                  }

                  var3++;
               }
            }
         }

         ArrayList var20 = new ArrayList();
         String var19 = (String)xa.i1.b.d().f("key_setting_play_audio", i2.a.a.a().m());
         var20.add(0, var19);
         if (var19.equals("pt")) {
            var20.add("por");
         } else if (var19.equals("es")) {
            var20.add("spa");
         } else if (var19.equals("en")) {
            var20.add("eng");
         }

         for (String var21 : (List<String>) var20) {
            ne.k.e(var21, "item");
            if (KtUtil.contains(var1, var21, false)) {
               var19 = var21;
            }
         }

         if (!TextUtils.isEmpty(var19)) {
            int var5 = var8.getAudioInfoList().size();

            for (int var13 = var4; var13 < var5; var13++) {
               if (ne.k.a(var8.getAudioInfoList().get(var13).getLanguage(), var19)) {
                  var2.getSelectSource().setSelectAudio(var13);
                  break;
               }
            }
         }
      }

      label50: {
         AudioInfoBean var10 = var2.getSelectSource().getSelectAduio();
         if (var10 != null) {
            String var12 = var10.getLanguage();
            var1 = var12;
            if (var12 != null) {
               break label50;
            }
         }

         var1 = "";
      }

      this.host.setSelectedAudioLanguage(var1);
   }

   /**
    * Resolves the default subtitle track from the persisted record, the album
    * or the saved language, and stores the resulting selection.
    */
   public final void selectSubtitleTrack(List var1) {
      String var19;
      ne.k.f(var1, "list");
      ArrayList var10 = new ArrayList();
      ArrayList var9 = new ArrayList();
      AudioInfoUtil var11 = AudioInfoUtil.INSTANCE;
      Boolean var8 = var11.getSelectSwitch(this.host.contentId());
      String var6 = null;
      Album var7 = null;
      Boolean var5 = var8;
      if (var8 == null) {
         Album var16 = this.host.album();
         String var17;
         if (var16 != null) {
            var17 = var16.getSubLanguageSwitch();
         } else {
            var17 = null;
         }

         if (var17 != null && !ne.k.a(var17, "null") && rb.a.g(var17)) {
            var5 = var17.equals("true");
            var11.putSubtitleSwitch(this.host.contentId(), var5);
         } else {
            var5 = (Boolean)xa.i1.b.d().f("key_setting_subtitle_switch", var11.getSUBTITLE_SWITCH());
         }
      }

      label105: {
         this.host.setSubtitleEnabled(var5);
         AssetData var18 = this.host.assetData();
         if (var18 != null) {
            String var26 = var18.getContentId();
            var19 = var26;
            if (var26 != null) {
               break label105;
            }
         }

         var19 = "";
      }

      RecordSubtitleInfoBean var27 = var11.getSelectSubtitle(var19);
      if (var27 != null && !TextUtils.isEmpty(var27.getSubTitleLanguage())) {
         this.host.setSubtitleIndex(var27.getSubtitleIndex());
         this.host.setSubtitleLanguage(var27.getSubTitleLanguage());
         if (var27.getSubtitleIndex() != -1) {
            SubTitleItemData var23 = (SubTitleItemData)ce.j.t(var1, var27.getSubtitleIndex());
            String var22 = null;
            if (var23 != null) {
               var22 = var23.getLanguage();
            }

            if (!ne.k.a(var22, var27.getSubTitleLanguage())) {
               int var15 = var1.size();

               for (int var14 = 0; var14 < var15; var14++) {
                  if (var27.getSubTitleLanguage().equals(((SubTitleItemData)var1.get(var14)).getLanguage())) {
                     if (var27.getSubtitleIndex() == var14) {
                        var10.add(var14);
                        this.host.setSubtitleIndex(var14);
                     }

                     var9.add(var14);
                  }
               }

               if (var10.isEmpty()) {
                  if (rb.a.h(var9)) {
                     Object var13 = var9.get(0);
                     ne.k.e(var13, "sameLanguage[0]");
                     this.host.setSubtitleIndex(((Number)var13).intValue());
                  } else {
                     this.host.setSubtitleIndex(0);
                  }
               }
            }
         }
      } else {
         Album var20 = this.host.album();
         String var21;
         if (var20 != null) {
            var21 = var20.getSubLanguage();
         } else {
            var21 = null;
         }

         var7 = this.host.album();
         int var2;
         if (var7 != null) {
            var2 = var7.getSubIndex();
         } else {
            var2 = 0;
         }

         if (var21 != null && !TextUtils.isEmpty(var21)) {
            this.host.setSubtitleIndex(var2);
            this.host.setSubtitleLanguage(var21);
            var11.putSelectSubtitle(this.host.contentId(), var2, var21);
            SubTitleItemData var25 = (SubTitleItemData)ce.j.t(var1, var2);
            if (var25 != null) {
               var6 = var25.getLanguage();
            }

            if (!ne.k.a(var6, var21)) {
               int var4 = var1.size();

               for (int var3 = 0; var3 < var4; var3++) {
                  if (var21.equals(((SubTitleItemData)var1.get(var3)).getLanguage())) {
                     if (var2 == var3) {
                        var10.add(var3);
                        this.host.setSubtitleIndex(var3);
                     }

                     var9.add(var3);
                  }
               }

               if (var10.isEmpty()) {
                  if (rb.a.h(var9)) {
                     Object var12 = var9.get(0);
                     ne.k.e(var12, "sameLanguage[0]");
                     this.host.setSubtitleIndex(((Number)var12).intValue());
                  } else {
                     this.host.setSubtitleIndex(0);
                  }
               }
            }
         } else {
            this.host.setSubtitleIndex(0);
         }
      }
   }

   /**
    * Restores the persisted audio record when it still matches the definition.
    *
    * @return true when the record was applied, false when the caller must fall
    *         back to the language-based selection
    */
   public final boolean applySavedAudioRecord(DefinitionBean var1) {
      AudioInfoUtil var4 = AudioInfoUtil.INSTANCE;
      RecordAudioInfoBean var3 = var4.getAduioRecord(this.host.contentId());
      if (var3 != null
         && var3.getSourceIndex() < var1.getSourceList().size()
         && var3.getAudioIndex() < var1.getSourceList().get(var3.getSourceIndex()).getAudioInfoList().size()
         && ne.k.a(var3.getAudio(), var1.getSourceList().get(var3.getSourceIndex()).getAudioInfoList().get(var3.getAudioIndex()).getLanguage())) {
         var1.setSelectSourceIndex(var3.getSourceIndex());
         var1.getSelectSource().setSelectAudio(var3.getAudioIndex());
         var4.putRealAudioMap(this.host.contentId(), var3.getAudio());
         return true;
      } else {
         return false;
      }
   }

   /** Selects the audio track of the current definition on the player. */
   public final uc.d applyAudioTrack(List var1) {
      ne.k.f(var1, "audioTrackList");
      DefinitionBean var4 = this.host.selectedDefinition();
      ed.d var3 = null;
      if (var4 != null && var1.isEmpty() ^ true) {
         AudioInfoBean var5 = var4.getSelectSource().getSelectAduio();
         String var6;
         if (var5 != null) {
            var6 = var5.getLanguage();
         } else {
            var6 = null;
         }

         if (rb.a.g(var6)) {
            int var2 = var4.getSelectSource().getSelectAudio();
            ed.d var7 = this.host.videoView();
            if (var7 == null) {
               ne.k.r("mVideoView");
            } else {
               var3 = var7;
            }

            ne.k.c(var6);
            return var3.p(var6, var2);
         }
      }

      return null;
   }

   /**
    * Prepares the subtitle/audio state for a freshly received subtitle list.
    *
    * @return true when the album is still missing and the caller must load it
    *         before {@link #selectSubtitleTrack(List)} can run
    */
   public final boolean prepareSubtitleTracks(List var1) {
      boolean var3 = true;
      if (var1 != null && var1.isEmpty() ^ true) {
         StringBuilder var4 = new StringBuilder();
         var4.append("mSubAndAudioAlbum:");
         var4.append(this.host.album());
         var4.append('；');
         if (this.host.album() != null) {
            var3 = false;
         }

         var4.append(var3);
         h2.b.b("selectSubtitle", var4.toString());
         if (this.host.album() == null) {
            h2.b.b("selectSubtitle", "mSubAndAudioAlbum ==null");
            return true;
         } else {
            this.selectSubtitleTrack(var1);
            return false;
         }
      } else {
         this.host.setSubtitleIndex(-1);
         this.host.setSubtitleEnabled(false);
         return false;
      }
   }

   /** Shows the subtitle text for the selected track or the translated audio hint. */
   public final void refreshSubtitleOverlay() {
      String var2;
      AudioInfoUtil var4;
      String var5;
      label26: {
         var4 = AudioInfoUtil.INSTANCE;
         AssetData var1 = this.host.assetData();
         var2 = "";
         if (var1 != null) {
            String var3 = var1.getContentId();
            var5 = var3;
            if (var3 != null) {
               break label26;
            }
         }

         var5 = "";
      }

      if (ne.k.a(var4.getSelectSwitch(var5), Boolean.TRUE)) {
         this.host.subtitleTextView().setVisibility(0);
         this.applySubtitleSelection();
      } else {
         xa.m1 var7 = xa.m1.a;
         DefinitionBean var8 = this.host.selectedDefinition();
         var5 = var2;
         if (var8 != null) {
            SourceBean var9 = var8.getSelectSource();
            var5 = var2;
            if (var9 != null) {
               AudioInfoBean var10 = var9.getSelectAduio();
               var5 = var2;
               if (var10 != null) {
                  var5 = var10.getTransLanguage();
                  if (var5 == null) {
                     var5 = var2;
                  }
               }
            }
         }

         var7.u(false, var5);
         this.host.subtitleTextView().setVisibility(8);
      }
   }

   /** Renders the currently selected subtitle item, if subtitles are enabled. */
   public final void applySubtitleSelection() {
      if (this.host.context() != null && this.host.isActivityUsable()) {
         this.host.subtitleTextView().setText("");
         this.host.subtitleRenderer().q();
         if (!this.host.subtitleEnabled()) {
            return;
         }

         List var3 = this.host.subtitleList();
         if (var3 != null) {
            SubTitleItemData var4 = (SubTitleItemData)ce.j.t(var3, this.host.subtitleIndex());
            if (var4 != null) {
               this.host.postSelectSubtitleItem(var4);
            }
         }
      }
   }
}
