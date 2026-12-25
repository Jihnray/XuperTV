package com.module.previewseekbar;

import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.module.R;
import q.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class d implements e.a {
    private FrameLayout a;
    private View b;
    private View c;
    private ViewGroup d;
    private a e;
    private e f;
    private x9.b g;
    private int h;
    private boolean i;
    private boolean j;
    private boolean k;
    private boolean l;
    private boolean m;

    private FrameLayout f(ViewGroup viewGroup, int i) {
        if (i != -1 && viewGroup != null) {
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                View childAt = viewGroup.getChildAt(i2);
                if (childAt.getId() == i && (childAt instanceof FrameLayout)) {
                    return (FrameLayout) childAt;
                }
            }
        }
        return null;
    }

    @Override // com.module.previewseekbar.e.a
    public void a(e eVar, int i) {
        this.j = false;
    }

    @Override // com.module.previewseekbar.e.a
    public void b(e eVar, int i, int i2) {
        this.j = true;
    }

    @Override // com.module.previewseekbar.e.a
    public void c(e eVar, int i) {
        this.j = false;
    }

    private void h(FrameLayout frameLayout) {
        View view = new View(frameLayout.getContext());
        this.b = view;
        view.setBackgroundResource(R.drawable.previewseekbar_morph);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(0, 0);
        int dimensionPixelSize = frameLayout.getResources().getDimensionPixelSize(R.dimen.previewseekbar_indicator_width);
        layoutParams.width = dimensionPixelSize;
        layoutParams.height = dimensionPixelSize;
        this.d.addView(this.b, layoutParams);
        this.c = new View(frameLayout.getContext());
        frameLayout.addView(this.c, new FrameLayout.LayoutParams(-1, -1));
        n(this.h);
        frameLayout.requestLayout();
    }

    @Override // com.module.previewseekbar.e.a
    public void d(e eVar, int i, boolean z) {
        if (this.k && this.l) {
            this.e.f();
            if (!this.i && z) {
                p();
            }
            x9.b bVar = this.g;
            if (bVar != null) {
                if (this.m) {
                    bVar.c(i);
                } else {
                    bVar.a(i);
                }
            }
        }
        this.j = false;
    }

    public void e(FrameLayout frameLayout) {
        if (this.k) {
            return;
        }
        this.d = (ViewGroup) frameLayout.getParent();
        this.a = frameLayout;
        h(frameLayout);
        this.b.setVisibility(4);
        this.a.setVisibility(4);
        this.c.setVisibility(4);
        if (Build.VERSION.SDK_INT >= 21) {
            this.e = new c(this.d, this.f, this.b, this.a, this.c);
        } else {
            this.e = new b(this.d, this.f, this.b, this.a, this.c);
        }
        this.k = true;
    }

    public void g() {
        if (this.i) {
            this.e.e();
            this.i = false;
        }
    }

    public boolean i() {
        return this.k;
    }

    public boolean j() {
        return this.i;
    }

    public void k(ViewGroup viewGroup, int i) {
        if (this.k) {
            return;
        }
        this.d = viewGroup;
        FrameLayout frameLayoutF = f(viewGroup, i);
        if (frameLayoutF != null) {
            e(frameLayoutF);
        }
    }

    public void l(boolean z) {
        this.l = z;
    }

    public void m(boolean z) {
        this.m = z;
    }

    public void n(int i) {
        Drawable drawableP = k.p(this.b.getBackground());
        k.m(drawableP, i);
        this.b.setBackground(drawableP);
        this.c.setBackgroundColor(i);
    }

    public void o(x9.b bVar) {
        this.g = bVar;
    }

    public void p() {
        if (this.i || !this.k) {
            return;
        }
        this.e.g();
        this.i = true;
    }

    public d(e eVar, int i) {
        this.f = eVar;
        eVar.b(this);
        this.h = i;
    }
}
