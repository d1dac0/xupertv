package com.widget.utils;

import android.app.Activity;
import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.ListView;

public class FocusUtils {
   public static boolean curFocusViewIsValid(View var0, View var1) {
      if (var1 == null) {
         return false;
      }

      Rect var2 = findLocationWithView((ViewGroup)var0.getParent(), var1);
      return var2.right + var1.getWidth() + 50 <= 1920 && var2.left >= 0;
   }

   public static Rect findLocationWithView(ViewGroup var0, View var1) {
      Rect var2 = new Rect();
      var0.offsetDescendantRectToMyCoords(var1, var2);
      return var2;
   }

   public static View getCurFocusView(Activity var0) {
      View var1 = var0.getCurrentFocus();
      View var2 = null;
      if (var1 == null) {
         return null;
      }

      if (var1 instanceof ListView) {
         var2 = ((ListView)var1).getSelectedView();
      }

      if (var1 instanceof GridView) {
         var2 = ((GridView)var1).getSelectedView();
      }

      if (var2 != null) {
         var1 = var2;
      }

      return var1;
   }

   public static View getCurFocusView(View var0) {
      View var1 = null;
      if (var0 == null) {
         return null;
      }

      if (var0 instanceof ListView) {
         var1 = ((ListView)var0).getSelectedView();
      }

      if (var0 instanceof GridView) {
         var1 = ((GridView)var0).getSelectedView();
      }

      if (var1 != null) {
         var0 = var1;
      }

      return var0;
   }

   public static boolean hasNextView(View var0, Activity var1, KeyEvent var2) {
      short var3;
      switch (var2.getKeyCode()) {
         case 19:
            var3 = 33;
            break;
         case 20:
            var3 = 130;
            break;
         case 21:
            var3 = 17;
            break;
         case 22:
            var3 = 66;
            break;
         default:
            return false;
      }

      var0 = getCurFocusView(var1);
      if (var0 == null) {
         return false;
      }

      var0 = var0.focusSearch(var3);
      return var0 != null && !(var0 instanceof Button) && !(var0 instanceof ImageView);
   }

   public static boolean nextFocusViewIsValid(View var0, Activity var1, KeyEvent var2) {
      short var3;
      switch (var2.getKeyCode()) {
         case 19:
            var3 = 33;
            break;
         case 20:
            var3 = 130;
            break;
         case 21:
            var3 = 17;
            break;
         case 22:
            var3 = 66;
            break;
         default:
            return false;
      }

      View var5 = getCurFocusView(var1);
      if (var5 == null) {
         return false;
      }

      View var6 = var5.focusSearch(var3);
      if (var6 == null) {
         return false;
      }

      Rect var4 = findLocationWithView((ViewGroup)var0.getParent(), var6);
      return var4.right + var6.getWidth() + 50 <= 1920 && var4.left >= 0;
   }
}
