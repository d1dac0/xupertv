package com.open.leanback.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;

class NonOverlappingView extends View {
   public NonOverlappingView(Context var1, AttributeSet var2) {
      super(var1, var2, 0);
   }

   public boolean hasOverlappingRendering() {
      return false;
   }
}
