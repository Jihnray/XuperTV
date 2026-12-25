package com.live.view.player;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.live.R$color;
import com.live.R$drawable;
import com.live.R$id;
import com.live.R$layout;
import com.module.view.net.NetSpeedTextView;
import fa.d;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class LivePlayerBufferView extends LinearLayout {
    private ObjectAnimator a;
    public Map<Integer, View> b;

    public View a(int i) {
        Map<Integer, View> map = this.b;
        View view = map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewFindViewById = findViewById(i);
        if (viewFindViewById == null) {
            return null;
        }
        map.put(Integer.valueOf(i), viewFindViewById);
        return viewFindViewById;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LivePlayerBufferView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        k.f(context, "context");
        this.b = new LinkedHashMap();
        setOrientation(1);
        setBackgroundResource(R$color.transparent);
        LayoutInflater.from(context).inflate(R$layout.layout_live_buffer, (ViewGroup) this, true);
    }

    private final void b() {
        d dVar = d.a;
        NetSpeedTextView netSpeedTextView = (NetSpeedTextView) a(R$id.mTextSpeed);
        k.e(netSpeedTextView, "mTextSpeed");
        dVar.e(netSpeedTextView);
    }

    private final void d() {
        d dVar = d.a;
        NetSpeedTextView netSpeedTextView = (NetSpeedTextView) a(R$id.mTextSpeed);
        k.e(netSpeedTextView, "mTextSpeed");
        dVar.n(netSpeedTextView);
    }

    public final void c() {
        ((NetSpeedTextView) a(R$id.mTextSpeed)).setVisibility(8);
    }

    public final void e() {
        ((NetSpeedTextView) a(R$id.mTextSpeed)).setVisibility(0);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        setVisibility(8);
        this.a = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = R$id.mImageView;
        ((ImageView) a(i)).setImageResource(R$drawable.ic_buffer_loading);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat((ImageView) a(i), "rotation", 0.0f, 360.0f);
        this.a = objectAnimatorOfFloat;
        if (objectAnimatorOfFloat != null) {
            objectAnimatorOfFloat.setDuration(1500L);
            objectAnimatorOfFloat.setRepeatCount(-1);
            objectAnimatorOfFloat.setRepeatMode(1);
            objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            objectAnimatorOfFloat.start();
        }
        b();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        ObjectAnimator objectAnimator;
        ObjectAnimator objectAnimator2;
        super.setVisibility(i);
        boolean z = true;
        if (i == 0) {
            ObjectAnimator objectAnimator3 = this.a;
            if (objectAnimator3 == null || objectAnimator3.isRunning()) {
                z = false;
            }
            if (z && (objectAnimator2 = this.a) != null) {
                objectAnimator2.start();
            }
            b();
            return;
        }
        ObjectAnimator objectAnimator4 = this.a;
        if (objectAnimator4 == null || !objectAnimator4.isRunning()) {
            z = false;
        }
        if (z && (objectAnimator = this.a) != null) {
            objectAnimator.cancel();
        }
        d();
    }
}
