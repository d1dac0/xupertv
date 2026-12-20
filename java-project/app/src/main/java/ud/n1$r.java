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

final class n1$r extends ne.l implements me.l {
   final ne.u a;
   final ne.u b;
   final n1 c;
   final ArrayList d;
   final String e;

   n1$r(ne.u var1, ne.u var2, n1 var3, ArrayList var4, String var5) {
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
         label70: {
            Object var22 = this.b.a;
            if (var22 != null) {
               ne.k.c(var22);
               if (((TotalMovieListItem)var22).getMovieList() == null) {
                  ((MFInfoBar)this.c.ua(R$id.mInfoBar)).setStatus(9);
                  n1.Fb(this.c);
                  break label70;
               }
            }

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

         DefinitionBean var8 = (DefinitionBean)n1.Fa(this.c).get(n1.Pa(this.c));
         n1.Za(this.c, var8);
         SourceBean var10 = var8.getSelectSource();
         String var5 = ((Media)this.d.get(0)).getName();
         var1 = this.d;
         ArrayList var9 = new ArrayList();
         Iterator var11 = var1.iterator();

         while (true) {
            boolean var4 = var11.hasNext();
            CharSequence var7 = null;
            String var6 = "";
            if (!var4) {
               String var16 = var5;
               if (!var9.isEmpty()) {
                  var16 = ((Media)var9.get(0)).getName();
               }

               List var27 = n1.Fa(this.c);
               var5 = var16;
               if (var27 != null) {
                  Iterator var28 = var27.iterator();

                  while (true) {
                     var5 = var16;
                     if (!var28.hasNext()) {
                        break;
                     }

                     Iterator var32 = ((DefinitionBean)var28.next()).getSourceList().iterator();
                     int var23 = 0;
                     var5 = var16;

                     while (true) {
                        var16 = var5;
                        if (!var32.hasNext()) {
                           break;
                        }

                        SourceBean var17 = (SourceBean)var32.next();
                        if (var23 < 0) {
                           ce.j.j();
                        }

                        var17 = var17;
                        boolean var24;
                        if (var8.getSelectSourceIndex() == var23) {
                           var24 = true;
                        } else {
                           var24 = false;
                        }

                        if (var24) {
                           var5 = var17.getContentId();
                        }

                        var23++;
                     }
                  }
               }

               n1.ob(this.c, true);
               n1.ib(this.c, true);
               String var33 = n1.Qa(this.c);
               String var31 = RangerPlayTag.VOD.getValue();
               String var19 = this.e;
               if (var19 == null) {
                  var19 = "";
               }

               AssetData var34 = n1.Ha(this.c);
               Integer var29 = null;
               if (var34 != null) {
                  List var35 = var34.getSimpleProgramList();
                  var29 = null;
                  if (var35 != null) {
                     var29 = var35.size();
                  }
               }

               Program var20 = new Program(var33, var31, var19, String.valueOf(var29), n1.Ja(this.c), "user", this.d, var5, 0L);
               if (n1.za(this.c) != null) {
                  n1.xb(this.c, true);
                  n1.Bb(this.c, var20);
               } else {
                  var20.setStart(n1.Oa(this.c));
                  n1.Fd(this.c, var20, false, false, 6, null);
                  n1 var21 = this.c;
                  n1.Ya(var21, n1.Sa(var21), n1.Qa(this.c));
                  this.c.W3();
               }

               return;
            }

            Object var12 = var11.next();
            var7 = ((Media)var12).getLang();
            AudioInfoBean var13 = var10.getSelectAduio();
            String var15 = var6;
            if (var13 != null) {
               var15 = var13.getLanguage();
               if (var15 == null) {
                  var15 = var6;
               }
            }

            if (KtUtil.contains(var7, var15, false)) {
               var9.add(var12);
            }
         }
      }
   }

   public Object f(Object var1) {
      a((ArrayList)var1);
      return null;
   }
}
