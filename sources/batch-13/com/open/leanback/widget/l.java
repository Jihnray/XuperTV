package com.open.leanback.widget;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
abstract class l extends d {
    protected l.c<a> j = new l.c<>(64);
    protected int k = -1;
    protected Object l;
    protected int m;

    protected final boolean H(int i, boolean z) {
        int i2;
        int iC;
        int i3;
        if (this.j.h() == 0) {
            return false;
        }
        int count = this.b.getCount();
        int i4 = this.g;
        if (i4 >= 0) {
            i2 = i4 + 1;
            iC = this.b.c(i4);
        } else {
            int i5 = this.i;
            i2 = i5 != -1 ? i5 : 0;
            if (i2 > M() + 1 || i2 < L()) {
                this.j.c();
                return false;
            }
            if (i2 > M()) {
                return false;
            }
            iC = Integer.MAX_VALUE;
        }
        int iM = M();
        int i6 = i2;
        while (i6 < count && i6 <= iM) {
            a aVarQ = q(i6);
            if (iC != Integer.MAX_VALUE) {
                iC += aVarQ.b;
            }
            int i7 = aVarQ.a;
            int iE = this.b.e(i6, true, this.a, false);
            if (iE != aVarQ.c) {
                aVarQ.c = iE;
                this.j.f(iM - i6);
                i3 = i6;
            } else {
                i3 = iM;
            }
            this.g = i6;
            if (this.f < 0) {
                this.f = i6;
            }
            this.b.d(this.a[0], i6, iE, i7, iC);
            if (!z && d(i)) {
                return true;
            }
            if (iC == Integer.MAX_VALUE) {
                iC = this.b.c(i6);
            }
            if (i7 == this.e - 1 && z) {
                return true;
            }
            i6++;
            iM = i3;
        }
        return false;
    }

    protected abstract boolean J(int i, boolean z);

    protected final boolean O(int i, boolean z) {
        int i2;
        int iC;
        int i3;
        if (this.j.h() == 0) {
            return false;
        }
        int i4 = this.f;
        if (i4 >= 0) {
            iC = this.b.c(i4);
            i3 = q(this.f).b;
            i2 = this.f - 1;
        } else {
            int i5 = this.i;
            i2 = i5 != -1 ? i5 : 0;
            if (i2 > M() || i2 < L() - 1) {
                this.j.c();
                return false;
            }
            if (i2 < L()) {
                return false;
            }
            iC = Integer.MAX_VALUE;
            i3 = 0;
        }
        int iMax = Math.max(this.b.a(), this.k);
        while (i2 >= iMax) {
            a aVarQ = q(i2);
            int i6 = aVarQ.a;
            int iE = this.b.e(i2, false, this.a, false);
            if (iE != aVarQ.c) {
                this.j.g((i2 + 1) - this.k);
                this.k = this.f;
                this.l = this.a[0];
                this.m = iE;
                return false;
            }
            this.f = i2;
            if (this.g < 0) {
                this.g = i2;
            }
            this.b.d(this.a[0], i2, iE, i6, iC - i3);
            if (!z && e(i)) {
                return true;
            }
            iC = this.b.c(i2);
            i3 = aVarQ.b;
            if (i6 == 0 && z) {
                return true;
            }
            i2--;
        }
        return false;
    }

    protected abstract boolean Q(int i, boolean z);

    @Override // com.open.leanback.widget.d
    public final l.d[] o(int i, int i2) {
        for (int i3 = 0; i3 < this.e; i3++) {
            this.h[i3].b();
        }
        if (i >= 0) {
            while (i <= i2) {
                l.d dVar = this.h[q(i).a];
                if (dVar.g() <= 0 || dVar.e() != i - 1) {
                    dVar.a(i);
                    dVar.a(i);
                } else {
                    dVar.f();
                    dVar.a(i);
                }
                i++;
            }
        }
        return this.h;
    }

    public static class a extends d.a {
        public int b;
        public int c;

        public a(int i, int i2, int i3) {
            super(i);
            this.b = i2;
            this.c = i3;
        }
    }

