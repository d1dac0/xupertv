package com.lzy.okgo.adapter;

import com.lzy.okgo.cache.CacheMode;

// $VF: synthetic class
class CacheCall$1 {
   static final int[] $SwitchMap$com$lzy$okgo$cache$CacheMode;

   static {
      int[] var0 = new int[CacheMode.values().length];
      $SwitchMap$com$lzy$okgo$cache$CacheMode = var0;

      try {
         var0[CacheMode.DEFAULT.ordinal()] = 1;
      } catch (NoSuchFieldError var5) {
      }

      try {
         $SwitchMap$com$lzy$okgo$cache$CacheMode[CacheMode.NO_CACHE.ordinal()] = 2;
      } catch (NoSuchFieldError var4) {
      }

      try {
         $SwitchMap$com$lzy$okgo$cache$CacheMode[CacheMode.IF_NONE_CACHE_REQUEST.ordinal()] = 3;
      } catch (NoSuchFieldError var3) {
      }

      try {
         $SwitchMap$com$lzy$okgo$cache$CacheMode[CacheMode.FIRST_CACHE_THEN_REQUEST.ordinal()] = 4;
      } catch (NoSuchFieldError var2) {
      }

      try {
         $SwitchMap$com$lzy$okgo$cache$CacheMode[CacheMode.REQUEST_FAILED_READ_CACHE.ordinal()] = 5;
      } catch (NoSuchFieldError var1) {
      }
   }
}
