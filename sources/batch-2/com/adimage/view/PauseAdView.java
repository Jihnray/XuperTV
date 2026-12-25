package com.adimage.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.adimage.R$drawable;
import com.adimage.R$id;
import com.adimage.R$layout;
import com.zhy.autolayout.AutoFrameLayout;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.k;
import n0.c;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class PauseAdView extends AutoFrameLayout {
    private c a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Map<Integer, View> f390b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PauseAdView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        k.f(context, "context");
    }

    public View a(int i) {
        Map<Integer, View> map = this.f390b;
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
    public PauseAdView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        k.f(context, "context");
        this.f390b = new LinkedHashMap();
        LayoutInflater.from(context).inflate(R$layout.view_pause_ad, (ViewGroup) this, true);
        ((TraceAdImageView) a(R$id.mIvAd)).setImageResource(R$drawable.ic_ad_key_down);
    }

    public static /* synthetic */ void h(PauseAdView pauseAdView, Bitmap bitmap, ViewGroup.LayoutParams layoutParams, int i, Object obj) {
        if ((i & 2) != 0) {
            layoutParams = null;
        }
        pauseAdView.g(bitmap, layoutParams);
    }

    public final void c() {
        setId(R$id.mPauseAd);
    }

    public final void g(Bitmap bitmap, ViewGroup.LayoutParams layoutParams) {
        k.f(bitmap, "bitmap");
        ((TraceAdImageView) a(R$id.mIvKey0)).setVisibility(0);
        ((TextView) a(R$id.mTvKeyDesc)).setVisibility(0);
        ViewParent parent = getParent();
        if (parent != null) {
            ViewGroup viewGroup = (ViewGroup) parent;
            Context context = getContext();
            k.e(context, "context");
            c cVar = new c(context, null, 0, 6, null);
            this.a = cVar;
            cVar.setQrCode(bitmap);
            if (layoutParams != null) {
                viewGroup.addView(this.a, 1, layoutParams);
                return;
            }
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams2.addRule(8, getId());
            layoutParams2.addRule(0, getId());
            viewGroup.addView(this.a, 1, layoutParams2);
        }
    }

    public final ImageView getAdView() {
        TraceAdImageView traceAdImageView = (TraceAdImageView) a(R$id.mIvAd);
        k.e(traceAdImageView, "mIvAd");
        return traceAdImageView;
    }

    private final void i() {
        if (getParent() != null && this.a != null) {
            ViewParent parent = getParent();
            k.d(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) parent).removeView(this.a);
            this.a = null;
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i != 0) {
            i();
        }
    }

    public /* synthetic */ PauseAdView(Context context, AttributeSet attributeSet, int i, int i2, g gVar) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
