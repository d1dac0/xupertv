package com.widget.custom;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.AdapterView.OnItemSelectedListener;
import com.widget.custom.adapter.BaseAdapterImpl;

public class MemoryListView extends ListView {
   private int forceToSelectPosition;
   private int ignoreDirection;
   private int selectPosition = -1;

   public MemoryListView(Context var1) {
      super(var1);
      this.forceToSelectPosition = -1;
      this.ignoreDirection = -1;
   }

   public MemoryListView(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.forceToSelectPosition = -1;
      this.ignoreDirection = -1;
   }

   public MemoryListView(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.forceToSelectPosition = -1;
      this.ignoreDirection = -1;
   }

   protected void onFocusChanged(boolean var1, int var2, Rect var3) {
      int var5 = this.getSelectedItemPosition();
      super.onFocusChanged(var1, var2, var3);
      if (this.getAdapter() instanceof BaseAdapterImpl) {
         View var8 = this.getSelectedView();
         int var4;
         if (var8 != null) {
            var4 = (int)var8.getY();
         } else {
            var4 = 0;
         }

         BaseAdapterImpl var9 = (BaseAdapterImpl)this.getAdapter();
         if (var1) {
            int var6 = this.selectPosition;
            if (var6 >= 0) {
               this.setSelectionFromTop(var6, 0);
               var9.setSecondPosition(-1);
               this.selectPosition = -1;
            } else {
               this.setSelectionFromTop(var5, var4);
               var9.setSecondPosition(-1);
            }

            var4 = this.forceToSelectPosition;
            if (var4 != -1 && this.ignoreDirection != var2) {
               if (var4 == var5) {
                  OnItemSelectedListener var10 = this.getOnItemSelectedListener();
                  var2 = this.forceToSelectPosition;
                  if (var10 != null) {
                     var10.onItemSelected(null, null, var2, var2);
                  }
               } else {
                  this.setSelectionTriggerItemSelect(var4);
               }
            }

            this.forceToSelectPosition = -1;
         } else {
            var9.setSecondPosition(var5);
         }
      }
   }

   public void setAdapter(ListAdapter var1) {
      super.setAdapter(var1);
   }

   public void setForceSelectWhenGetFocus(int var1, int var2) {
      this.forceToSelectPosition = var1;
      this.ignoreDirection = var2;
   }

   public void setSelection(int var1) {
      this.selectPosition = var1;
   }

   public void setSelectionTriggerItemSelect(int var1) {
      super.setSelection(var1);
   }
}
