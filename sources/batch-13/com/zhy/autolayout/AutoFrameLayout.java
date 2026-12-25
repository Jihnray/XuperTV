package com.zhy.autolayout;

import android.annotation.TargetApi;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class AutoFrameLayout extends FrameLayout {
    private final bd.a mHelper;

    public static class a extends FrameLayout.LayoutParams implements bd.a.a {
        private com.zhy.autolayout.a a;

        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.a = bd.a.b(context, attributeSet);
        }

        public com.zhy.autolayout.a getAutoLayoutInfo() {
            return this.a;
        }

        public a(int i, int i2) {
            super(i, i2);
        }

        public a(int i, int i2, int i3) {
            super(i, i2, i3);
        }
    }

    public AutoFrameLayout(Context context) {
        super(context);
        this.mHelper = new bd.a(this);
    }

    public AutoFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mHelper = new bd.a(this);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public a generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        if (!isInEditMode()) {
            this.mHelper.a();
        }
        super.onMeasure(i, i2);
    }

    public AutoFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mHelper = new bd.a(this);
    }

    @TargetApi(21)
    public AutoFrameLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mHelper = new bd.a(this);
    }
}
