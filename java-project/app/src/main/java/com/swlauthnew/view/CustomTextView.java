package com.swlauthnew.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;

public class CustomTextView extends TextView {
   public CustomTextView(Context var1) {
      super(var1);
   }

   public CustomTextView(Context var1, AttributeSet var2) {
      super(var1, var2);
   }

   public CustomTextView(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
   }

   public boolean isFocused() {
      return true;
   }
}
