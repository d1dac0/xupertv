package ud;

import android.content.Context;
import com.module.bean.AudioInfoBean;
import com.module.bean.AudioInfoUtil;
import com.module.bean.DefinitionBean;
import com.module.bean.SourceBean;
import com.module.view.MFInfoBar;
import com.vod.R$id;
import com.vod.R$string;
import xa.p1;

public final class n1$y implements kd.c1 {
   final n1 a;

   n1$y(n1 var1) {
      this.a = var1;
   }

   @Override
   public void a(int var1, String var2) {
      ne.k.f(var2, "language");
      n1.vb(this.a, var1);
      n1.ub(this.a, var2);
      n1.nb(this.a, true);
      AudioInfoUtil var3 = AudioInfoUtil.INSTANCE;
      var3.putSubtitleSwitch(n1.Ga(this.a), true);
      var3.putSelectSubtitle(n1.Ga(this.a), var1, var2);
      n1 var5 = this.a;
      if (n1.xa(var5, n1.Ra(var5))) {
         xa.l1 var7 = xa.l1.a;
         Context var6 = this.a.J6();
         ne.k.c(var6);
         Context var4 = this.a.J6();
         ne.k.c(var4);
         String var8 = var4.getString(R$string.vod_download_subtitle_fail);
         ne.k.e(var8, "context!!.getString(R.st…d_download_subtitle_fail)");
         var7.b(var6, var8, 1, 80);
      } else {
         n1.Db(this.a);
      }
   }

   @Override
   public void b(boolean var1) {
      n1.nb(this.a, var1);
      AudioInfoUtil.INSTANCE.putSubtitleSwitch(n1.Ga(this.a), n1.Ea(this.a));
      this.a.od();
   }

   @Override
   public void c(int var1, AudioInfoBean var2) {
      DefinitionBean var6 = this.a.Wb();
      if (var6 != null) {
         int var3 = var6.getSelectSourceIndex();
         Object var5 = null;
         ed.d var4 = null;
         if (var3 == var1) {
            var2 = var6.getSelectSource().getSelectAduio();
            String var15;
            if (var2 != null) {
               var15 = var2.getLanguage();
            } else {
               var15 = null;
            }

            var1 = var6.getSelectSource().getSelectAudio();
            n1.kb(this.a, String.valueOf(var15));
            if (rb.a.g(var15)) {
               var4 = n1.Ua(this.a);
               if (var4 == null) {
                  ne.k.r("mVideoView");
                  var4 = (ed.d)var5;
               }

               ne.k.c(var15);
               var4.x(var15, var1);
            }
         } else {
            SourceBean var7;
            n1 var8;
            String var11;
            label37: {
               var6.setSelectSourceIndex(var1);
               var7 = var6.getSelectSource();
               var8 = this.a;
               var2 = var6.getSelectSource().getSelectAduio();
               if (var2 != null) {
                  var5 = var2.getLanguage();
                  var11 = (String)var5;
                  if (var5 != null) {
                     break label37;
                  }
               }

               var11 = "";
            }

            n1.kb(var8, var11);
            n1.Qc(this.a, false, 1, null);
            MFInfoBar var12 = (MFInfoBar)this.a.ua(R$id.mInfoBar);
            if (var12 != null) {
               var12.setStatus(1);
            }

            n1.Cb(this.a, true);
            ed.d var13 = n1.Ua(this.a);
            if (var13 == null) {
               ne.k.r("mVideoView");
               var13 = var4;
            }

            var13.setMedia(var7.getContentId());
         }

         AudioInfoUtil var16 = AudioInfoUtil.INSTANCE;
         var16.putRealAudioMap(n1.Ga(this.a), n1.Ba(this.a));
         var16.putAduioRecord(n1.Ga(this.a), var6);
         p1.f(this.a.J6(), this.a.j7(R$string.switching_audio_tip));
      }
   }

   @Override
   public void d(int var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("clickColor:");
      var2.append(var1);
      h2.b.b("selectSubtitle", var2.toString());
      n1.lb(this.a, var1);
      n1.nb(this.a, true);
      AudioInfoUtil var3 = AudioInfoUtil.INSTANCE;
      var3.putSubtitleColor(n1.Ga(this.a), n1.Ca(this.a));
      var3.putSubtitleSwitch(n1.Ga(this.a), true);
      this.a.gd();
   }

   @Override
   public void e(int var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("clickSize:");
      var2.append(var1);
      h2.b.b("selectSubtitle", var2.toString());
      n1.mb(this.a, var1);
      n1.nb(this.a, true);
      AudioInfoUtil var3 = AudioInfoUtil.INSTANCE;
      var3.putSubtitleSize(n1.Ga(this.a), n1.Da(this.a));
      var3.putSubtitleSwitch(n1.Ga(this.a), true);
      this.a.kd();
   }
}
