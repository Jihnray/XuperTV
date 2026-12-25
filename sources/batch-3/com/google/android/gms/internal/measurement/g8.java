package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class g8 extends i8 {
    private final byte[] b;
    private int c;
    private int d;
    private int e;

    /* synthetic */ g8(byte[] bArr, int i, int i2, boolean z, f8 f8Var) {
        super(null);
        this.e = Integer.MAX_VALUE;
        this.b = bArr;
        this.c = 0;
    }

    public final int c(int i) {
        int i2 = this.e;
        this.e = 0;
        int i3 = this.c + this.d;
        this.c = i3;
        if (i3 > 0) {
            this.d = i3;
            this.c = i3 - i3;
        } else {
            this.d = 0;
        }
        return i2;
    }
}
