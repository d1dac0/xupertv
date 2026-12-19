package com.widget.custom;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.widget.GridView;
import android.widget.AdapterView.OnItemSelectedListener;

public class MemoryGridView extends GridView {
   private boolean isMemoryFocus = true;
   private int lastSelectPosition = -1;
   private View lastSelectView = null;

   public MemoryGridView(Context var1) {
      super(var1);
   }

   public MemoryGridView(Context var1, AttributeSet var2) {
      super(var1, var2);
   }

   public MemoryGridView(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
   }

   public int getLastSelectItemPosition() {
      return this.lastSelectPosition;
   }

   public View getLastSelectView() {
      return this.lastSelectView;
   }

   public void onFocusChanged(boolean var1, int var2, Rect var3) {
      this.lastSelectPosition = this.getSelectedItemPosition();
      this.lastSelectView = this.getSelectedView();
      super.onFocusChanged(var1, var2, var3);
      if (this.lastSelectView == null || this.lastSelectPosition == -1) {
         this.lastSelectPosition = this.getSelectedItemPosition();
         this.lastSelectView = this.getSelectedView();
      }

      if (this.isMemoryFocus && var1) {
         this.setSelection(this.lastSelectPosition);
         if (this.getOnItemSelectedListener() != null) {
            this.getOnItemSelectedListener().onItemSelected(this, this.lastSelectView, this.lastSelectPosition, this.getSelectedItemId());
         }
      }
   }

   public void setIsMemoryFocus(boolean var1) {
      this.isMemoryFocus = var1;
   }

   public void setLastSelectItemPosition(int var1) {
      if (var1 <= 0) {
         var1 = 0;
      }

      this.lastSelectPosition = var1;
   }

   public void setLastSelectView(View var1) {
      this.lastSelectView = var1;
   }

   public void setOnItemSelectedListener(OnItemSelectedListener var1) {
      super.setOnItemSelectedListener(var1);
   }
}
