package com.vod.ui.activity;

import android.util.Log;
import androidx.annotation.Keep;
import com.module.diagnostics.DiagnosticsLog;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import mc.i;
import qc.b;

@Keep
public class VodCategoryActivity__TheRouter__Autowired {
   public static final String TAG = "Created by kymjs, and APT Version is 1.2.1.";
   public static final String THEROUTER_APT_VERSION = "1.2.1";

   /** Exception types already reported, so a broken injection is logged once. */
   private static final Set<String> LOGGED_TYPES = Collections.synchronizedSet(new HashSet<String>());

   private static void logOnce(Exception error, String field) {
      if (error == null) {
         return;
      }
      String type = error.getClass().getName();
      if (LOGGED_TYPES.add(type)) {
         DiagnosticsLog.append("TheRouter", "Failed to inject " + field + " (" + type + "): " + Log.getStackTraceString(error));
      }
   }

   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static void autowiredInject(Object var0) {
      if (var0 instanceof VodCategoryActivity) {
         VodCategoryActivity var1 = (VodCategoryActivity)var0;

         for (tc.a var2 : (java.util.List<tc.a>)i.h()) {
            label105: {
               Exception var3;
               label216: {
                   Boolean var26;
                  try {
                     b var25 = new b("boolean", "extra_restrict", 0, "", "com.vod.ui.activity.VodCategoryActivity", "isRestrict", false, "No desc.");
                     var26 = (Boolean)var2.a("boolean", var1, var25);
                  } catch (Exception var5) {
                     var3 = var5;
                     if (!i.o()) {
                        break label105;
                     }
                     break label216;
                  }

                  if (var26 == null) {
                     break label105;
                  }

                  try {
                     var1.j0 = var26;
                     break label105;
                  } catch (Exception var4) {
                     var3 = var4;
                     if (!i.o()) {
                        break label105;
                     }
                  }
               }

               var3.printStackTrace();
               logOnce(var3, "extra_restrict");
            }

            label118: {
               Exception var27;
               label217: {
                   Integer var29;
                  try {
                     b var28 = new b("int", "extra_category_index", 0, "", "com.vod.ui.activity.VodCategoryActivity", "mCategoryIndex", false, "No desc.");
                     var29 = (Integer)var2.a("int", var1, var28);
                  } catch (Exception var7) {
                     var27 = var7;
                     if (!i.o()) {
                        break label118;
                     }
                     break label217;
                  }

                  if (var29 == null) {
                     break label118;
                  }

                  try {
                     var1.m0 = var29;
                     break label118;
                  } catch (Exception var6) {
                     var27 = var6;
                     if (!i.o()) {
                        break label118;
                     }
                  }
               }

               var27.printStackTrace();
               logOnce(var27, "extra_category_index");
            }

            label131: {
               Exception var30;
               label218: {
                   Integer var32;
                  try {
                     b var31 = new b("int", "extra_column_id", 0, "", "com.vod.ui.activity.VodCategoryActivity", "mColumnId", false, "No desc.");
                     var32 = (Integer)var2.a("int", var1, var31);
                  } catch (Exception var9) {
                     var30 = var9;
                     if (!i.o()) {
                        break label131;
                     }
                     break label218;
                  }

                  if (var32 == null) {
                     break label131;
                  }

                  try {
                     var1.J = var32;
                     break label131;
                  } catch (Exception var8) {
                     var30 = var8;
                     if (!i.o()) {
                        break label131;
                     }
                  }
               }

               var30.printStackTrace();
               logOnce(var30, "extra_column_id");
            }

            label144: {
               Exception var33;
               label219: {
                   Integer var35;
                  try {
                     b var34 = new b("int", "extra_parent_column_id", 0, "", "com.vod.ui.activity.VodCategoryActivity", "mParentColumnId", false, "No desc.");
                     var35 = (Integer)var2.a("int", var1, var34);
                  } catch (Exception var11) {
                     var33 = var11;
                     if (!i.o()) {
                        break label144;
                     }
                     break label219;
                  }

                  if (var35 == null) {
                     break label144;
                  }

                  try {
                     var1.t0 = var35;
                     break label144;
                  } catch (Exception var10) {
                     var33 = var10;
                     if (!i.o()) {
                        break label144;
                     }
                  }
               }

               var33.printStackTrace();
               logOnce(var33, "extra_parent_column_id");
            }

            label157: {
               Exception var36;
               label220: {
                   String var38;
                  try {
                     b var37 = new b(
                        "java.lang.String",
                        "extra_category_selected_alias",
                        0,
                        "",
                        "com.vod.ui.activity.VodCategoryActivity",
                        "mCategorySelectedAlias",
                        false,
                        "No desc."
                     );
                     var38 = (String)var2.a("java.lang.String", var1, var37);
                  } catch (Exception var13) {
                     var36 = var13;
                     if (!i.o()) {
                        break label157;
                     }
                     break label220;
                  }

                  if (var38 == null) {
                     break label157;
                  }

                  try {
                     var1.q0 = var38;
                     break label157;
                  } catch (Exception var12) {
                     var36 = var12;
                     if (!i.o()) {
                        break label157;
                     }
                  }
               }

               var36.printStackTrace();
               logOnce(var36, "extra_category_selected_alias");
            }

            label170: {
               Exception var39;
               label221: {
                   String var41;
                  try {
                     b var40 = new b("java.lang.String", "extra_category_type", 0, "", "com.vod.ui.activity.VodCategoryActivity", "vodType", false, "No desc.");
                     var41 = (String)var2.a("java.lang.String", var1, var40);
                  } catch (Exception var15) {
                     var39 = var15;
                     if (!i.o()) {
                        break label170;
                     }
                     break label221;
                  }

                  if (var41 == null) {
                     break label170;
                  }

                  try {
                     var1.o0 = var41;
                     break label170;
                  } catch (Exception var14) {
                     var39 = var14;
                     if (!i.o()) {
                        break label170;
                     }
                  }
               }

               var39.printStackTrace();
               logOnce(var39, "extra_category_type");
            }

            label183: {
               Exception var42;
               label222: {
                   String var44;
                  try {
                     b var43 = new b(
                        "java.lang.String", "extra_column_code", 0, "", "com.vod.ui.activity.VodCategoryActivity", "mColumnCode", false, "No desc."
                     );
                     var44 = (String)var2.a("java.lang.String", var1, var43);
                  } catch (Exception var17) {
                     var42 = var17;
                     if (!i.o()) {
                        break label183;
                     }
                     break label222;
                  }

                  if (var44 == null) {
                     break label183;
                  }

                  try {
                     var1.K = var44;
                     break label183;
                  } catch (Exception var16) {
                     var42 = var16;
                     if (!i.o()) {
                        break label183;
                     }
                  }
               }

               var42.printStackTrace();
               logOnce(var42, "extra_column_code");
            }

            label196: {
               Exception var45;
               label223: {
                   String var47;
                  try {
                     b var46 = new b(
                        "java.lang.String", "extra_column_name", 0, "", "com.vod.ui.activity.VodCategoryActivity", "mColumnName", false, "No desc."
                     );
                     var47 = (String)var2.a("java.lang.String", var1, var46);
                  } catch (Exception var19) {
                     var45 = var19;
                     if (!i.o()) {
                        break label196;
                     }
                     break label223;
                  }

                  if (var47 == null) {
                     break label196;
                  }

                  try {
                     var1.L = var47;
                     break label196;
                  } catch (Exception var18) {
                     var45 = var18;
                     if (!i.o()) {
                        break label196;
                     }
                  }
               }

               var45.printStackTrace();
               logOnce(var45, "extra_column_name");
            }

            Exception var23;

            String var24;

            label224: {
               try {
                  b var48 = new b(
                     "java.lang.String", "extra_play_entrance", 0, "", "com.vod.ui.activity.VodCategoryActivity", "mPlayEntrance", false, "No desc."
                  );
                  var24 = (String)var2.a("java.lang.String", var1, var48);
               } catch (Exception var21) {
                  var23 = var21;
                  if (!i.o()) {
                     continue;
                  }
                  break label224;
               }

               if (var24 == null) {
                  continue;
               }

               try {
                  var1.n0 = var24;
                  continue;
               } catch (Exception var20) {
                  var23 = var20;
                  if (!i.o()) {
                     continue;
                  }
               }
            }

            var23.printStackTrace();
            logOnce(var23, "extra_play_entrance");
         }
      }
   }
}
