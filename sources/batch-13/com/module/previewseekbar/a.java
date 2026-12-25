package com.module.previewseekbar;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
abstract class a {
    View a;
    View b;
    FrameLayout c;
    e d;
    ViewGroup e;

    float d(int i) {
        return i / this.d.getMax();
    }

    public abstract void e();

    public abstract void f();

    public abstract void g();

    float a() {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.c.getLayoutParams();
        float fD = d(this.d.getProgress());
        float left = this.c.getLeft();
        float width = (this.e.getWidth() - marginLayoutParams.rightMargin) - this.c.getWidth();
        float fC = c() + this.d.getThumbOffset();
        float fB = ((((b() - this.d.getThumbOffset()) - fC) * fD) + fC) - (this.c.getWidth() / 2.0f);
        if (fB < left) {
            return left;
        }
        return fB > width ? width : fB;
    }

    float c() {
        return ((View) this.d).getX();
    }

    public a(ViewGroup viewGroup, e eVar, View view, FrameLayout frameLayout, View view2) {
        this.e = viewGroup;
        this.d = eVar;
        this.a = view;
        this.c = frameLayout;
        this.b = view2;
    }

    float b() {
        return c() + ((View) this.d).getWidth();
    }
}
