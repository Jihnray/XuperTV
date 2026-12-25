package com.google.android.gms.internal.measurement;

import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class pb {
    private static final pb f = new pb(0, new int[0], new Object[0], false);
    private int a;
    private int[] b;
    private Object[] c;
    private int d;
    private boolean e;

    private pb(int i, int[] iArr, Object[] objArr, boolean z) {
        this.d = -1;
        this.a = i;
        this.b = iArr;
        this.c = objArr;
        this.e = z;
    }

    public static pb c() {
        return f;
    }

    static pb e() {
        return new pb(0, new int[8], new Object[8], true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof pb)) {
            return false;
        }
        pb pbVar = (pb) obj;
        int i = this.a;
        if (i == pbVar.a) {
            int[] iArr = this.b;
            int[] iArr2 = pbVar.b;
            for (int i2 = 0; i2 < i; i2++) {
                if (iArr[i2] == iArr2[i2]) {
                }
            }
            Object[] objArr = this.c;
            Object[] objArr2 = pbVar.c;
            int i3 = this.a;
            for (int i4 = 0; i4 < i3; i4++) {
                if (objArr[i4].equals(objArr2[i4])) {
                }
            }
            return true;
        }
        return false;
    }

    public final void f() {
        this.e = false;
    }

    final void g(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < this.a; i2++) {
            na.b(sb, i, String.valueOf(this.b[i2] >>> 3), this.c[i2]);
        }
    }

    private pb() {
        this(0, new int[8], new Object[8], true);
    }

    static pb d(pb pbVar, pb pbVar2) {
        int i = pbVar.a + pbVar2.a;
        int[] iArrCopyOf = Arrays.copyOf(pbVar.b, i);
        System.arraycopy(pbVar2.b, 0, iArrCopyOf, pbVar.a, pbVar2.a);
        Object[] objArrCopyOf = Arrays.copyOf(pbVar.c, i);
        System.arraycopy(pbVar2.c, 0, objArrCopyOf, pbVar.a, pbVar2.a);
        return new pb(i, iArrCopyOf, objArrCopyOf, true);
    }

    public final int a() {
        int iA;
        int iB;
        int iA2;
        int i = this.d;
        if (i != -1) {
            return i;
        }
        int iA3 = 0;
        for (int i2 = 0; i2 < this.a; i2++) {
            int i3 = this.b[i2];
            int i4 = i3 >>> 3;
            int i5 = i3 & 7;
            if (i5 != 0) {
                if (i5 != 1) {
                    if (i5 == 2) {
                        e8 e8Var = (e8) this.c[i2];
                        int iA4 = m8.a(i4 << 3);
                        int iH = e8Var.h();
                        iA3 += iA4 + m8.a(iH) + iH;
                    } else if (i5 == 3) {
                        int iD = m8.D(i4);
                        iA = iD + iD;
                        iB = ((pb) this.c[i2]).a();
                    } else {
                        if (i5 != 5) {
                            throw new IllegalStateException(o9.a());
                        }
                        ((Integer) this.c[i2]).intValue();
                        iA2 = m8.a(i4 << 3) + 4;
                    }
                } else {
                    ((Long) this.c[i2]).longValue();
                    iA2 = m8.a(i4 << 3) + 8;
                }
                iA3 += iA2;
            } else {
                long jLongValue = ((Long) this.c[i2]).longValue();
                iA = m8.a(i4 << 3);
                iB = m8.b(jLongValue);
            }
            iA2 = iA + iB;
            iA3 += iA2;
        }
        this.d = iA3;
        return iA3;
    }

    public final int b() {
        int i = this.d;
        if (i != -1) {
            return i;
        }
        int iA = 0;
        for (int i2 = 0; i2 < this.a; i2++) {
            int i3 = this.b[i2];
            e8 e8Var = (e8) this.c[i2];
            int iA2 = m8.a(8);
            int iH = e8Var.h();
            iA += iA2 + iA2 + m8.a(16) + m8.a(i3 >>> 3) + m8.a(24) + m8.a(iH) + iH;
        }
        this.d = iA;
        return iA;
    }

    final void h(int i, Object obj) {
        if (!this.e) {
            throw new UnsupportedOperationException();
        }
        int i2 = this.a;
        int[] iArr = this.b;
        if (i2 == iArr.length) {
            int i3 = i2 + (i2 < 4 ? 8 : i2 >> 1);
            this.b = Arrays.copyOf(iArr, i3);
            this.c = Arrays.copyOf(this.c, i3);
        }
        int[] iArr2 = this.b;
        int i4 = this.a;
        iArr2[i4] = i;
        this.c[i4] = obj;
        this.a = i4 + 1;
    }

    public final int hashCode() {
        int i = this.a;
        int i2 = (i + 527) * 31;
        int[] iArr = this.b;
        int iHashCode = 17;
        int i3 = 17;
        for (int i4 = 0; i4 < i; i4++) {
            i3 = (i3 * 31) + iArr[i4];
        }
        int i5 = (i2 + i3) * 31;
        Object[] objArr = this.c;
        int i6 = this.a;
        for (int i7 = 0; i7 < i6; i7++) {
            iHashCode = (iHashCode * 31) + objArr[i7].hashCode();
        }
        return i5 + iHashCode;
    }

    public final void i(hc hcVar) {
        if (this.a != 0) {
            for (int i = 0; i < this.a; i++) {
                int i2 = this.b[i];
                Object obj = this.c[i];
                int i3 = i2 >>> 3;
                int i4 = i2 & 7;
                if (i4 == 0) {
                    hcVar.h(i3, ((Long) obj).longValue());
                } else if (i4 == 1) {
                    hcVar.G(i3, ((Long) obj).longValue());
                } else if (i4 == 2) {
                    hcVar.q(i3, (e8) obj);
                } else if (i4 == 3) {
                    hcVar.D(i3);
                    ((pb) obj).i(hcVar);
                    hcVar.J(i3);
                } else {
                    if (i4 != 5) {
                        throw new RuntimeException(o9.a());
                    }
                    hcVar.d(i3, ((Integer) obj).intValue());
                }
            }
        }
    }
}
