package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class va implements ia {
    private final la a;
    private final String b;
    private final Object[] c;
    private final int d;

    final String a() {
        return this.b;
    }

    @Override // com.google.android.gms.internal.measurement.ia
    public final la b() {
        return this.a;
    }

    @Override // com.google.android.gms.internal.measurement.ia
    public final boolean c() {
        return (this.d & 2) == 2;
    }

    @Override // com.google.android.gms.internal.measurement.ia
    public final int d() {
        return (this.d & 1) == 1 ? 1 : 2;
    }

    final Object[] e() {
        return this.c;
    }

    va(la laVar, String str, Object[] objArr) {
        this.a = laVar;
        this.b = str;
        this.c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.d = cCharAt;
            return;
        }
        int i = cCharAt & 8191;
        int i2 = 13;
        int i3 = 1;
        while (true) {
            int i4 = i3 + 1;
            char cCharAt2 = str.charAt(i3);
            if (cCharAt2 >= 55296) {
                i |= (cCharAt2 & 8191) << i2;
                i2 += 13;
                i3 = i4;
            } else {
                this.d = i | (cCharAt2 << i2);
                return;
            }
        }
    }
}
