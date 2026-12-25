package com.widget.customBridge;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewParent;
import android.view.animation.DecelerateInterpolator;
import com.widget.bridge.BaseEffectBridgeWrapper;
import com.widget.bridge.EffectNoDrawBridge;
import com.widget.custom.SmoothScrollLinearLayout;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class VerticalScrollBridge extends EffectNoDrawBridge {
    private AnimatorSet mAnimatorSet;
    private boolean mIsHideBorder = false;
    private boolean mIsHideAnimationProcess = false;
    private int duration = 300;

    public void recoverScaleAnimation(View view, float f, float f2) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "scaleX", f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "scaleY", f2);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        animatorSet.setDuration(this.duration);
        animatorSet.start();
    }

    @Override // com.widget.bridge.OpenEffectBridge
    public boolean isVisibleWidget() {
        return this.mIsHideBorder;
    }

    public void runScaleAnimation(View view, float f, float f2) {
        AnimatorSet animatorSet = this.mAnimatorSet;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "scaleX", 1.0f, f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "scaleY", 1.0f, f2);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        animatorSet2.setDuration(this.duration);
        animatorSet2.start();
        this.mAnimatorSet = animatorSet2;
    }

    @Override // com.widget.bridge.OpenEffectBridge
    public void setHideAnimationProcess(boolean z) {
        this.mIsHideAnimationProcess = z;
    }

    @Override // com.widget.bridge.OpenEffectBridge
    public void setVisibleWidget(boolean z) {
        this.mIsHideBorder = z;
        getMainUpView().setVisibility(this.mIsHideBorder ? 4 : 0);
    }

    @Override // com.widget.bridge.EffectNoDrawBridge, com.widget.bridge.OpenEffectBridge, com.widget.bridge.BaseEffectBridgeWrapper
    public void flyWhiteBorder(View view, View view2, float f, float f2) {
        int iRint;
        int iRint2;
        int measuredWidth;
        int measuredHeight;
        int iAbs;
        int iAbs2;
        int scrollMarginLeft;
        RectF drawUpRect = getDrawUpRect();
        AnimatorSet animatorSet = ((EffectNoDrawBridge) this).mCurrentAnimatorSet;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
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
            ViewParent parent = view.getParent();
            if (parent != null) {
                if (parent.getParent() instanceof SmoothScrollLinearLayout) {
                    iAbs -= ((SmoothScrollLinearLayout) parent.getParent()).getScrollDy();
                    scrollMarginLeft = ((SmoothScrollLinearLayout) parent.getParent()).getScrollMarginLeft();
                } else if (parent.getParent().getParent() instanceof SmoothScrollLinearLayout) {
                    iAbs -= ((SmoothScrollLinearLayout) parent.getParent().getParent()).getScrollDy();
                    scrollMarginLeft = ((SmoothScrollLinearLayout) parent.getParent().getParent()).getScrollMarginLeft();
                }
                iAbs2 += scrollMarginLeft;
            }
        } else {
            iRint = 0;
            iRint2 = 0;
            measuredWidth = 0;
            measuredHeight = 0;
            iAbs = 0;
            iAbs2 = 0;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, "translationX", iAbs2);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, "translationY", iAbs);
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(new BaseEffectBridgeWrapper.ScaleView(view2), "width", measuredWidth, iRint);
        ObjectAnimator objectAnimatorOfInt2 = ObjectAnimator.ofInt(new BaseEffectBridgeWrapper.ScaleView(view2), "height", measuredHeight, iRint2);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfInt, objectAnimatorOfInt2);
        animatorSet2.setInterpolator(new DecelerateInterpolator(1.0f));
        animatorSet2.setDuration(this.duration);
        animatorSet2.addListener(new Animator.AnimatorListener() { // from class: com.widget.customBridge.VerticalScrollBridge.1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                VerticalScrollBridge.this.getMainUpView().setVisibility(VerticalScrollBridge.this.isVisibleWidget() ? 8 : 0);
                VerticalScrollBridge.this.alignBorderEveryTime();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                if (VerticalScrollBridge.this.mIsHideAnimationProcess) {
                    VerticalScrollBridge.this.getMainUpView().setVisibility(8);
                }
            }
        });
        animatorSet2.start();
        ((EffectNoDrawBridge) this).mCurrentAnimatorSet = animatorSet2;
    }

    @Override // com.widget.bridge.EffectNoDrawBridge, com.widget.bridge.OpenEffectBridge, com.widget.bridge.BaseEffectBridgeWrapper, com.widget.bridge.BaseEffectBridge
    public void onFocusView(View view, float f, float f2) {
        if (isAnimEnabled() && view != null) {
            runTranslateAnimation(view, f, f2);
            runScaleAnimation(view, f, f2);
        }
    }

    @Override // com.widget.bridge.EffectNoDrawBridge, com.widget.bridge.OpenEffectBridge, com.widget.bridge.BaseEffectBridgeWrapper, com.widget.bridge.BaseEffectBridge
    public void onOldFocusView(View view, float f, float f2) {
        if (isAnimEnabled() && view != null) {
            recoverScaleAnimation(view, f, f2);
        }
    }
}
