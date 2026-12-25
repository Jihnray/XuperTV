package com.open.leanback.widget;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
class k extends d {
    private final d.a j = new d.a(0);

    int H() {
        int i = this.g;
        if (i >= 0) {
            return i + 1;
        }
        int i2 = this.i;
        if (i2 != -1) {
            return Math.min(i2, this.b.getCount() - 1);
        }
        return 0;
    }

    int I() {
        int i = this.f;
        if (i >= 0) {
            return i - 1;
        }
        int i2 = this.i;
        return i2 != -1 ? Math.min(i2, this.b.getCount() - 1) : this.b.getCount() - 1;
    }

    @Override // com.open.leanback.widget.d
    protected final boolean c(int i, boolean z) {
        int iC;
        if (this.b.getCount() == 0) {
            return false;
        }
        if (!z && d(i)) {
            return false;
        }
        int iH = H();
        boolean z2 = false;
        while (iH < this.b.getCount()) {
            int iE = this.b.e(iH, true, this.a, false);
            if (this.f < 0 || this.g < 0) {
                iC = this.c ? Integer.MAX_VALUE : Integer.MIN_VALUE;
                this.f = iH;
                this.g = iH;
            } else {
                if (this.c) {
                    int i2 = iH - 1;
                    iC = (this.b.c(i2) - this.b.b(i2)) - this.d;
                } else {
                    int i3 = iH - 1;
                    iC = this.b.c(i3) + this.b.b(i3) + this.d;
                }
                this.g = iH;
            }
            this.b.d(this.a[0], iH, iE, 0, iC);
            if (z || d(i)) {
                return true;
            }
            iH++;
            z2 = true;
        }
        return z2;
    }

    @Override // com.open.leanback.widget.d
    public void f(int i, int i2, RecyclerView.p.c cVar) {
        int I;
        int iC;
        if (!this.c ? i2 < 0 : i2 > 0) {
            if (p() == this.b.getCount() - 1) {
                return;
            }
            I = H();
            int iB = this.b.b(this.g) + this.d;
            int iC2 = this.b.c(this.g);
            if (this.c) {
                iB = -iB;
            }
            iC = iB + iC2;
        } else {
            if (m() == 0) {
                return;
            }
            I = I();
            iC = this.b.c(this.f) + (this.c ? this.d : -this.d);
        }
        cVar.a(I, Math.abs(iC - i));
    }

    @Override // com.open.leanback.widget.d
    protected final int i(boolean z, int i, int[] iArr) {
        if (iArr != null) {
            iArr[0] = 0;
            iArr[1] = i;
        }
        return this.c ? this.b.c(i) : this.b.c(i) + this.b.b(i);
    }

    @Override // com.open.leanback.widget.d
    protected final int k(boolean z, int i, int[] iArr) {
        if (iArr != null) {
            iArr[0] = 0;
            iArr[1] = i;
        }
        return this.c ? this.b.c(i) - this.b.b(i) : this.b.c(i);
    }

    @Override // com.open.leanback.widget.d
    public final l.d[] o(int i, int i2) {
        this.h[0].b();
        this.h[0].a(i);
        this.h[0].a(i2);
        return this.h;
    }

    @Override // com.open.leanback.widget.d
    public final d.a q(int i) {
        return this.j;
    }

    @Override // com.open.leanback.widget.d
    protected final boolean x(int i, boolean z) {
        int iC;
        if (this.b.getCount() == 0) {
            return false;
        }
        if (!z && e(i)) {
            return false;
        }
        int iA = this.b.a();
        boolean z2 = false;
        for (int I = I(); I >= iA; I--) {
            int iE = this.b.e(I, false, this.a, false);
            if (this.f < 0 || this.g < 0) {
                iC = this.c ? Integer.MIN_VALUE : Integer.MAX_VALUE;
                this.f = I;
                this.g = I;
            } else {
                iC = this.c ? this.b.c(I + 1) + this.d + iE : (this.b.c(I + 1) - this.d) - iE;
                this.f = I;
            }
            this.b.d(this.a[0], I, iE, 0, iC);
            z2 = true;
            if (z || e(i)) {
                break;
            }
        }
        return z2;
    }

    k() {
        C(1);
    }
}
