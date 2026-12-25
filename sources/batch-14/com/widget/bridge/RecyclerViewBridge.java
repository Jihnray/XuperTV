package com.widget.bridge;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.DecelerateInterpolator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class RecyclerViewBridge extends OpenEffectBridge {
    protected AnimatorSet mCurrentAnimatorSet;
    private boolean mFlayAnimEnabled = true;

    @Override // com.widget.bridge.OpenEffectBridge, com.widget.bridge.BaseEffectBridgeWrapper, com.widget.bridge.BaseEffectBridge
    public boolean onDrawMainUpView(Canvas canvas) {
        return false;
    }

    @Override // com.widget.bridge.OpenEffectBridge
    public void clearAnimator() {
        AnimatorSet animatorSet = this.mCurrentAnimatorSet;
        if (animatorSet != null) {
            animatorSet.end();
        }
    }

    public void setFlyAnimEnabled(boolean z) {
        this.mFlayAnimEnabled = z;
    }

    @Override // com.widget.bridge.OpenEffectBridge, com.widget.bridge.BaseEffectBridgeWrapper
    public void flyWhiteBorder(final View view, View view2, float f, float f2) {
        int iRint;
        int iRint2;
        int measuredWidth;
        int measuredHeight;
        int iAbs;
        int iAbs2;
        RectF drawUpRect = getDrawUpRect();
        if (view != null) {
            int measuredWidth2 = (int) (view.getMeasuredWidth() * f);
            int measuredHeight2 = (int) (view.getMeasuredHeight() * f2);
            measuredWidth = view2.getMeasuredWidth();
            measuredHeight = view2.getMeasuredHeight();
            Rect rectFindLocationWithView = findLocationWithView(view2);
            Rect rectFindLocationWithView2 = findLocationWithView(view);
            int iRint3 = (rectFindLocationWithView2.left - rectFindLocationWithView.left) - ((int) Math.rint(drawUpRect.left));
            int iRint4 = (rectFindLocationWithView2.top - rectFindLocationWithView.top) - ((int) Math.rint(drawUpRect.top));
            iAbs2 = iRint3 - (Math.abs(view.getMeasuredWidth() - measuredWidth2) / 2);
            iAbs = iRint4 - (Math.abs(view.getMeasuredHeight() - measuredHeight2) / 2);
            iRint = measuredWidth2 + ((int) Math.rint(drawUpRect.right)) + ((int) Math.rint(drawUpRect.left));
            this.mFinalWidth = iRint;
            iRint2 = measuredHeight2 + ((int) Math.rint(drawUpRect.bottom)) + ((int) Math.rint(drawUpRect.top));
            this.mFinalHeight = iRint2;
        } else {
            iRint = 0;
            iRint2 = 0;
            measuredWidth = 0;
            measuredHeight = 0;
            iAbs = 0;
            iAbs2 = 0;
        }
        AnimatorSet animatorSet = this.mCurrentAnimatorSet;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, "translationX", iAbs2);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, "translationY", iAbs);
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(new BaseEffectBridgeWrapper.ScaleView(view2), "width", measuredWidth, iRint);
        ObjectAnimator objectAnimatorOfInt2 = ObjectAnimator.ofInt(new BaseEffectBridgeWrapper.ScaleView(view2), "height", measuredHeight, iRint2);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfInt, objectAnimatorOfInt2);
        animatorSet2.setInterpolator(new DecelerateInterpolator(1.0f));
        if (this.mFlayAnimEnabled) {
            animatorSet2.setDuration(getTranDurAnimTime());
        } else {
            animatorSet2.setDuration(0L);
        }
        animatorSet2.addListener(new Animator.AnimatorListener() { // from class: com.widget.bridge.RecyclerViewBridge.1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                RecyclerViewBridge.this.getMainUpView().setVisibility(RecyclerViewBridge.this.isVisibleWidget() ? 8 : 0);
                if (RecyclerViewBridge.this.getNewAnimatorListener() != null) {
                    RecyclerViewBridge.this.getNewAnimatorListener().onAnimationEnd(RecyclerViewBridge.this, view, animator);
                }
                RecyclerViewBridge.this.calibrationBorder();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                if (RecyclerViewBridge.this.isVisibleWidget()) {
                    RecyclerViewBridge.this.getMainUpView().setVisibility(8);
                }
                RecyclerViewBridge recyclerViewBridge = RecyclerViewBridge.this;
                if (recyclerViewBridge.isHideFirstBridge) {
                    recyclerViewBridge.isHideFirstBridge = false;
                    recyclerViewBridge.getMainUpView().setVisibility(8);
                }
                if (RecyclerViewBridge.this.getNewAnimatorListener() != null) {
                    RecyclerViewBridge.this.getNewAnimatorListener().onAnimationStart(RecyclerViewBridge.this, view, animator);
                }
            }
        });
        animatorSet2.start();
        this.mCurrentAnimatorSet = animatorSet2;
    }

    @Override // com.widget.bridge.OpenEffectBridge, com.widget.bridge.BaseEffectBridgeWrapper, com.widget.bridge.BaseEffectBridge
    public void onFocusView(View view, float f, float f2) {
        if (isAnimEnabled() && view != null) {
            runTranslateAnimation(view, f, f2);
            view.animate().scaleX(f).scaleY(f2).setDuration(getTranDurAnimTime()).start();
        }
    }

    @Override // com.widget.bridge.OpenEffectBridge, com.widget.bridge.BaseEffectBridgeWrapper, com.widget.bridge.BaseEffectBridge
    public void onOldFocusView(View view, float f, float f2) {
        if (isAnimEnabled() && view != null) {
            view.animate().scaleX(f).scaleY(f2).setDuration(getTranDurAnimTime()).start();
        }
    }

    @Override // com.widget.bridge.BaseEffectBridgeWrapper, com.widget.bridge.BaseEffectBridge
    public void setUpRectDrawable(Drawable drawable) {
        getMainUpView().setBackgroundDrawable(drawable);
    }

    @Override // com.widget.bridge.BaseEffectBridgeWrapper, com.widget.bridge.BaseEffectBridge
    public void setUpRectResource(int i) {
        getMainUpView().setBackgroundResource(i);
    }
}