    protected final int I(int i, int i2, int i3) {
        int iC;
        int i4 = this.g;
        if (i4 >= 0 && (i4 != M() || this.g != i - 1)) {
            throw new IllegalStateException();
        }
        int i5 = this.g;
        if (i5 < 0) {
            iC = (this.j.h() <= 0 || i != M() + 1) ? 0 : K(i2);
        } else {
            iC = i3 - this.b.c(i5);
        }
        a aVar = new a(i2, iC, 0);
        this.j.b(aVar);
        Object obj = this.l;
        if (obj != null) {
            aVar.c = this.m;
            this.l = null;
        } else {
            aVar.c = this.b.e(i, true, this.a, false);
            obj = this.a[0];
        }
        Object obj2 = obj;
        if (this.j.h() == 1) {
            this.g = i;
            this.f = i;
            this.k = i;
        } else {
            int i6 = this.g;
            if (i6 < 0) {
                this.g = i;
                this.f = i;
            } else {
                this.g = i6 + 1;
            }
        }
        this.b.d(obj2, i, aVar.c, i2, i3);
        return aVar.c;
    }

    public final int L() {
        return this.k;
    }

    public final int M() {
        return (this.k + this.j.h()) - 1;
    }

    @Override // com.open.leanback.widget.d
    /* JADX INFO: renamed from: N, reason: from bridge method before code generation */
    public final a q(int i) {
        int i2 = i - this.k;
        if (i2 < 0 || i2 >= this.j.h()) {
            return null;
        }
        return (a) this.j.e(i2);
    }

    protected final int P(int i, int i2, int i3) {
        int i4 = this.f;
        if (i4 >= 0 && (i4 != L() || this.f != i + 1)) {
            throw new IllegalStateException();
        }
        int i5 = this.k;
        a aVarQ = i5 >= 0 ? q(i5) : null;
        int iC = this.b.c(this.k);
        a aVar = new a(i2, 0, 0);
        this.j.a(aVar);
        Object obj = this.l;
        if (obj != null) {
            aVar.c = this.m;
            this.l = null;
        } else {
            aVar.c = this.b.e(i, false, this.a, false);
            obj = this.a[0];
        }
        Object obj2 = obj;
        this.f = i;
        this.k = i;
        if (this.g < 0) {
            this.g = i;
        }
        int i6 = !this.c ? i3 - aVar.c : i3 + aVar.c;
        if (aVarQ != null) {
            aVarQ.b = iC - i6;
        }
        this.b.d(obj2, i, aVar.c, i2, i6);
        return aVar.c;
    }

    @Override // com.open.leanback.widget.d
    protected final boolean c(int i, boolean z) {
        if (this.b.getCount() == 0) {
            return false;
        }
        if (!z && d(i)) {
            return false;
        }
        try {
            if (H(i, z)) {
                return true;
            }
            return J(i, z);
        } finally {
            this.a[0] = null;
            this.l = null;
        }
    }

    @Override // com.open.leanback.widget.d
    protected final boolean x(int i, boolean z) {
        if (this.b.getCount() == 0) {
            return false;
        }
        if (!z && e(i)) {
            return false;
        }
        try {
            if (O(i, z)) {
                return true;
            }
            return Q(i, z);
        } finally {
            this.a[0] = null;
            this.l = null;
        }
    }

    l() {
    }

    private int K(int i) {
        boolean z;
        int i2;
        int iM = M();
        while (true) {
            if (iM >= this.k) {
                if (q(iM).a == i) {
                    z = true;
                    break;
                }
                iM--;
            } else {
                z = false;
                break;
            }
        }
        if (!z) {
            iM = M();
        }
        if (u()) {
            i2 = (-q(iM).c) - this.d;
        } else {
            i2 = q(iM).c + this.d;
        }
        for (int i3 = iM + 1; i3 <= M(); i3++) {
            i2 -= q(i3).b;
        }
        return i2;
    }

    @Override // com.open.leanback.widget.d
    public void t(int i) {
        super.t(i);
        this.j.f((M() - i) + 1);
        if (this.j.h() == 0) {
            this.k = -1;
        }
    }
}
