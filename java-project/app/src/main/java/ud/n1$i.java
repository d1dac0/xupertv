package ud;

import com.module.bean.AudioInfoBean;
import com.module.bean.DefinitionBean;
import com.module.bean.SourceBean;
import com.module.view.MFInfoBar;
import com.request.result.AssetData;
import com.request.result.TotalMovieListItem;
import com.titan.ranger.bean.Media;
import com.titan.ranger.bean.Program;
import com.titans.entity.RangerPlayTag;
import com.vod.R$id;
import com.vod.R$string;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xa.p1;

final class n1$i extends ne.l implements me.l {
   final ne.u a;
   final ne.u b;
   final n1 c;
   final ArrayList d;
   final String e;

   n1$i(ne.u var1, ne.u var2, n1 var3, ArrayList var4, String var5) {
      super(1);
      this.a = var1;
      this.b = var2;
      this.c = var3;
      this.d = var4;
      this.e = var5;
   }

   public final void a(ArrayList var1) {
      ne.k.e(var1, "it");
      if (var1.isEmpty() ^ true) {
         ((ArrayList)this.a.a).addAll(var1);
      }

      if (((ArrayList)this.a.a).isEmpty()) {
         label83: {
            Object var26 = this.b.a;
            if (var26 != null) {
               ne.k.c(var26);
               if (((TotalMovieListItem)var26).getMovieList() == null) {
                  n1.ib(this.c, false);
                  ((MFInfoBar)this.c.ua(R$id.mInfoBar)).setStatus(9);
                  n1.Fb(this.c);
                  break label83;
               }
            }

            n1.ib(this.c, true);
            p1.h(this.c.J6(), this.c.k7(R$string.vod_play_no_source_available, xa.w.a.G()));
            ((MFInfoBar)this.c.ua(R$id.mInfoBar)).setStatus(-2);
         }

         n1.ob(this.c, false);
         n1.qb(this.c, true);
         n1.pb(this.c, true);
      } else {
         n1.qb(this.c, true);
         n1.pb(this.c, true);
         int var3 = n1.Fa(this.c).size();

         for (int var2 = 0; var2 < var3; var2++) {
            if (ne.k.a(((DefinitionBean)n1.Fa(this.c).get(var2)).getQuality(), n1.Va(this.c).getQualityValue())) {
               n1.tb(this.c, var2);
               break;
            }
         }

         DefinitionBean var9 = (DefinitionBean)n1.Fa(this.c).get(n1.Pa(this.c));
         n1.Za(this.c, var9);
         SourceBean var10 = var9.getSelectSource();
         String var6 = ((Media)this.d.get(0)).getName();
         ArrayList var5 = this.d;
         n1 var15 = this.c;
         ArrayList var11 = new ArrayList();

         for (Object var7 : var5) {
            if (ne.k.a(((Media)var7).getQuality(), n1.Va(var15).getQualityValue())) {
               var11.add(var7);
            }
         }

         var1 = this.d;
         var5 = new ArrayList();
         Iterator var12 = var1.iterator();

         while (true) {
            boolean var4 = var12.hasNext();
            Object var37 = null;
            String var8 = "";
            if (!var4) {
               if (!var11.isEmpty()) {
                  ArrayList var39 = new ArrayList();
                  Iterator var45 = var11.iterator();

                  while (true) {
                     var5 = var39;
                     if (!var45.hasNext()) {
                        break;
                     }

                     String var47;
                     Object var46;
                     String var19;
                     label105: {
                        var46 = var45.next();
                        var47 = ((Media)var46).getLang();
                        AudioInfoBean var18 = var10.getSelectAduio();
                        if (var18 != null) {
                           String var31 = var18.getLanguage();
                           var19 = var31;
                           if (var31 != null) {
                              break label105;
                           }
                        }

                        var19 = "";
                     }

                     if (KtUtil.contains(var47, var19, false)) {
                        var39.add(var46);
                     }
                  }
               }

               String var20 = var6;
               if (!var5.isEmpty()) {
                  var20 = ((Media)var5.get(0)).getName();
               }

               List var34 = n1.Fa(this.c);
               String var32 = var20;
               if (var34 != null) {
                  Iterator var35 = var34.iterator();

                  while (true) {
                     var32 = var20;
                     if (!var35.hasNext()) {
                        break;
                     }

                     Iterator var40 = ((DefinitionBean)var35.next()).getSourceList().iterator();
                     int var27 = 0;
                     String var33 = var20;

                     while (true) {
                        var20 = var33;
                        if (!var40.hasNext()) {
                           break;
                        }

                        SourceBean var21 = (SourceBean)var40.next();
                        if (var27 < 0) {
                           ce.j.j();
                        }

                        var21 = var21;
                        boolean var28;
                        if (var9.getSelectSourceIndex() == var27) {
                           var28 = true;
                        } else {
                           var28 = false;
                        }

                        if (var28) {
                           var33 = var21.getContentId();
                        }

                        var27++;
                     }
                  }
               }

               n1.ob(this.c, true);
               n1.ib(this.c, true);
               String var42 = n1.Qa(this.c);
               var8 = RangerPlayTag.VOD.getValue();
               String var23 = this.e;
               if (var23 == null) {
                  var23 = "";
               }

               AssetData var43 = n1.Ha(this.c);
               Integer var36 = (Integer)var37;
               if (var43 != null) {
                  List var44 = var43.getSimpleProgramList();
                  var36 = (Integer)var37;
                  if (var44 != null) {
                     var36 = var44.size();
                  }
               }

               Program var24 = new Program(var42, var8, var23, String.valueOf(var36), n1.Ja(this.c), "user", this.d, var32, 0L);
               if (n1.Ia(this.c)) {
                  n1.ab(this.c);
               }

               n1.wa(this.c, var24);
               n1 var25 = this.c;
               n1.Ya(var25, n1.Sa(var25), n1.Qa(this.c));
               this.c.W3();
               return;
            }

            var37 = var12.next();
            String var13 = ((Media)var37).getLang();
            AudioInfoBean var14 = var10.getSelectAduio();
            String var17 = var8;
            if (var14 != null) {
               var17 = var14.getLanguage();
               if (var17 == null) {
                  var17 = var8;
               }
            }

            if (KtUtil.contains(var13, var17, false)) {
               var5.add(var37);
            }
         }
      }
   }

   public Object f(Object var1) {
      a((ArrayList)var1);
      return null;
   }
}
