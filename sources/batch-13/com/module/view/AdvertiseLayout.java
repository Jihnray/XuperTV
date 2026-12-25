package com.module.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.widget.FrameLayout;
import ca.m1;
import com.advertlib.bean.AdInfo;
import com.bumptech.glide.k;
import com.module.R;
import com.module.utils.glide.MyOkHttpGlideModule;
import o0.o;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class AdvertiseLayout extends FrameLayout {
    private String a;
    private int b;
    private String c;
    private int d;
    private int e;

    private void a(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.C0);
            this.a = typedArrayObtainStyledAttributes.getString(R.styleable.ad_type_view_ad_type);
            this.b = typedArrayObtainStyledAttributes.getResourceId(R.styleable.ad_type_view_defaultBgId, R.color.color_0b0b0b);
            typedArrayObtainStyledAttributes.recycle();
        }
        b(context);
    }

    private void d(String str) {
        if (str.endsWith(".gif")) {
            ((k) ((k) com.bumptech.glide.c.v(this).d().H0(m1.a.b(str, "key_poster")).d0(v2.c.a(getContext(), this.b))).j(v2.c.a(getContext(), this.b))).B0(new n9.d(this, -1));
            return;
        }
        k kVar = (k) ((k) com.bumptech.glide.c.v(this).m(m1.a.b(str, "key_poster")).d0(v2.c.a(getContext(), this.b))).j(v2.c.a(getContext(), this.b));
        if (MyOkHttpGlideModule.b.a()) {
            if (this.d == -1 || this.e == -1) {
                DisplayMetrics displayMetrics = getContext().getResources().getDisplayMetrics();
                this.d = displayMetrics.widthPixels / 2;
                this.e = displayMetrics.heightPixels / 2;
            }
            int i = this.d;
            if (i == -1) {
                i = 960;
            }
            int i2 = this.e;
            if (i2 == -1) {
                i2 = 540;
            }
            kVar = (k) kVar.b0(i, i2);
        }
        ((k) kVar.l(k1.b.b)).B0(new n9.a(this));
    }

    public void c() {
        if (TextUtils.isEmpty(this.c)) {
            com.bumptech.glide.c.v(this).e(this);
            String str = this.a;
            if (str == null) {
                setBackgroundDrawable(v2.c.a(getContext(), this.b));
                return;
            }
            AdInfo adInfoO = o.a.O(str, "picture");
            if (adInfoO == null || adInfoO.getUrl() == null) {
                setBackgroundDrawable(v2.c.a(getContext(), this.b));
            } else {
                d(adInfoO.getUrl());
            }
        }
    }

    public AdvertiseLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = -1;
        this.e = -1;
        a(context, attributeSet);
    }

    private void b(Context context) {
        c();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    public void setColumnUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            if (!TextUtils.isEmpty(this.c)) {
                this.c = str;
                c();
                return;
            }
            return;
        }
        this.c = str;
        d(str);
    }
}
