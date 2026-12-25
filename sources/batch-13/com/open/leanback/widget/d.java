package com.open.leanback.widget;

import android.util.SparseIntArray;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
abstract class d {
    protected b b;
    protected boolean c;
    protected int d;
    protected int e;
    protected l.d[] h;
    Object[] a = new Object[1];
    protected int f = -1;
    protected int g = -1;
    protected int i = -1;

    public interface b {
        int a();

        int b(int i);

        int c(int i);

        void d(Object obj, int i, int i2, int i3, int i4);

        int e(int i, boolean z, Object[] objArr, boolean z2);

        int getCount();

        void removeItem(int i);
    }

    public static d g(int i) {
        if (i == 1) {
            return new k();
        }
        m mVar = new m();
        mVar.C(i);
        return mVar;
    }

    public void A() {
        this.g = -1;
        this.f = -1;
    }

    public final void b(int i) {
        c(i, false);
    }

    protected abstract boolean c(int i, boolean z);

    public void f(int i, int i2, RecyclerView.p.c cVar) {
    }

    protected abstract int i(boolean z, int i, int[] iArr);

    protected abstract int k(boolean z, int i, int[] iArr);

    public abstract l.d[] o(int i, int i2);

    public abstract a q(int i);

    public final void w(int i) {
        x(i, false);
    }

    protected abstract boolean x(int i, boolean z);

    public static class a {
        public int a;

        public a(int i) {
            this.a = i;
        }
    }

    private void B() {
        if (this.g < this.f) {
            A();
        }
    }

    void C(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException();
        }
        if (this.e == i) {
            return;
        }
        this.e = i;
        this.h = new l.d[i];
        for (int i2 = 0; i2 < this.e; i2++) {
            this.h[i2] = new l.d();
        }
    }

    public void D(b bVar) {
        this.b = bVar;
    }

    public final void E(boolean z) {
        this.c = z;
    }

    public final void F(int i) {
        this.d = i;
    }

    public void G(int i) {
        this.i = i;
    }

    public boolean a() {
        return c(this.c ? Integer.MAX_VALUE : Integer.MIN_VALUE, true);
    }

    protected final boolean d(int i) {
        if (this.g < 0) {
            return false;
        }
        if (this.c) {
            if (l(true, null) > i + this.d) {
                return false;
            }
        } else if (j(false, null) < i - this.d) {
            return false;
        }
        return true;
    }

    protected final boolean e(int i) {
        if (this.g < 0) {
            return false;
        }
        if (this.c) {
            if (j(false, null) < i - this.d) {
                return false;
            }
        } else if (l(true, null) > i + this.d) {
            return false;
        }
        return true;
    }

    public final int j(boolean z, int[] iArr) {
        return i(z, this.c ? this.f : this.g, iArr);
    }

    public final int l(boolean z, int[] iArr) {
        return k(z, this.c ? this.g : this.f, iArr);
    }

    public final int m() {
        return this.f;
    }

    public final int p() {
        return this.g;
    }

    public int r() {
        return this.e;
    }

    public void t(int i) {
        int i2;
        if (i >= 0 && (i2 = this.g) >= 0) {
            if (i2 >= i) {
                this.g = i - 1;
            }
            B();
            if (m() < 0) {
                G(i);
            }
        }
    }

    public boolean u() {
        return this.c;
    }

    public final boolean v() {
        return x(this.c ? Integer.MIN_VALUE : Integer.MAX_VALUE, true);
    }

    public void y(int i, int i2) {
        while (true) {
            int i3 = this.g;
            if (i3 >= this.f && i3 > i) {
                boolean z = false;
                if (this.c ? this.b.c(i3) <= i2 : this.b.c(i3) >= i2) {
                    z = true;
                }
                if (!z) {
                    break;
                }
                this.b.removeItem(this.g);
                this.g--;
            } else {
                break;
            }
        }
        B();
    }

    public void z(int i, int i2) {
        while (true) {
            int i3 = this.g;
            int i4 = this.f;
            if (i3 >= i4 && i4 < i) {
                int iB = this.b.b(i4);
                boolean z = false;
                if (this.c ? this.b.c(this.f) - iB >= i2 : this.b.c(this.f) + iB <= i2) {
                    z = true;
                }
                if (!z) {
                    break;
                }
                this.b.removeItem(this.f);
                this.f++;
            } else {
                break;
            }
        }
        B();
    }

    d() {
    }

    public void h(int[] iArr, int i, SparseIntArray sparseIntArray) {
        int iBinarySearch;
        int iBinarySearch2;
        int iC;
        int i2;
        int iC2;
        int i3;
        int iP = p();
        if (iP >= 0) {
            iBinarySearch = Arrays.binarySearch(iArr, 0, i, iP);
        } else {
            iBinarySearch = 0;
        }
        if (iBinarySearch < 0) {
            if (this.c) {
                iC2 = (this.b.c(iP) - this.b.b(iP)) - this.d;
            } else {
                iC2 = this.b.c(iP) + this.b.b(iP) + this.d;
            }
            int i4 = iC2;
            for (int i5 = (-iBinarySearch) - 1; i5 < i; i5++) {
                int i6 = iArr[i5];
                int i7 = sparseIntArray.get(i6);
                if (i7 < 0) {
                    i3 = 0;
                } else {
                    i3 = i7;
                }
                int iE = this.b.e(i6, true, this.a, true);
                this.b.d(this.a[0], i6, iE, i3, i4);
                if (this.c) {
                    i4 = (i4 - iE) - this.d;
                } else {
                    i4 = i4 + iE + this.d;
                }
            }
        }
        int iM = m();
        if (iM >= 0) {
            iBinarySearch2 = Arrays.binarySearch(iArr, 0, i, iM);
        } else {
            iBinarySearch2 = 0;
        }
        if (iBinarySearch2 < 0) {
            if (this.c) {
                iC = this.b.c(iM);
            } else {
                iC = this.b.c(iM);
            }
            for (int i8 = (-iBinarySearch2) - 2; i8 >= 0; i8--) {
                int i9 = iArr[i8];
                int i10 = sparseIntArray.get(i9);
                if (i10 < 0) {
                    i2 = 0;
                } else {
                    i2 = i10;
                }
                int iE2 = this.b.e(i9, false, this.a, true);
                if (this.c) {
                    iC = iC + this.d + iE2;
                } else {
                    iC = (iC - this.d) - iE2;
                }
                this.b.d(this.a[0], i9, iE2, i2, iC);
            }
        }
    }

    public final l.d[] n() {
        return o(m(), p());
    }

    public final int s(int i) {
        a aVarQ = q(i);
        if (aVarQ == null) {
            return -1;
        }
        return aVarQ.a;
    }
}
