package com.module.view;

import com.module.R$id;
import com.module.previewseekbar.e$a;

public final class MFInfoBar$i implements e$a {
   final MFInfoBar a;

   MFInfoBar$i(MFInfoBar var1) {
      this.a = var1;
   }

   @Override
   public void a(com.module.previewseekbar.e var1, int var2) {
   }

   @Override
   public void b(com.module.previewseekbar.e var1, int var2, int var3) {
      if (!this.a.x0()) {
         this.a.s0();
         if (var3 != 21 && var3 != 89) {
            MFInfoBar$c var5 = MFInfoBar.D(this.a);
            if (var5 != null) {
               var5.b();
            }
         } else {
            MFInfoBar$c var4 = MFInfoBar.D(this.a);
            if (var4 != null) {
               var4.a();
            }
         }
      }
   }

   @Override
   public void c(com.module.previewseekbar.e var1, int var2) {
      this.a.s0();
      MFInfoBar$c var3 = MFInfoBar.D(this.a);
      if (var3 != null) {
         var3.c(((ThumbnailSeekBar)this.a.z(R$id.mSeekBar)).getProgress());
      }

      ((ThumbnailSeekBar)this.a.z(R$id.mSeekBar)).requestFocus();
   }

   @Override
   public void d(com.module.previewseekbar.e var1, int var2, boolean var3) {
   }
}
