package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class x7 extends b8 {
    private final int f;

    @Override // com.google.android.gms.internal.measurement.b8, com.google.android.gms.internal.measurement.e8
    public final int h() {
        return this.f;
    }

    @Override // com.google.android.gms.internal.measurement.b8
    protected final int v() {
        return 0;
    }

    @Override // com.google.android.gms.internal.measurement.b8, com.google.android.gms.internal.measurement.e8
    public final byte e(int i) {
        int i2 = this.f;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.e[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException("Index < 0: " + i);
        }
        throw new ArrayIndexOutOfBoundsException("Index > length: " + i + ", " + i2);
    }

    @Override // com.google.android.gms.internal.measurement.b8, com.google.android.gms.internal.measurement.e8
    final byte f(int i) {
        return this.e[i];
    }

    x7(byte[] bArr, int i, int i2) {
        super(bArr);
        e8.p(0, i2, bArr.length);
        this.f = i2;
    }
}
