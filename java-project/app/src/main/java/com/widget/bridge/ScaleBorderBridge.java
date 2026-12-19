package com.widget.bridge;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;

/**
 * Focus border that changes its size at most once per focus move and animates
 * only translation. OpenEffectBridge animates LayoutParams.width/height, which
 * forces a measure/layout pass on every animation frame; on low-end TV boxes
 * that is the main source of D-pad jank.
 *
 * EDITABLE class: it is compiled from source by the hybrid build.
 */
public final class ScaleBorderBridge extends OpenEffectBridge {

    @Override
    public void flyWhiteBorder(View focused, View border, float scaleX, float scaleY) {
        if (focused == null || border == null) {
            return;
        }
        int targetWidth = Math.round(focused.getMeasuredWidth() * scaleX);
        int targetHeight = Math.round(focused.getMeasuredHeight() * scaleY);
        if (targetWidth <= 0 || targetHeight <= 0) {
            return;
        }

        // A single layout pass per focus move, only when the size really
        // changes, instead of one per animation frame.
        if (border.getWidth() != targetWidth || border.getHeight() != targetHeight) {
            ViewGroup.LayoutParams params = border.getLayoutParams();
            if (params != null) {
                params.width = targetWidth;
                params.height = targetHeight;
                border.setLayoutParams(params);
            }
        }

        // Keep the fields used by calibrateBorder()/onDrawFocusView() in sync.
        this.mFinalWidth = targetWidth;
        this.mFinalHeight = targetHeight;
        Rect borderLocation = findLocationWithView(border);
        Rect focusedLocation = findLocationWithView(focused);
        border.animate().cancel();
        border.animate()
                .translationX(focusedLocation.left - borderLocation.left)
                .translationY(focusedLocation.top - borderLocation.top)
                .setDuration(getTranDurAnimTime())
                .setInterpolator(new DecelerateInterpolator(1.0F))
                .start();
    }

    @Override
    public void clearAnimator() {
        // OpenEffectBridge.clearAnimator() dereferences mCurrentAnimatorSet,
        // which is never created here, so it must not be called.
        View border = getMainUpView();
        if (border != null) {
            border.animate().cancel();
        }
    }
}
