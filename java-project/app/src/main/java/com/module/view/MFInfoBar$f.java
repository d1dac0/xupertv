package com.module.view;

import ne.k;
import ne.l;
import xa.i1;

final class MFInfoBar$f extends l implements me.l {
   public static final MFInfoBar$f a = new MFInfoBar$f();

   MFInfoBar$f() {
      super(1);
   }

   public final Boolean a(String var1) {
      k.f(var1, "it");
      long var3 = ((Number)i1.b.b().f(var1, 0L)).longValue();
      boolean var2;
      if (System.currentTimeMillis() - var3 >= 604800000L) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }
   @Override
   public final Object f(Object var1) {
      return this.a((String) var1);
   }
}
