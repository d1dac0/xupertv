package com.widget.custom;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.View.OnFocusChangeListener;
import android.widget.ListView;
import android.widget.AdapterView.OnItemSelectedListener;

public class OnItemSelectListView extends ListView implements OnFocusChangeListener {
   private OnItemSelectedListener mOnItemSelectedListener;

   public OnItemSelectListView(Context var1) {
      super(var1);
      this.setOnFocusChangeListener(this);
   }

   public OnItemSelectListView(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.setOnFocusChangeListener(this);
   }

   public OnItemSelectListView(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.setOnFocusChangeListener(this);
   }

   public void onFocusChange(View var1, boolean var2) {
      if (var2) {
         OnItemSelectedListener var3 = this.mOnItemSelectedListener;
         if (var3 != null) {
            var3.onItemSelected(this, this.getSelectedView(), this.getSelectedItemPosition(), this.getSelectedItemId());
         }
      }
   }

   public void setOnItemSelectedListener(OnItemSelectedListener var1) {
      this.mOnItemSelectedListener = var1;
      super.setOnItemSelectedListener(var1);
   }
}
