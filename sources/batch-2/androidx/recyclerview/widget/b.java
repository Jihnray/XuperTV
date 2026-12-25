package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class b {
    final InterfaceC0008b a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final a f116b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final List<View> f117c = new ArrayList();

    static class a {
        long a = 0L;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        a f118b;

        private void c() {
            if (this.f118b == null) {
                this.f118b = new a();
            }
        }

        void a(int i) {
            if (i < 64) {
                this.a &= (1 << i) ^ (-1);
                return;
            }
            a aVar = this.f118b;
            if (aVar != null) {
                aVar.a(i - 64);
            }
        }

        int b(int i) {
            a aVar = this.f118b;
            if (aVar == null) {
                return i >= 64 ? Long.bitCount(this.a) : Long.bitCount(this.a & ((1 << i) - 1));
            }
            return i < 64 ? Long.bitCount(this.a & ((1 << i) - 1)) : aVar.b(i - 64) + Long.bitCount(this.a);
        }

        boolean d(int i) {
            if (i < 64) {
                return (this.a & (1 << i)) != 0;
            }
            c();
            return this.f118b.d(i - 64);
        }

        void e(int i, boolean z) {
            if (i >= 64) {
                c();
                this.f118b.e(i - 64, z);
                return;
            }
            long j = this.a;
            boolean z2 = (Long.MIN_VALUE & j) != 0;
            long j2 = (1 << i) - 1;
            this.a = ((j & (j2 ^ (-1))) << 1) | (j & j2);
            if (z) {
                h(i);
            } else {
                a(i);
            }
            if (z2 || this.f118b != null) {
                c();
                this.f118b.e(0, z2);
            }
        }

        boolean f(int i) {
            if (i >= 64) {
                c();
                return this.f118b.f(i - 64);
            }
            long j = 1 << i;
            long j2 = this.a;
            boolean z = (j2 & j) != 0;
            long j3 = j2 & (j ^ (-1));
            this.a = j3;
            long j4 = j - 1;
            this.a = (j3 & j4) | Long.rotateRight((j4 ^ (-1)) & j3, 1);
            a aVar = this.f118b;
            if (aVar != null) {
                if (aVar.d(0)) {
                    h(63);
                }
                this.f118b.f(0);
            }
            return z;
        }

        void g() {
            this.a = 0L;
            a aVar = this.f118b;
            if (aVar != null) {
                aVar.g();
            }
        }

        void h(int i) {
            if (i < 64) {
                this.a |= 1 << i;
            } else {
                c();
                this.f118b.h(i - 64);
            }
        }

        public String toString() {
            if (this.f118b == null) {
                return Long.toBinaryString(this.a);
            }
            return this.f118b.toString() + "xx" + Long.toBinaryString(this.a);
        }

        a() {
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.b$b, reason: collision with other inner class name */
    interface InterfaceC0008b {
        View a(int i);

        void b(View view);

        int c();

        void d();

        int e(View view);

        RecyclerView.f0 f(View view);

        void g(int i);

        void h(View view);

        void i(View view, int i);

        void j(int i);

        void k(View view, int i, ViewGroup.LayoutParams layoutParams);
    }

    private int h(int i) {
        if (i < 0) {
            return -1;
        }
        int iC = this.a.c();
        int i2 = i;
        while (i2 < iC) {
            int iB = i - (i2 - this.f116b.b(i2));
            if (iB == 0) {
                while (this.f116b.d(i2)) {
                    i2++;
                }
                return i2;
            }
            i2 += iB;
        }
        return -1;
    }

    void b(View view, boolean z) {
        a(view, -1, z);
    }

    private void l(View view) {
        this.f117c.add(view);
        this.a.b(view);
    }

    private boolean t(View view) {
        if (!this.f117c.remove(view)) {
            return false;
        }
        this.a.h(view);
        return true;
    }

    void a(View view, int i, boolean z) {
        int iC = i < 0 ? this.a.c() : h(i);
        this.f116b.e(iC, z);
        if (z) {
            l(view);
        }
        this.a.i(view, iC);
    }

    void c(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        int iC = i < 0 ? this.a.c() : h(i);
        this.f116b.e(iC, z);
        if (z) {
            l(view);
        }
        this.a.k(view, iC, layoutParams);
    }

    View e(int i) {
        int size = this.f117c.size();
        for (int i2 = 0; i2 < size; i2++) {
            View view = this.f117c.get(i2);
            RecyclerView.f0 f0VarF = this.a.f(view);
            if (f0VarF.getLayoutPosition() == i && !f0VarF.isInvalid() && !f0VarF.isRemoved()) {
                return view;
            }
        }
        return null;
    }

    int g() {
        return this.a.c() - this.f117c.size();
    }

    View i(int i) {
        return this.a.a(i);
    }

    int j() {
        return this.a.c();
    }

    void k(View view) {
        int iE = this.a.e(view);
        if (iE >= 0) {
            this.f116b.h(iE);
            l(view);
        } else {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    int m(View view) {
        int iE = this.a.e(view);
        if (iE == -1 || this.f116b.d(iE)) {
            return -1;
        }
        return iE - this.f116b.b(iE);
    }

    boolean n(View view) {
        return this.f117c.contains(view);
    }

    void o() {
        this.f116b.g();
        for (int size = this.f117c.size() - 1; size >= 0; size--) {
            this.a.h(this.f117c.get(size));
            this.f117c.remove(size);
        }
        this.a.d();
    }

    void p(View view) {
        int iE = this.a.e(view);
        if (iE < 0) {
            return;
        }
        if (this.f116b.f(iE)) {
            t(view);
        }
        this.a.j(iE);
    }

    boolean r(View view) {
        int iE = this.a.e(view);
        if (iE == -1) {
            t(view);
            return true;
        }
        if (!this.f116b.d(iE)) {
            return false;
        }
        this.f116b.f(iE);
        t(view);
        this.a.j(iE);
        return true;
    }

    void s(View view) {
        int iE = this.a.e(view);
        if (iE < 0) {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
        if (this.f116b.d(iE)) {
            this.f116b.a(iE);
            t(view);
        } else {
            throw new RuntimeException("trying to unhide a view that was not hidden" + view);
        }
    }

    public String toString() {
        return this.f116b.toString() + ", hidden list:" + this.f117c.size();
    }

    b(InterfaceC0008b interfaceC0008b) {
        this.a = interfaceC0008b;
    }

    void d(int i) {
        int iH = h(i);
        this.f116b.f(iH);
        this.a.g(iH);
    }

    View f(int i) {
        return this.a.a(h(i));
    }

    void q(int i) {
        int iH = h(i);
        View viewA = this.a.a(iH);
        if (viewA == null) {
            return;
        }
        if (this.f116b.f(iH)) {
            t(viewA);
        }
        this.a.j(iH);
    }
}
