package com.widget.bridge;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import com.widget.view.MainUpView;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class BaseEffectBridgeWrapper extends BaseEffectBridge {
    private static final float DEFAULT_SCALE = 1.0f;
    private static final int DEFAULT_TRAN_DUR_ANIM = 250;
    private Context mContext;
    private Drawable mDrawableShadow;
    private Drawable mDrawableUpRect;
    private MainUpView mMainUpView;
    private RectF mUpPaddingRect = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
    private RectF mShadowPaddingRect = new RectF(0.0f, 0.0f, 0.0f, 0.0f);

    public class ScaleView {
        private int height;
        private View view;
        private int width;

        public ScaleView(View view) {
            this.view = view;
        }

        public int getHeight() {
            return this.view.getLayoutParams().height;
        }

        public int getWidth() {
            return this.view.getLayoutParams().width;
        }

        public void setHeight(int i) {
            this.height = i;
            this.view.getLayoutParams().height = i;
            this.view.requestLayout();
        }

        public void setWidth(int i) {
            this.width = i;
            this.view.getLayoutParams().width = i;
            this.view.requestLayout();
        }
    }

    public void flyWhiteBorder(View view, View view2, float f, float f2) {
        int iRint;
        int iRint2;
        int measuredWidth;
        int measuredHeight;
        int iAbs;
        int iAbs2;
        if (view != null) {
            iRint = (int) Math.rint(view.getMeasuredWidth() * f);
            iRint2 = (int) Math.rint(view.getMeasuredHeight() * f2);
            measuredWidth = view2.getMeasuredWidth();
            measuredHeight = view2.getMeasuredHeight();
            Rect rectFindLocationWithView = findLocationWithView(view2);
            Rect rectFindLocationWithView2 = findLocationWithView(view);
            int i = rectFindLocationWithView2.left - rectFindLocationWithView.left;
            int i2 = rectFindLocationWithView2.top - rectFindLocationWithView.top;
            iAbs2 = i - (Math.abs(view.getMeasuredWidth() - iRint) / 2);
            iAbs = i2 - (Math.abs(view.getMeasuredHeight() - iRint2) / 2);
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
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(new ScaleView(view2), "width", measuredWidth, iRint);
        ObjectAnimator objectAnimatorOfInt2 = ObjectAnimator.ofInt(new ScaleView(view2), "height", measuredHeight, iRint2);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfInt, objectAnimatorOfInt2);
        animatorSet.setInterpolator(new DecelerateInterpolator(DEFAULT_SCALE));
        animatorSet.setDuration(250L);
        animatorSet.start();
    }

    public int[] getViewLocationScreen(View view) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        return iArr;
    }

    @Override // com.widget.bridge.BaseEffectBridge
    public void setDrawShadowRectPadding(Rect rect) {
        this.mShadowPaddingRect.set(rect);
    }

    public void setDrawUpRectPadding(int i) {
        setDrawUpRectPadding(new Rect(i, i, i, i));
    }

    public void setFocusView(View view, View view2, float f) {
        setFocusView(view, f);
        setUnFocusView(view2);
    }

    public void setUnFocusView(View view) {
        setUnFocusView(view, DEFAULT_SCALE, DEFAULT_SCALE);
    }

    @Override // com.widget.bridge.BaseEffectBridge
    public RectF getDrawShadowRect() {
        return this.mShadowPaddingRect;
    }

    @Override // com.widget.bridge.BaseEffectBridge
    public RectF getDrawUpRect() {
        return this.mUpPaddingRect;
    }

    @Override // com.widget.bridge.BaseEffectBridge
    public MainUpView getMainUpView() {
        return this.mMainUpView;
    }

    @Override // com.widget.bridge.BaseEffectBridge
    public Drawable getShadowDrawable() {
        return this.mDrawableShadow;
    }

    @Override // com.widget.bridge.BaseEffectBridge
    public Drawable getUpRectDrawable() {
        return this.mDrawableUpRect;
    }

    @Override // com.widget.bridge.BaseEffectBridge
    public void onFocusView(View view, float f, float f2) {
        if (view != null) {
            view.animate().scaleX(f).scaleY(f2).setDuration(250L).start();
            runTranslateAnimation(view, f, f2);
        }
    }

    @Override // com.widget.bridge.BaseEffectBridge
    public void onOldFocusView(View view, float f, float f2) {
        if (view != null) {
            view.animate().scaleX(f).scaleY(f2).setDuration(250L).start();
        }
    }

    public void setDrawShadowPadding(int i) {
        setDrawShadowRectPadding(new Rect(i, i, i, i));
    }

    @Override // com.widget.bridge.BaseEffectBridge
    public void setDrawShadowRectPadding(RectF rectF) {
        this.mShadowPaddingRect.set(rectF);
    }

    @Override // com.widget.bridge.BaseEffectBridge
    public void setDrawUpRectPadding(Rect rect) {
        this.mUpPaddingRect.set(rect);
    }

    @Override // com.widget.bridge.BaseEffectBridge
    public void setMainUpView(MainUpView mainUpView) {
        this.mMainUpView = mainUpView;
    }

    @Override // com.widget.bridge.BaseEffectBridge
    public void setShadowDrawable(Drawable drawable) {
        this.mDrawableShadow = drawable;
    }

    @Override // com.widget.bridge.BaseEffectBridge
    public void setShadowResource(int i) {
        try {
            this.mDrawableShadow = this.mContext.getResources().getDrawable(i);
        } catch (Exception e) {
            this.mDrawableShadow = null;
            e.printStackTrace();
        }
    }

    public void setUnFocusView(View view, float f, float f2) {
        onOldFocusView(view, f, f2);
    }

    @Override // com.widget.bridge.BaseEffectBridge
    public void setUpRectDrawable(Drawable drawable) {
        this.mDrawableUpRect = drawable;
    }

    @Override // com.widget.bridge.BaseEffectBridge
    public void setUpRectResource(int i) {
        try {
            this.mDrawableUpRect = this.mContext.getResources().getDrawable(i);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Rect findLocationWithView(View view) {
        ViewGroup viewGroup = (ViewGroup) getMainUpView().getParent();
        Rect rect = new Rect();
        viewGroup.offsetDescendantRectToMyCoords(view, rect);
        return rect;
    }

    @Override // com.widget.bridge.BaseEffectBridge
    public boolean onDrawMainUpView(Canvas canvas) {
        canvas.save();
        onDrawShadow(canvas);
        onDrawUpRect(canvas);
        canvas.restore();
        return true;
    }

    public void onDrawShadow(Canvas canvas) {
        Drawable shadowDrawable = getShadowDrawable();
        if (shadowDrawable != null) {
            RectF drawShadowRect = getDrawShadowRect();
            int width = getMainUpView().getWidth();
            int height = getMainUpView().getHeight();
            Rect rect = new Rect();
            shadowDrawable.getPadding(rect);
            shadowDrawable.setBounds((-rect.left) - ((int) Math.rint(drawShadowRect.left)), (-rect.top) - ((int) Math.rint(drawShadowRect.top)), width + rect.right + ((int) Math.rint(drawShadowRect.right)), height + rect.bottom + ((int) Math.rint(drawShadowRect.bottom)));
            shadowDrawable.draw(canvas);
        }
    }

    public void onDrawUpRect(Canvas canvas) {
        Drawable upRectDrawable = getUpRectDrawable();
        if (upRectDrawable != null) {
            RectF drawUpRect = getDrawUpRect();
            int width = getMainUpView().getWidth();
            int height = getMainUpView().getHeight();
            Rect rect = new Rect();
            upRectDrawable.getPadding(rect);
            upRectDrawable.setBounds((-rect.left) - ((int) Math.rint(drawUpRect.left)), (-rect.top) - ((int) Math.rint(drawUpRect.top)), width + rect.right + ((int) Math.rint(drawUpRect.right)), height + rect.bottom + ((int) Math.rint(drawUpRect.bottom)));
            upRectDrawable.draw(canvas);
        }
    }

    @Override // com.widget.bridge.BaseEffectBridge
    public void onInitBridge(MainUpView mainUpView) {
        this.mContext = mainUpView.getContext();
    }

    public void runTranslateAnimation(View view, float f, float f2) {
        try {
            flyWhiteBorder(view, getMainUpView(), f, f2);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.widget.bridge.BaseEffectBridge
    public void setDrawUpRectPadding(RectF rectF) {
        this.mUpPaddingRect.set(rectF);
    }

    public void setFocusView(View view, float f) {
        setFocusView(view, f, f);
    }

    public void setFocusView(View view, float f, float f2) {
        onFocusView(view, f, f2);
    }
}
