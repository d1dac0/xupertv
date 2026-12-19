package com.widget.custom;

import android.content.Context;
import android.graphics.Rect;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.AbsListView;
import android.widget.AbsListView.OnScrollListener;

public class PageScrollGridView extends MemoryGridView implements OnScrollListener {
   private boolean dircert;
   private boolean isScroll;
   private int itemHeight;
   private OnScrollListener lister;
   private int scrollDuration = 350;

   public PageScrollGridView(Context var1) {
      super(var1);
      this.itemHeight = 0;
      this.dircert = true;
      this.isScroll = false;
      this.setOnScrollListener(this);
   }

   public PageScrollGridView(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.itemHeight = 0;
      this.dircert = true;
      this.isScroll = false;
      this.setOnScrollListener(this);
   }

   public PageScrollGridView(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.itemHeight = 0;
      this.dircert = true;
      this.isScroll = false;
      this.setOnScrollListener(this);
   }

   public boolean getIsScroll() {
      return this.isScroll;
   }

   protected int getScrollChildHeight() {
      if (this.itemHeight == 0) {
         this.itemHeight = this.getChildAt(0).getHeight() + this.getVerticalSpacing();
      }

      return this.itemHeight;
   }

   public boolean isInTouchMode() {
      if (VERSION.SDK_INT != 19) {
         return super.isInTouchMode();
      }

      boolean var1;
      if (this.hasFocus() && !super.isInTouchMode()) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   @Override
   public void onFocusChanged(boolean var1, int var2, Rect var3) {
      super.onFocusChanged(var1, var2, var3);
   }

   public boolean onKeyDown(int var1, KeyEvent var2) {
      if (this.isScroll) {
         return true;
      }

      switch (var2.getKeyCode()) {
         case 19:
            if (this.getSelectedItemPosition() >= this.getFirstVisiblePosition()
               && this.getSelectedItemPosition() < this.getFirstVisiblePosition() + this.getNumColumns()
               && this.getFirstVisiblePosition() != 0) {
               this.startScrollUp();
               return true;
            }
            break;
         case 20:
            if (this.getLastVisiblePosition() != this.getAdapter().getCount() - 1
               && this.getSelectedItemPosition() <= this.getLastVisiblePosition()
               && this.getSelectedItemPosition() >= this.getFirstVisiblePosition() + this.getNumColumns()) {
               this.startScrollDown();
               return true;
            }
            break;
         case 21:
            if (this.getSelectedItemPosition() % this.getNumColumns() == 0) {
               return false;
            }
      }

      return super.onKeyDown(var1, var2);
   }

   public void onScroll(AbsListView var1, int var2, int var3, int var4) {
      OnScrollListener var5 = this.lister;
      if (var5 != null) {
         var5.onScroll(var1, var2, var3, var4);
      }
   }

   public void onScrollStateChanged(AbsListView var1, int var2) {
      if (var2 == 0) {
         this.selection();
      }

      OnScrollListener var3 = this.lister;
      if (var3 != null) {
         var3.onScrollStateChanged(var1, var2);
      }
   }

   public boolean onTouchEvent(MotionEvent var1) {
      return super.onTouchEvent(var1);
   }

   protected void selection() {
      if (this.dircert) {
         int var2 = this.getNumColumns() + this.getSelectedItemPosition();
         int var1 = var2;
         if (var2 > this.getAdapter().getCount() - 1) {
            var1 = this.getAdapter().getCount() - 1;
         }

         if (var1 >= 0 && this.getSelectedItemPosition() != var1) {
            this.setSelection(var1);
         }
      } else {
         int var4 = this.getSelectedItemPosition() - this.getNumColumns();
         int var3 = var4;
         if (var4 < 0) {
            var3 = 0;
         }

         if (var3 >= 0 && this.getSelectedItemPosition() != var3) {
            this.setSelection(var3);
         }
      }

      this.isScroll = false;
   }

   public void setIsScroll(boolean var1) {
      this.isScroll = var1;
   }

   public void setScrollDuration(int var1) {
      this.scrollDuration = var1;
   }

   public void setScrollListener(OnScrollListener var1) {
      this.lister = var1;
   }

   public void smooth(int var1, int var2) {
      this.smoothScrollBy(var1, var2);
   }

   public void smoothScrollBy(int var1, int var2) {
      super.smoothScrollBy(var1, var2);
   }

   protected void startScrollDown() {
      this.isScroll = true;
      this.dircert = true;
      this.smooth(this.getScrollChildHeight(), this.scrollDuration);
   }

   protected void startScrollUp() {
      this.isScroll = true;
      this.dircert = false;
      this.smooth(-this.getScrollChildHeight(), this.scrollDuration);
   }
}
