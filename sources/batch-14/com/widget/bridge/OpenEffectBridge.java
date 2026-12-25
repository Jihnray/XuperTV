package com.widget.bridge;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import com.widget.view.MainUpView;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class OpenEffectBridge extends BaseEffectBridgeWrapper {
    public static final int DEFAULT_TRAN_DUR_ANIM = 250;
    private AnimatorSet mCurrentAnimatorSet;
    private View mFocusView;
    private NewAnimatorListener mNewAnimatorListener;
    private int mTranDurAnimTime = DEFAULT_TRAN_DUR_ANIM;
    private boolean isInDraw = false;
    private boolean mIsHide = false;
    private boolean mIsHideAnimationProcess = false;
    private boolean mAnimEnabled = true;
    private boolean isDrawUpRect = true;

    public interface NewAnimatorListener {
        void onAnimationEnd(OpenEffectBridge openEffectBridge, View view, Animator animator);

        void onAnimationStart(OpenEffectBridge openEffectBridge, View view, Animator animator);
    }

    @Override // com.widget.bridge.BaseEffectBridgeWrapper
    public void flyWhiteBorder(final View view, View view2, float f, float f2) {
        float fAbs;
        int iRint;
        int iRint2;
        int measuredWidth;
        int measuredHeight;
        float fAbs2;
        if (view != null) {
            iRint = (int) Math.rint(view.getMeasuredWidth() * f);
            this.mFinalWidth = iRint;
            iRint2 = (int) Math.rint(view.getMeasuredHeight() * f2);
            this.mFinalHeight = iRint2;
            measuredWidth = view2.getMeasuredWidth();
            measuredHeight = view2.getMeasuredHeight();
            Rect rectFindLocationWithView = findLocationWithView(view2);
            Rect rectFindLocationWithView2 = findLocationWithView(view);
            int translationX = rectFindLocationWithView2.left - rectFindLocationWithView.left;
            int translationY = rectFindLocationWithView2.top - rectFindLocationWithView.top;
            if (view.getParent() != null) {
                View view3 = (View) view.getParent();
                translationX = (int) (translationX + view3.getTranslationX());
                translationY = (int) (translationY + view3.getTranslationY());
            }
            fAbs = translationX - (Math.abs(view.getMeasuredWidth() - iRint) / 2);
            fAbs2 = translationY - (Math.abs(view.getMeasuredHeight() - iRint2) / 2);
        } else {
            fAbs = 0.0f;
            iRint = 0;
            iRint2 = 0;
            measuredWidth = 0;
            measuredHeight = 0;
            fAbs2 = 0.0f;
        }
        AnimatorSet animatorSet = this.mCurrentAnimatorSet;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, "translationX", fAbs);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, "translationY", fAbs2);
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(new BaseEffectBridgeWrapper.ScaleView(view2), "width", measuredWidth, iRint);
        ObjectAnimator objectAnimatorOfInt2 = ObjectAnimator.ofInt(new BaseEffectBridgeWrapper.ScaleView(view2), "height", measuredHeight, iRint2);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfInt, objectAnimatorOfInt2);
        animatorSet2.setInterpolator(new DecelerateInterpolator(1.0f));
        animatorSet2.setDuration(getTranDurAnimTime());
        animatorSet2.addListener(new Animator.AnimatorListener() { // from class: com.widget.bridge.OpenEffectBridge.1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                if (OpenEffectBridge.this.isDrawUpRect) {
                    return;
                }
                OpenEffectBridge.this.isInDraw = false;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (!OpenEffectBridge.this.isDrawUpRect) {
                    OpenEffectBridge.this.isInDraw = true;
                }
                OpenEffectBridge.this.getMainUpView().setVisibility(OpenEffectBridge.this.mIsHide ? 4 : 0);
                if (OpenEffectBridge.this.mNewAnimatorListener != null) {
                    OpenEffectBridge.this.mNewAnimatorListener.onAnimationEnd(OpenEffectBridge.this, view, animator);
                }
                OpenEffectBridge.this.calibrationBorder();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
                if (OpenEffectBridge.this.isDrawUpRect) {
                    return;
                }
                OpenEffectBridge.this.isInDraw = false;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                if (!OpenEffectBridge.this.isDrawUpRect) {
                    OpenEffectBridge.this.isInDraw = false;
                }
                if (OpenEffectBridge.this.mIsHide) {
                    OpenEffectBridge.this.getMainUpView().setVisibility(4);
                }
                OpenEffectBridge openEffectBridge = OpenEffectBridge.this;
                if (openEffectBridge.isHideFirstBridge) {
                    openEffectBridge.isHideFirstBridge = false;
                    openEffectBridge.getMainUpView().setVisibility(8);
                }
                if (OpenEffectBridge.this.mIsHideAnimationProcess) {
                    OpenEffectBridge.this.getMainUpView().setVisibility(4);
                }
                if (OpenEffectBridge.this.mNewAnimatorListener != null) {
                    OpenEffectBridge.this.mNewAnimatorListener.onAnimationStart(OpenEffectBridge.this, view, animator);
                }
            }
        });
        animatorSet2.start();
        this.mCurrentAnimatorSet = animatorSet2;
    }

    public void clearAnimator() {
        this.mCurrentAnimatorSet.end();
    }

    public NewAnimatorListener getNewAnimatorListener() {
        return this.mNewAnimatorListener;
    }

    public int getTranDurAnimTime() {
        return this.mTranDurAnimTime;
    }

    public boolean isAnimEnabled() {
        return this.mAnimEnabled;
    }

    public boolean isVisibleWidget() {
        return this.mIsHide;
    }

    public void onDrawFocusView(Canvas canvas) {
        View view = this.mFocusView;
        canvas.save();
        canvas.scale(getMainUpView().getWidth() / view.getWidth(), getMainUpView().getHeight() / view.getHeight());
        view.draw(canvas);
        canvas.restore();
    }

    @Override // com.widget.bridge.BaseEffectBridgeWrapper, com.widget.bridge.BaseEffectBridge
    public void onFocusView(View view, float f, float f2) {
        this.mFocusView = view;
        if (this.mAnimEnabled && view != null) {
            view.animate().scaleX(f).scaleY(f2).setDuration(this.mTranDurAnimTime).start();
            runTranslateAnimation(view, f, f2);
        }
    }

    @Override // com.widget.bridge.BaseEffectBridgeWrapper, com.widget.bridge.BaseEffectBridge
    public void onOldFocusView(View view, float f, float f2) {
        if (this.mAnimEnabled && view != null) {
            view.animate().scaleX(f).scaleY(f2).setDuration(this.mTranDurAnimTime).start();
        }
    }

    public void setAnimEnabled(boolean z) {
        this.mAnimEnabled = z;
    }

    public void setDrawUpRectEnabled(boolean z) {
        this.isDrawUpRect = z;
        getMainUpView().invalidate();
    }

    public void setHideAnimationProcess(boolean z) {
        this.mIsHideAnimationProcess = z;
    }

    public void setOnAnimatorListener(NewAnimatorListener newAnimatorListener) {
        this.mNewAnimatorListener = newAnimatorListener;
    }

    public void setTranDurAnimTime(int i) {
        this.mTranDurAnimTime = i;
    }

    public void setVisibleWidget(boolean z) {
        this.mIsHide = z;
        getMainUpView().setVisibility(this.mIsHide ? 4 : 0);
    }

    @Override // com.widget.bridge.BaseEffectBridgeWrapper, com.widget.bridge.BaseEffectBridge
    public boolean onDrawMainUpView(Canvas canvas) {
        canvas.save();
        if (!this.isDrawUpRect) {
            onDrawShadow(canvas);
            onDrawUpRect(canvas);
        }
        if (this.mFocusView != null && !this.isDrawUpRect && this.isInDraw) {
            onDrawFocusView(canvas);
        }
        if (this.isDrawUpRect) {
            onDrawShadow(canvas);
            onDrawUpRect(canvas);
        }
        canvas.restore();
        return true;
    }

    @Override // com.widget.bridge.BaseEffectBridgeWrapper, com.widget.bridge.BaseEffectBridge
    public void onInitBridge(MainUpView mainUpView) {
        super.onInitBridge(mainUpView);
        mainUpView.setVisibility(4);
    }
}
