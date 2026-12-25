package com.google.android.gms.internal.measurement;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class b8 extends z7 {
    protected final byte[] e;

    @Override // com.google.android.gms.internal.measurement.e8
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e8) || h() != ((e8) obj).h()) {
            return false;
        }
        if (h() == 0) {
            return true;
        }
        if (!(obj instanceof b8)) {
            return obj.equals(this);
        }
        b8 b8Var = (b8) obj;
        int iR = r();
        int iR2 = b8Var.r();
        if (iR != 0 && iR2 != 0 && iR != iR2) {
            return false;
        }
        int iH = h();
        if (iH > b8Var.h()) {
            throw new IllegalArgumentException("Length too large: " + iH + h());
        }
        if (iH > b8Var.h()) {
            throw new IllegalArgumentException("Ran off end of other: 0, " + iH + ", " + b8Var.h());
        }
        byte[] bArr = this.e;
        byte[] bArr2 = b8Var.e;
        b8Var.v();
        int i = 0;
        int i2 = 0;
        while (i < iH) {
            if (bArr[i] != bArr2[i2]) {
                return false;
            }
            i++;
            i2++;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.e8
    public int h() {
        return this.e.length;
    }

    @Override // com.google.android.gms.internal.measurement.e8
    protected final String l(Charset charset) {
        return new String(this.e, 0, h(), charset);
    }

    protected int v() {
        return 0;
    }

    @Override // com.google.android.gms.internal.measurement.e8
    public byte e(int i) {
        return this.e[i];
    }

    @Override // com.google.android.gms.internal.measurement.e8
    byte f(int i) {
        return this.e[i];
    }

    @Override // com.google.android.gms.internal.measurement.e8
    protected final int i(int i, int i2, int i3) {
        return m9.d(i, this.e, 0, i3);
    }

    @Override // com.google.android.gms.internal.measurement.e8
    final void m(t7 t7Var) {
        ((j8) t7Var).E(this.e, 0, h());
    }

    @Override // com.google.android.gms.internal.measurement.e8
    public final boolean o() {
        return ec.f(this.e, 0, h());
    }

    b8(byte[] bArr) {
        bArr.getClass();
        this.e = bArr;
    }

    @Override // com.google.android.gms.internal.measurement.e8
    public final e8 k(int i, int i2) {
        int iP = e8.p(0, i2, h());
        if (iP == 0) {
            return e8.b;
        }
        return new x7(this.e, 0, iP);
    }
}
