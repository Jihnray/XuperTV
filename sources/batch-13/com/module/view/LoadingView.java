package com.module.view;

import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.module.R;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class LoadingView extends LinearLayout {
    private ImageView a;
    private ObjectAnimator b;

    public LoadingView(Context context) {
        this(context, null);
    }

    public LoadingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private ObjectAnimator a() {
        if (this.b == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.a, "rotation", 0.0f, 360.0f);
            this.b = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(1500L);
            this.b.setRepeatCount(-1);
            this.b.setRepeatMode(1);
            this.b.setInterpolator(new LinearInterpolator());
        }
        return this.b;
    }

    @SuppressLint({"NewApi"})
    public LoadingView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.b = null;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.T);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R.styleable.LoadingView_anim);
        typedArrayObtainStyledAttributes.recycle();
        ImageView imageView = (ImageView) LayoutInflater.from(context).inflate(R.layout.layout_loading, (ViewGroup) this, true).findViewById(R.id.loading_image);
        this.a = imageView;
        if (drawable != null) {
            imageView.setBackgroundDrawable(drawable);
        }
    }

    private void b() {
        ObjectAnimator objectAnimatorA = a();
        if (!objectAnimatorA.isRunning()) {
            objectAnimatorA.start();
        }
    }

    private void c() {
        ObjectAnimator objectAnimatorA = a();
        if (objectAnimatorA.isRunning()) {
            objectAnimatorA.cancel();
        }
        this.b = null;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        c();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 0) {
            b();
        } else {
            c();
        }
    }
}
