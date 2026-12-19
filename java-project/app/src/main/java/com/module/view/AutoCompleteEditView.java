package com.module.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.widget.EditText;

@SuppressLint("AppCompatCustomView")
public class AutoCompleteEditView extends EditText {
   private AutoCompleteEditView$a a;

   public AutoCompleteEditView(Context var1, AttributeSet var2) {
      super(var1, var2);
   }

   public boolean onKeyPreIme(int var1, KeyEvent var2) {
      AutoCompleteEditView$a var3 = this.a;
      return (var3 != null && var3.a(var1, var2)) || super.onKeyPreIme(var1, var2);
   }

   public void setOnKeyPreImeListener(AutoCompleteEditView$a var1) {
      this.a = var1;
   }
}
