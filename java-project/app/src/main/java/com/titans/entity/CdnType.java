package com.titans.entity;

import ne.k;

public final class CdnType {
   public static final String DIGITAL_TYPE_AWS = "4";
   public static final String DIGITAL_TYPE_ICDN = "1";
   public static final String DIGITAL_TYPE_PCDN = "5";
   public static final String DIGITAL_TYPE_PEERSTAR = "6";
   public static final String DIGITAL_TYPE_QINIU = "3";
   public static final String DIGITAL_TYPE_WANGSU = "2";
   public static final CdnType INSTANCE = new CdnType();
   public static final String TYPE_AWS = "aws";
   public static final String TYPE_ICDN = "icdn";
   public static final String TYPE_PCDN = "pcdn";
   public static final String TYPE_PEERSTAR = "peerstar";
   public static final String TYPE_QINIU = "qiniu";
   public static final String TYPE_WANGSU = "wangsu";

   private CdnType() {
   }

   public final String transform(String var1) {
      k.f(var1, "cdnDigital");
      switch (var1) {
         case "1":
            return "icdn";
         case "2":
            return "wangsu";
         case "3":
            return "qiniu";
         case "5":
            return "pcdn";
         case "6":
            return "peerstar";
         case "54":
            if (var1.equals("6")) {
               return "peerstar";
            }
      }

      return "aws";
   }

   public final String transformOnDetectNull(String var1) {
      k.f(var1, "cdnDigital");
      boolean var2;
      if (var1.length() == 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2 ? "lslb" : this.transform(var1);
   }
}
