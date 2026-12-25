package zc;

import android.view.View;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class a {
    protected int a;
    protected int b;
    protected int c;

    protected abstract int b();

    protected boolean d(int i, int i2) {
        return (i & i2) != 0;
    }

    protected abstract boolean e();

    protected abstract void f(View view, int i);

    protected boolean c() {
        return d(this.b, b());
    }

    protected int g() {
        return bd.b.h(this.a);
    }

    protected int h() {
        return bd.b.k(this.a);
    }

    protected boolean i() {
        return (d(this.c, b()) || d(this.b, b())) ? false : true;
    }

    public String toString() {
        return "AutoAttr{pxVal=" + this.a + ", baseWidth=" + c() + ", defaultBaseWidth=" + e() + '}';
    }

    public a(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public void a(View view) {
        boolean z;
        int iG;
        if (view.getTag() != null && view.getTag().toString().equals("auto")) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            bd.d.a(" pxVal = " + this.a + " ," + getClass().getSimpleName());
        }
        if (i()) {
            if (e()) {
                iG = h();
            } else {
                iG = g();
            }
            if (z) {
                bd.d.a(" useDefault val= " + iG);
            }
        } else if (c()) {
            iG = h();
            if (z) {
                bd.d.a(" baseWidth val= " + iG);
            }
        } else {
            iG = g();
            if (z) {
                bd.d.a(" baseHeight val= " + iG);
            }
        }
        if (iG > 0) {
            iG = Math.max(iG, 1);
        }
        f(view, iG);
    }
}
