package com.module.view;

import ne.l;

final class MFInfoBar$j extends l implements me.a {
   final boolean a;
   final MFInfoBar b;

   MFInfoBar$j(boolean var1, MFInfoBar var2) {
      super(0);
      this.a = var1;
      this.b = var2;
   }

   public final void a() {
      if (this.a) {
         MFInfoBar.H(this.b);
      } else {
         MFInfoBar.I(this.b);
      }
   }
   @Override
   public final Object invoke() {
      this.a();
      return null;
   }
}
