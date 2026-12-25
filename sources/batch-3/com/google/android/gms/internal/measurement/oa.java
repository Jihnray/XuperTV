package com.google.android.gms.internal.measurement;

import com.bytedance.boost_multidex.BuildConfig;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class oa<T> implements wa<T> {
    private static final int[] p = new int[0];
    private static final Unsafe q = yb.l();
    private final int[] a;
    private final Object[] b;
    private final int c;
    private final int d;
    private final la e;
    private final boolean f;
    private final boolean g;
    private final int[] h;
    private final int i;
    private final int j;
    private final y9 k;
    private final ob l;
    private final s8 m;
    private final qa n;
    private final ga o;

    private oa(int[] iArr, Object[] objArr, int i, int i2, la laVar, boolean z, boolean z2, int[] iArr2, int i3, int i4, qa qaVar, y9 y9Var, ob obVar, s8 s8Var, ga gaVar, byte[] bArr) {
        this.a = iArr;
        this.b = objArr;
        this.c = i;
        this.d = i2;
        this.g = z;
        boolean z4 = false;
        if (s8Var != null && s8Var.c(laVar)) {
            z4 = true;
        }
        this.f = z4;
        this.h = iArr2;
        this.i = i3;
        this.j = i4;
        this.n = qaVar;
        this.k = y9Var;
        this.l = obVar;
        this.m = s8Var;
        this.e = laVar;
        this.o = gaVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private final int J(Object obj) {
        int i;
        int iA;
        int iA2;
        int iA3;
        int iB;
        int iA4;
        int iZ;
        int iA5;
        int iA6;
        int iH;
        int iA7;
        int i2;
        int iW;
        int iK;
        int iD;
        int iA8;
        int iA9;
        int iA10;
        int iA11;
        int iA12;
        int iB2;
        int iA13;
        int iH2;
        int iA14;
        int i3;
        Unsafe unsafe = q;
        int i4 = 1048575;
        int i5 = 0;
        int iA15 = 0;
        int i6 = 0;
        int i7 = 1048575;
        while (i5 < this.a.length) {
            int iK2 = k(i5);
            int[] iArr = this.a;
            int i8 = iArr[i5];
            int iJ = j(iK2);
            if (iJ <= 17) {
                int i9 = iArr[i5 + 2];
                int i10 = i9 & i4;
                i = 1 << (i9 >>> 20);
                if (i10 != i7) {
                    i6 = unsafe.getInt(obj, i10);
                    i7 = i10;
                }
            } else {
                i = 0;
            }
            long j = iK2 & i4;
            switch (iJ) {
                case 0:
                    if ((i6 & i) != 0) {
                        iA = m8.a(i8 << 3);
                        iA5 = iA + 8;
                        iA15 += iA5;
                    }
                    break;
                case 1:
                    if ((i6 & i) != 0) {
                        iA2 = m8.a(i8 << 3);
                        iA5 = iA2 + 4;
                        iA15 += iA5;
                    }
                    break;
                case 2:
                    if ((i6 & i) != 0) {
                        long j3 = unsafe.getLong(obj, j);
                        iA3 = m8.a(i8 << 3);
                        iB = m8.b(j3);
                        iA15 += iA3 + iB;
                    }
                    break;
                case 3:
                    if ((i6 & i) != 0) {
                        long j4 = unsafe.getLong(obj, j);
                        iA3 = m8.a(i8 << 3);
                        iB = m8.b(j4);
                        iA15 += iA3 + iB;
                    }
                    break;
                case 4:
                    if ((i6 & i) != 0) {
                        int i11 = unsafe.getInt(obj, j);
                        iA4 = m8.a(i8 << 3);
                        iZ = m8.z(i11);
                        i2 = iA4 + iZ;
                        iA15 += i2;
                    }
                    break;
                case 5:
                    if ((i6 & i) != 0) {
                        iA = m8.a(i8 << 3);
                        iA5 = iA + 8;
                        iA15 += iA5;
                    }
                    break;
                case 6:
                    if ((i6 & i) != 0) {
                        iA2 = m8.a(i8 << 3);
                        iA5 = iA2 + 4;
                        iA15 += iA5;
                    }
                    break;
                case 7:
                    if ((i6 & i) != 0) {
                        iA5 = m8.a(i8 << 3) + 1;
                        iA15 += iA5;
                    }
                    break;
                case 8:
                    if ((i6 & i) != 0) {
                        Object object = unsafe.getObject(obj, j);
                        if (!(object instanceof e8)) {
                            iA4 = m8.a(i8 << 3);
                            iZ = m8.C((String) object);
                            i2 = iA4 + iZ;
                            iA15 += i2;
                        } else {
                            iA6 = m8.a(i8 << 3);
                            iH = ((e8) object).h();
                            iA7 = m8.a(iH);
                            i2 = iA6 + iA7 + iH;
                            iA15 += i2;
                        }
                    }
                    break;
                case 9:
                    if ((i6 & i) != 0) {
                        iA5 = ya.Q(i8, unsafe.getObject(obj, j), n(i5));
                        iA15 += iA5;
                    }
                    break;
                case 10:
                    if ((i6 & i) != 0) {
                        e8 e8Var = (e8) unsafe.getObject(obj, j);
                        iA6 = m8.a(i8 << 3);
                        iH = e8Var.h();
                        iA7 = m8.a(iH);
                        i2 = iA6 + iA7 + iH;
                        iA15 += i2;
                    }
                    break;
                case 11:
                    if ((i6 & i) != 0) {
                        int i12 = unsafe.getInt(obj, j);
                        iA4 = m8.a(i8 << 3);
                        iZ = m8.a(i12);
                        i2 = iA4 + iZ;
                        iA15 += i2;
                    }
                    break;
                case 12:
                    if ((i6 & i) != 0) {
                        int i13 = unsafe.getInt(obj, j);
                        iA4 = m8.a(i8 << 3);
                        iZ = m8.z(i13);
                        i2 = iA4 + iZ;
                        iA15 += i2;
                    }
                    break;
                case 13:
                    if ((i6 & i) != 0) {
                        iA2 = m8.a(i8 << 3);
                        iA5 = iA2 + 4;
                        iA15 += iA5;
                    }
                    break;
                case 14:
                    if ((i6 & i) != 0) {
                        iA = m8.a(i8 << 3);
                        iA5 = iA + 8;
                        iA15 += iA5;
                    }
                    break;
                case 15:
                    if ((i6 & i) != 0) {
                        int i14 = unsafe.getInt(obj, j);
                        iA4 = m8.a(i8 << 3);
                        iZ = m8.a((i14 >> 31) ^ (i14 + i14));
                        i2 = iA4 + iZ;
                        iA15 += i2;
                    }
                    break;
                case 16:
                    if ((i & i6) != 0) {
                        long j5 = unsafe.getLong(obj, j);
                        iA15 += m8.a(i8 << 3) + m8.b((j5 >> 63) ^ (j5 + j5));
                    }
                    break;
                case 17:
                    if ((i6 & i) != 0) {
                        iA5 = m8.y(i8, (la) unsafe.getObject(obj, j), n(i5));
                        iA15 += iA5;
                    }
                    break;
                case 18:
                    iA5 = ya.J(i8, (List) unsafe.getObject(obj, j), false);
                    iA15 += iA5;
                    break;
                case 19:
                    iA5 = ya.H(i8, (List) unsafe.getObject(obj, j), false);
                    iA15 += iA5;
                    break;
                case 20:
                    iA5 = ya.O(i8, (List) unsafe.getObject(obj, j), false);
                    iA15 += iA5;
                    break;
                case 21:
                    iA5 = ya.Z(i8, (List) unsafe.getObject(obj, j), false);
                    iA15 += iA5;
                    break;
                case 22:
                    iA5 = ya.M(i8, (List) unsafe.getObject(obj, j), false);
                    iA15 += iA5;
                    break;
                case 23:
                    iA5 = ya.J(i8, (List) unsafe.getObject(obj, j), false);
                    iA15 += iA5;
                    break;
                case 24:
                    iA5 = ya.H(i8, (List) unsafe.getObject(obj, j), false);
                    iA15 += iA5;
                    break;
                case 25:
                    iA5 = ya.A(i8, (List) unsafe.getObject(obj, j), false);
                    iA15 += iA5;
                    break;
                case 26:
                    iW = ya.W(i8, (List) unsafe.getObject(obj, j));
                    iA15 += iW;
                    break;
                case 27:
                    iW = ya.R(i8, (List) unsafe.getObject(obj, j), n(i5));
                    iA15 += iW;
                    break;
                case 28:
                    iW = ya.E(i8, (List) unsafe.getObject(obj, j));
                    iA15 += iW;
                    break;
                case 29:
                    iW = ya.X(i8, (List) unsafe.getObject(obj, j), false);
                    iA15 += iW;
                    break;
                case 30:
                    iW = ya.F(i8, (List) unsafe.getObject(obj, j), false);
                    iA15 += iW;
                    break;
                case 31:
                    iW = ya.H(i8, (List) unsafe.getObject(obj, j), false);
                    iA15 += iW;
                    break;
                case 32:
                    iW = ya.J(i8, (List) unsafe.getObject(obj, j), false);
                    iA15 += iW;
                    break;
                case 33:
                    iW = ya.S(i8, (List) unsafe.getObject(obj, j), false);
                    iA15 += iW;
                    break;
                case 34:
                    iW = ya.U(i8, (List) unsafe.getObject(obj, j), false);
                    iA15 += iW;
                    break;
                case 35:
                    iK = ya.K((List) unsafe.getObject(obj, j));
                    if (iK > 0) {
                        iD = m8.D(i8);
                        iA8 = m8.a(iK);
                        iA9 = iD + iA8;
                        i3 = iA9 + iK;
                        iA15 += i3;
                    }
                    break;
                case 36:
                    iK = ya.I((List) unsafe.getObject(obj, j));
                    if (iK > 0) {
                        iD = m8.D(i8);
                        iA8 = m8.a(iK);
                        iA9 = iD + iA8;
                        i3 = iA9 + iK;
                        iA15 += i3;
                    }
                    break;
                case 37:
                    iK = ya.P((List) unsafe.getObject(obj, j));
                    if (iK > 0) {
                        iD = m8.D(i8);
                        iA8 = m8.a(iK);
                        iA9 = iD + iA8;
                        i3 = iA9 + iK;
                        iA15 += i3;
                    }
                    break;
                case 38:
                    iK = ya.a0((List) unsafe.getObject(obj, j));
                    if (iK > 0) {
                        iD = m8.D(i8);
                        iA8 = m8.a(iK);
                        iA9 = iD + iA8;
                        i3 = iA9 + iK;
                        iA15 += i3;
                    }
                    break;
                case 39:
                    iK = ya.N((List) unsafe.getObject(obj, j));
                    if (iK > 0) {
                        iD = m8.D(i8);
                        iA8 = m8.a(iK);
                        iA9 = iD + iA8;
                        i3 = iA9 + iK;
                        iA15 += i3;
                    }
                    break;
                case 40:
                    iK = ya.K((List) unsafe.getObject(obj, j));
                    if (iK > 0) {
                        iD = m8.D(i8);
                        iA8 = m8.a(iK);
                        iA9 = iD + iA8;
                        i3 = iA9 + iK;
                        iA15 += i3;
                    }
                    break;
                case 41:
                    iK = ya.I((List) unsafe.getObject(obj, j));
                    if (iK > 0) {
                        iD = m8.D(i8);
                        iA8 = m8.a(iK);
                        iA9 = iD + iA8;
                        i3 = iA9 + iK;
                        iA15 += i3;
                    }
                    break;
                case 42:
                    iK = ya.D((List) unsafe.getObject(obj, j));
                    if (iK > 0) {
                        iD = m8.D(i8);
                        iA8 = m8.a(iK);
                        iA9 = iD + iA8;
                        i3 = iA9 + iK;
                        iA15 += i3;
                    }
                    break;
                case 43:
                    iK = ya.Y((List) unsafe.getObject(obj, j));
                    if (iK > 0) {
                        iD = m8.D(i8);
                        iA8 = m8.a(iK);
                        iA9 = iD + iA8;
                        i3 = iA9 + iK;
                        iA15 += i3;
                    }
                    break;
                case 44:
                    iK = ya.G((List) unsafe.getObject(obj, j));
                    if (iK > 0) {
                        iD = m8.D(i8);
                        iA8 = m8.a(iK);
                        iA9 = iD + iA8;
                        i3 = iA9 + iK;
                        iA15 += i3;
                    }
                    break;
                case 45:
                    iK = ya.I((List) unsafe.getObject(obj, j));
                    if (iK > 0) {
                        iD = m8.D(i8);
                        iA8 = m8.a(iK);
                        iA9 = iD + iA8;
                        i3 = iA9 + iK;
                        iA15 += i3;
                    }
                    break;
                case 46:
                    iK = ya.K((List) unsafe.getObject(obj, j));
                    if (iK > 0) {
                        iD = m8.D(i8);
                        iA8 = m8.a(iK);
                        iA9 = iD + iA8;
                        i3 = iA9 + iK;
                        iA15 += i3;
                    }
                    break;
                case 47:
                    iK = ya.T((List) unsafe.getObject(obj, j));
                    if (iK > 0) {
                        iD = m8.D(i8);
                        iA8 = m8.a(iK);
                        iA9 = iD + iA8;
                        i3 = iA9 + iK;
                        iA15 += i3;
                    }
                    break;
                case 48:
                    iK = ya.V((List) unsafe.getObject(obj, j));
                    if (iK > 0) {
                        iD = m8.D(i8);
                        iA8 = m8.a(iK);
                        iA9 = iD + iA8;
                        i3 = iA9 + iK;
                        iA15 += i3;
                    }
                    break;
                case 49:
                    iW = ya.L(i8, (List) unsafe.getObject(obj, j), n(i5));
                    iA15 += iW;
                    break;
                case 50:
                    ga.a(i8, unsafe.getObject(obj, j), o(i5));
                    break;
                case 51:
                    if (A(obj, i8, i5)) {
                        iA10 = m8.a(i8 << 3);
                        iW = iA10 + 8;
                        iA15 += iW;
                    }
                    break;
                case 52:
                    if (A(obj, i8, i5)) {
                        iA11 = m8.a(i8 << 3);
                        iW = iA11 + 4;
                        iA15 += iW;
                    }
                    break;
                case 53:
                    if (A(obj, i8, i5)) {
                        long jL = l(obj, j);
                        iA12 = m8.a(i8 << 3);
                        iB2 = m8.b(jL);
                        iA15 += iA12 + iB2;
                    }
                    break;
                case 54:
                    if (A(obj, i8, i5)) {
                        long jL2 = l(obj, j);
                        iA12 = m8.a(i8 << 3);
                        iB2 = m8.b(jL2);
                        iA15 += iA12 + iB2;
                    }
                    break;
                case 55:
                    if (A(obj, i8, i5)) {
                        int iL = L(obj, j);
                        iA9 = m8.a(i8 << 3);
                        iK = m8.z(iL);
                        i3 = iA9 + iK;
                        iA15 += i3;
                    }
                    break;
                case 56:
                    if (A(obj, i8, i5)) {
                        iA10 = m8.a(i8 << 3);
                        iW = iA10 + 8;
                        iA15 += iW;
                    }
                    break;
                case 57:
                    if (A(obj, i8, i5)) {
                        iA11 = m8.a(i8 << 3);
                        iW = iA11 + 4;
                        iA15 += iW;
                    }
                    break;
                case 58:
                    if (A(obj, i8, i5)) {
                        iW = m8.a(i8 << 3) + 1;
                        iA15 += iW;
                    }
                    break;
                case 59:
                    if (A(obj, i8, i5)) {
                        Object object2 = unsafe.getObject(obj, j);
                        if (object2 instanceof e8) {
                            iA13 = m8.a(i8 << 3);
                            iH2 = ((e8) object2).h();
                            iA14 = m8.a(iH2);
                            i3 = iA13 + iA14 + iH2;
                            iA15 += i3;
                        } else {
                            iA9 = m8.a(i8 << 3);
                            iK = m8.C((String) object2);
                            i3 = iA9 + iK;
                            iA15 += i3;
                        }
                    }
                    break;
                case 60:
                    if (A(obj, i8, i5)) {
                        iW = ya.Q(i8, unsafe.getObject(obj, j), n(i5));
                        iA15 += iW;
                    }
                    break;
                case 61:
                    if (A(obj, i8, i5)) {
                        e8 e8Var2 = (e8) unsafe.getObject(obj, j);
                        iA13 = m8.a(i8 << 3);
                        iH2 = e8Var2.h();
                        iA14 = m8.a(iH2);
                        i3 = iA13 + iA14 + iH2;
                        iA15 += i3;
                    }
                    break;
                case 62:
                    if (A(obj, i8, i5)) {
                        int iL2 = L(obj, j);
                        iA9 = m8.a(i8 << 3);
                        iK = m8.a(iL2);
                        i3 = iA9 + iK;
                        iA15 += i3;
                    }
                    break;
                case 63:
                    if (A(obj, i8, i5)) {
                        int iL3 = L(obj, j);
                        iA9 = m8.a(i8 << 3);
                        iK = m8.z(iL3);
                        i3 = iA9 + iK;
                        iA15 += i3;
                    }
                    break;
                case 64:
                    if (A(obj, i8, i5)) {
                        iA11 = m8.a(i8 << 3);
                        iW = iA11 + 4;
                        iA15 += iW;
                    }
                    break;
                case 65:
                    if (A(obj, i8, i5)) {
                        iA10 = m8.a(i8 << 3);
                        iW = iA10 + 8;
                        iA15 += iW;
                    }
                    break;
                case 66:
                    if (A(obj, i8, i5)) {
                        int iL4 = L(obj, j);
                        iA9 = m8.a(i8 << 3);
                        iK = m8.a((iL4 >> 31) ^ (iL4 + iL4));
                        i3 = iA9 + iK;
                        iA15 += i3;
                    }
                    break;
                case 67:
                    if (A(obj, i8, i5)) {
                        long jL3 = l(obj, j);
                        iA15 += m8.a(i8 << 3) + m8.b((jL3 >> 63) ^ (jL3 + jL3));
                    }
                    break;
                case 68:
                    if (A(obj, i8, i5)) {
                        iW = m8.y(i8, (la) unsafe.getObject(obj, j), n(i5));
                        iA15 += iW;
                    }
                    break;
                default:
                    break;
            }
            i5 += 3;
            i4 = 1048575;
        }
        ob obVar = this.l;
        int iA16 = iA15 + obVar.a(obVar.c(obj));
        if (!this.f) {
            return iA16;
        }
        this.m.a(obj);
        throw null;
    }

    private final int N(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, q7 q7Var) throws o9 {
        Unsafe unsafe = q;
        long j3 = this.a[i8 + 2] & 1048575;
        switch (i7) {
            case 51:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(obj, j, Double.valueOf(Double.longBitsToDouble(r7.n(bArr, i))));
                unsafe.putInt(obj, j3, i4);
                return i + 8;
            case 52:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(obj, j, Float.valueOf(Float.intBitsToFloat(r7.b(bArr, i))));
                unsafe.putInt(obj, j3, i4);
                return i + 4;
            case 53:
            case 54:
                if (i5 != 0) {
                    return i;
                }
                int iM = r7.m(bArr, i, q7Var);
                unsafe.putObject(obj, j, Long.valueOf(q7Var.b));
                unsafe.putInt(obj, j3, i4);
                return iM;
            case 55:
            case 62:
                if (i5 != 0) {
                    return i;
                }
                int iJ = r7.j(bArr, i, q7Var);
                unsafe.putObject(obj, j, Integer.valueOf(q7Var.a));
                unsafe.putInt(obj, j3, i4);
                return iJ;
            case 56:
            case 65:
                if (i5 != 1) {
                    return i;
                }
                unsafe.putObject(obj, j, Long.valueOf(r7.n(bArr, i)));
                unsafe.putInt(obj, j3, i4);
                return i + 8;
            case 57:
            case 64:
                if (i5 != 5) {
                    return i;
                }
                unsafe.putObject(obj, j, Integer.valueOf(r7.b(bArr, i)));
                unsafe.putInt(obj, j3, i4);
                return i + 4;
            case 58:
                if (i5 != 0) {
                    return i;
                }
                int iM2 = r7.m(bArr, i, q7Var);
                unsafe.putObject(obj, j, Boolean.valueOf(q7Var.b != 0));
                unsafe.putInt(obj, j3, i4);
                return iM2;
            case 59:
                if (i5 != 2) {
                    return i;
                }
                int iJ2 = r7.j(bArr, i, q7Var);
                int i9 = q7Var.a;
                if (i9 == 0) {
                    unsafe.putObject(obj, j, BuildConfig.FLAVOR);
                } else {
                    if ((i6 & 536870912) != 0 && !ec.f(bArr, iJ2, iJ2 + i9)) {
                        throw o9.c();
                    }
                    unsafe.putObject(obj, j, new String(bArr, iJ2, i9, m9.b));
                    iJ2 += i9;
                }
                unsafe.putInt(obj, j3, i4);
                return iJ2;
            case 60:
                if (i5 != 2) {
                    return i;
                }
                int iD = r7.d(n(i8), bArr, i, i2, q7Var);
                Object object = unsafe.getInt(obj, j3) == i4 ? unsafe.getObject(obj, j) : null;
                if (object == null) {
                    unsafe.putObject(obj, j, q7Var.c);
                } else {
                    unsafe.putObject(obj, j, m9.g(object, q7Var.c));
                }
                unsafe.putInt(obj, j3, i4);
                return iD;
            case 61:
                if (i5 != 2) {
                    return i;
                }
                int iA = r7.a(bArr, i, q7Var);
                unsafe.putObject(obj, j, q7Var.c);
                unsafe.putInt(obj, j3, i4);
                return iA;
            case 63:
                if (i5 != 0) {
                    return i;
                }
                int iJ3 = r7.j(bArr, i, q7Var);
                int i10 = q7Var.a;
                i9 i9VarM = m(i8);
                if (i9VarM == null || i9VarM.b(i10)) {
                    unsafe.putObject(obj, j, Integer.valueOf(i10));
                    unsafe.putInt(obj, j3, i4);
                } else {
                    E(obj).h(i3, Long.valueOf(i10));
                }
                return iJ3;
            case 66:
                if (i5 != 0) {
                    return i;
                }
                int iJ4 = r7.j(bArr, i, q7Var);
                unsafe.putObject(obj, j, Integer.valueOf(i8.a(q7Var.a)));
                unsafe.putInt(obj, j3, i4);
                return iJ4;
            case 67:
                if (i5 != 0) {
                    return i;
                }
                int iM3 = r7.m(bArr, i, q7Var);
                unsafe.putObject(obj, j, Long.valueOf(i8.b(q7Var.b)));
                unsafe.putInt(obj, j3, i4);
                return iM3;
            case 68:
                if (i5 != 3) {
                    return i;
                }
                int iC = r7.c(n(i8), bArr, i, i2, (i3 & (-8)) | 4, q7Var);
                Object object2 = unsafe.getInt(obj, j3) == i4 ? unsafe.getObject(obj, j) : null;
                if (object2 == null) {
                    unsafe.putObject(obj, j, q7Var.c);
                } else {
                    unsafe.putObject(obj, j, m9.g(object2, q7Var.c));
                }
                unsafe.putInt(obj, j3, i4);
                return iC;
            default:
                return i;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:25:0x0081. Please report as an issue. */
    private final int O(Object obj, byte[] bArr, int i, int i2, q7 q7Var) throws o9 {
        int i3;
        int iK;
        int i4;
        int i5;
        Unsafe unsafe;
        int i6;
        int i7;
        int i8;
        int iM;
        int iD;
        int i9;
        int i10;
        int i11;
        oa<T> oaVar = this;
        Object obj2 = obj;
        byte[] bArr2 = bArr;
        int i12 = i2;
        q7Var = q7Var;
        Unsafe unsafe2 = q;
        int i13 = 1048575;
        int i14 = -1;
        int i15 = i;
        int i16 = -1;
        int i17 = 0;
        int i18 = 0;
        int i19 = 1048575;
        while (i15 < i12) {
            int i20 = i15 + 1;
            byte b = bArr2[i15];
            if (b < 0) {
                iK = r7.k(b, bArr2, i20, q7Var);
                i3 = q7Var.a;
            } else {
                i3 = b;
                iK = i20;
            }
            int i21 = i3 >>> 3;
            int i22 = i3 & 7;
            int iR = i21 > i16 ? oaVar.R(i21, i17 / 3) : oaVar.Q(i21);
            if (iR == i14) {
                i4 = iK;
                i5 = i21;
                unsafe = unsafe2;
                i6 = 0;
            } else {
                int[] iArr = oaVar.a;
                int i23 = iArr[iR + 1];
                int iJ = j(i23);
                long j = i23 & i13;
                if (iJ <= 17) {
                    int i24 = iArr[iR + 2];
                    int i25 = 1 << (i24 >>> 20);
                    int i26 = i24 & 1048575;
                    if (i26 != i19) {
                        if (i19 != 1048575) {
                            unsafe2.putInt(obj2, i19, i18);
                        }
                        if (i26 != 1048575) {
                            i18 = unsafe2.getInt(obj2, i26);
                        }
                        i19 = i26;
                    }
                    switch (iJ) {
                        case 0:
                            i7 = iR;
                            i8 = iK;
                            i5 = i21;
                            if (i22 == 1) {
                                yb.t(obj2, j, Double.longBitsToDouble(r7.n(bArr2, i8)));
                                i15 = i8 + 8;
                                i18 |= i25;
                                i17 = i7;
                                i16 = i5;
                            }
                            i4 = i8;
                            unsafe = unsafe2;
                            i6 = i7;
                            break;
                        case 1:
                            q7Var = q7Var;
                            i7 = iR;
                            i8 = iK;
                            i5 = i21;
                            if (i22 == 5) {
                                yb.u(obj2, j, Float.intBitsToFloat(r7.b(bArr2, i8)));
                                i15 = i8 + 4;
                                i18 |= i25;
                                i17 = i7;
                                i16 = i5;
                            }
                            i4 = i8;
                            unsafe = unsafe2;
                            i6 = i7;
                            break;
                        case 2:
                        case 3:
                            q7Var = q7Var;
                            i7 = iR;
                            i8 = iK;
                            i5 = i21;
                            if (i22 == 0) {
                                iM = r7.m(bArr2, i8, q7Var);
                                unsafe2.putLong(obj, j, q7Var.b);
                                i18 |= i25;
                                i15 = iM;
                                i17 = i7;
                                i16 = i5;
                            }
                            i4 = i8;
                            unsafe = unsafe2;
                            i6 = i7;
                            break;
                        case 4:
                        case 11:
                            q7Var = q7Var;
                            i7 = iR;
                            i8 = iK;
                            i5 = i21;
                            if (i22 == 0) {
                                i15 = r7.j(bArr2, i8, q7Var);
                                unsafe2.putInt(obj2, j, q7Var.a);
                                i18 |= i25;
                                i17 = i7;
                                i16 = i5;
                            }
                            i4 = i8;
                            unsafe = unsafe2;
                            i6 = i7;
                            break;
                        case 5:
                        case 14:
                            i7 = iR;
                            i5 = i21;
                            if (i22 == 1) {
                                i8 = iK;
                                unsafe2.putLong(obj, j, r7.n(bArr2, iK));
                                i15 = i8 + 8;
                                i18 |= i25;
                                i17 = i7;
                                i16 = i5;
                            }
                            i8 = iK;
                            i4 = i8;
                            unsafe = unsafe2;
                            i6 = i7;
                            break;
                        case 6:
                        case 13:
                            q7Var = q7Var;
                            i7 = iR;
                            i5 = i21;
                            if (i22 == 5) {
                                unsafe2.putInt(obj2, j, r7.b(bArr2, iK));
                                i15 = iK + 4;
                                i18 |= i25;
                                i17 = i7;
                                i16 = i5;
                            }
                            i8 = iK;
                            i4 = i8;
                            unsafe = unsafe2;
                            i6 = i7;
                            break;
                        case 7:
                            q7Var = q7Var;
                            i7 = iR;
                            i5 = i21;
                            if (i22 == 0) {
                                i15 = r7.m(bArr2, iK, q7Var);
                                yb.r(obj2, j, q7Var.b != 0);
                                i18 |= i25;
                                i17 = i7;
                                i16 = i5;
                            }
                            i8 = iK;
                            i4 = i8;
                            unsafe = unsafe2;
                            i6 = i7;
                            break;
                        case 8:
                            q7Var = q7Var;
                            i7 = iR;
                            i5 = i21;
                            if (i22 == 2) {
                                i15 = (536870912 & i23) == 0 ? r7.g(bArr2, iK, q7Var) : r7.h(bArr2, iK, q7Var);
                                unsafe2.putObject(obj2, j, q7Var.c);
                                i18 |= i25;
                                i17 = i7;
                                i16 = i5;
                            }
                            i8 = iK;
                            i4 = i8;
                            unsafe = unsafe2;
                            i6 = i7;
                            break;
                        case 9:
                            q7Var = q7Var;
                            i7 = iR;
                            i5 = i21;
                            if (i22 == 2) {
                                iD = r7.d(oaVar.n(i7), bArr2, iK, i12, q7Var);
                                Object object = unsafe2.getObject(obj2, j);
                                if (object == null) {
                                    unsafe2.putObject(obj2, j, q7Var.c);
                                } else {
                                    unsafe2.putObject(obj2, j, m9.g(object, q7Var.c));
                                }
                                i18 |= i25;
                                i15 = iD;
                                i17 = i7;
                                i16 = i5;
                            }
                            i8 = iK;
                            i4 = i8;
                            unsafe = unsafe2;
                            i6 = i7;
                            break;
                        case 10:
                            q7Var = q7Var;
                            i7 = iR;
                            i5 = i21;
                            if (i22 == 2) {
                                iD = r7.a(bArr2, iK, q7Var);
                                unsafe2.putObject(obj2, j, q7Var.c);
                                i18 |= i25;
                                i15 = iD;
                                i17 = i7;
                                i16 = i5;
                            }
                            i8 = iK;
                            i4 = i8;
                            unsafe = unsafe2;
                            i6 = i7;
                            break;
                        case 12:
                            q7Var = q7Var;
                            i7 = iR;
                            i5 = i21;
                            if (i22 == 0) {
                                iD = r7.j(bArr2, iK, q7Var);
                                unsafe2.putInt(obj2, j, q7Var.a);
                                i18 |= i25;
                                i15 = iD;
                                i17 = i7;
                                i16 = i5;
                            }
                            i8 = iK;
                            i4 = i8;
                            unsafe = unsafe2;
                            i6 = i7;
                            break;
                        case 15:
                            q7Var = q7Var;
                            i7 = iR;
                            i5 = i21;
                            if (i22 == 0) {
                                iD = r7.j(bArr2, iK, q7Var);
                                unsafe2.putInt(obj2, j, i8.a(q7Var.a));
                                i18 |= i25;
                                i15 = iD;
                                i17 = i7;
                                i16 = i5;
                            }
                            i8 = iK;
                            i4 = i8;
                            unsafe = unsafe2;
                            i6 = i7;
                            break;
                        case 16:
                            if (i22 != 0) {
                                i5 = i21;
                                i7 = iR;
                                i8 = iK;
                                i4 = i8;
                                unsafe = unsafe2;
                                i6 = i7;
                            } else {
                                q7Var = q7Var;
                                iM = r7.m(bArr2, iK, q7Var);
                                i7 = iR;
                                i5 = i21;
                                unsafe2.putLong(obj, j, i8.b(q7Var.b));
                                i18 |= i25;
                                i15 = iM;
                                i17 = i7;
                                i16 = i5;
                            }
                            break;
                        default:
                            i5 = i21;
                            i7 = iR;
                            i8 = iK;
                            i4 = i8;
                            unsafe = unsafe2;
                            i6 = i7;
                            break;
                    }
                    i14 = -1;
                    i13 = 1048575;
                } else {
                    q7Var = q7Var;
                    i7 = iR;
                    int i27 = iK;
                    i5 = i21;
                    if (iJ == 27) {
                        if (i22 == 2) {
                            l9 l9VarJ = (l9) unsafe2.getObject(obj2, j);
                            if (!l9VarJ.d()) {
                                int size = l9VarJ.size();
                                l9VarJ = l9VarJ.j(size == 0 ? 10 : size + size);
                                unsafe2.putObject(obj2, j, l9VarJ);
                            }
                            i15 = r7.e(oaVar.n(i7), i3, bArr, i27, i2, l9VarJ, q7Var);
                            i18 = i18;
                            i17 = i7;
                            i16 = i5;
                            i14 = -1;
                            i13 = 1048575;
                        } else {
                            i9 = i27;
                            i10 = i18;
                            i11 = i19;
                            unsafe = unsafe2;
                            i6 = i7;
                        }
                    } else if (iJ <= 49) {
                        i10 = i18;
                        i11 = i19;
                        unsafe = unsafe2;
                        i6 = i7;
                        i15 = P(obj, bArr, i27, i2, i3, i5, i22, i7, i23, iJ, j, q7Var);
                        if (i15 != i27) {
                            obj2 = obj;
                            bArr2 = bArr;
                            i12 = i2;
                            q7Var = q7Var;
                            i19 = i11;
                            i16 = i5;
                            i18 = i10;
                            i17 = i6;
                            unsafe2 = unsafe;
                            i14 = -1;
                            i13 = 1048575;
                            oaVar = this;
                        } else {
                            i4 = i15;
                            i19 = i11;
                            i18 = i10;
                        }
                    } else {
                        i9 = i27;
                        i10 = i18;
                        i11 = i19;
                        unsafe = unsafe2;
                        i6 = i7;
                        if (iJ != 50) {
                            i15 = N(obj, bArr, i9, i2, i3, i5, i22, i23, iJ, j, i6, q7Var);
                            if (i15 != i9) {
                                obj2 = obj;
                                bArr2 = bArr;
                                i12 = i2;
                                q7Var = q7Var;
                                i19 = i11;
                                i16 = i5;
                                i18 = i10;
                                i17 = i6;
                                unsafe2 = unsafe;
                                i14 = -1;
                                i13 = 1048575;
                                oaVar = this;
                            } else {
                                i4 = i15;
                                i19 = i11;
                                i18 = i10;
                            }
                        } else if (i22 == 2) {
                            i15 = M(obj, bArr, i9, i2, i6, j, q7Var);
                            if (i15 != i9) {
                                obj2 = obj;
                                bArr2 = bArr;
                                i12 = i2;
                                q7Var = q7Var;
                                i19 = i11;
                                i16 = i5;
                                i18 = i10;
                                i17 = i6;
                                unsafe2 = unsafe;
                                i14 = -1;
                                i13 = 1048575;
                                oaVar = this;
                            } else {
                                i4 = i15;
                                i19 = i11;
                                i18 = i10;
                            }
                        }
                    }
                    i4 = i9;
                    i19 = i11;
                    i18 = i10;
                }
            }
            i15 = r7.i(i3, bArr, i4, i2, E(obj), q7Var);
            oaVar = this;
            obj2 = obj;
            bArr2 = bArr;
            i12 = i2;
            q7Var = q7Var;
            i16 = i5;
            i17 = i6;
            unsafe2 = unsafe;
            i14 = -1;
            i13 = 1048575;
        }
        int i28 = i18;
        int i29 = i19;
        Unsafe unsafe3 = unsafe2;
        if (i29 != 1048575) {
            unsafe3.putInt(obj, i29, i28);
        }
        if (i15 == i2) {
            return i15;
        }
        throw o9.e();
    }

    private final int P(Object obj, byte[] bArr, int i, int i2, int i3, int i4, int i5, int i6, long j, int i7, long j3, q7 q7Var) throws o9 {
        int i8;
        int i9;
        int i10;
        int i11;
        int iJ;
        int iJ2 = i;
        Unsafe unsafe = q;
        l9 l9VarJ = (l9) unsafe.getObject(obj, j3);
        if (!l9VarJ.d()) {
            int size = l9VarJ.size();
            l9VarJ = l9VarJ.j(size == 0 ? 10 : size + size);
            unsafe.putObject(obj, j3, l9VarJ);
        }
        switch (i7) {
            case 18:
            case 35:
                if (i5 == 2) {
                    o8 o8Var = (o8) l9VarJ;
                    int iJ3 = r7.j(bArr, iJ2, q7Var);
                    int i12 = q7Var.a + iJ3;
                    while (iJ3 < i12) {
                        o8Var.f(Double.longBitsToDouble(r7.n(bArr, iJ3)));
                        iJ3 += 8;
                    }
                    if (iJ3 == i12) {
                        return iJ3;
                    }
                    throw o9.f();
                }
                if (i5 == 1) {
                    o8 o8Var2 = (o8) l9VarJ;
                    o8Var2.f(Double.longBitsToDouble(r7.n(bArr, i)));
                    while (true) {
                        i8 = iJ2 + 8;
                        if (i8 < i2) {
                            iJ2 = r7.j(bArr, i8, q7Var);
                            if (i3 == q7Var.a) {
                                o8Var2.f(Double.longBitsToDouble(r7.n(bArr, iJ2)));
                            }
                        }
                    }
                    return i8;
                }
                return iJ2;
            case 19:
            case 36:
                if (i5 == 2) {
                    y8 y8Var = (y8) l9VarJ;
                    int iJ4 = r7.j(bArr, iJ2, q7Var);
                    int i13 = q7Var.a + iJ4;
                    while (iJ4 < i13) {
                        y8Var.f(Float.intBitsToFloat(r7.b(bArr, iJ4)));
                        iJ4 += 4;
                    }
                    if (iJ4 == i13) {
                        return iJ4;
                    }
                    throw o9.f();
                }
                if (i5 == 5) {
                    y8 y8Var2 = (y8) l9VarJ;
                    y8Var2.f(Float.intBitsToFloat(r7.b(bArr, i)));
                    while (true) {
                        i9 = iJ2 + 4;
                        if (i9 < i2) {
                            iJ2 = r7.j(bArr, i9, q7Var);
                            if (i3 == q7Var.a) {
                                y8Var2.f(Float.intBitsToFloat(r7.b(bArr, iJ2)));
                            }
                        }
                    }
                    return i9;
                }
                return iJ2;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i5 == 2) {
                    aa aaVar = (aa) l9VarJ;
                    int iJ5 = r7.j(bArr, iJ2, q7Var);
                    int i14 = q7Var.a + iJ5;
                    while (iJ5 < i14) {
                        iJ5 = r7.m(bArr, iJ5, q7Var);
                        aaVar.h(q7Var.b);
                    }
                    if (iJ5 == i14) {
                        return iJ5;
                    }
                    throw o9.f();
                }
                if (i5 == 0) {
                    aa aaVar2 = (aa) l9VarJ;
                    int iM = r7.m(bArr, iJ2, q7Var);
                    aaVar2.h(q7Var.b);
                    while (iM < i2) {
                        int iJ6 = r7.j(bArr, iM, q7Var);
                        if (i3 != q7Var.a) {
                            return iM;
                        }
                        iM = r7.m(bArr, iJ6, q7Var);
                        aaVar2.h(q7Var.b);
                    }
                    return iM;
                }
                return iJ2;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i5 == 2) {
                    return r7.f(bArr, iJ2, l9VarJ, q7Var);
                }
                if (i5 == 0) {
                    return r7.l(i3, bArr, i, i2, l9VarJ, q7Var);
                }
                return iJ2;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i5 == 2) {
                    aa aaVar3 = (aa) l9VarJ;
                    int iJ7 = r7.j(bArr, iJ2, q7Var);
                    int i15 = q7Var.a + iJ7;
                    while (iJ7 < i15) {
                        aaVar3.h(r7.n(bArr, iJ7));
                        iJ7 += 8;
                    }
                    if (iJ7 == i15) {
                        return iJ7;
                    }
                    throw o9.f();
                }
                if (i5 == 1) {
                    aa aaVar4 = (aa) l9VarJ;
                    aaVar4.h(r7.n(bArr, i));
                    while (true) {
                        i10 = iJ2 + 8;
                        if (i10 < i2) {
                            iJ2 = r7.j(bArr, i10, q7Var);
                            if (i3 == q7Var.a) {
                                aaVar4.h(r7.n(bArr, iJ2));
                            }
                        }
                    }
                    return i10;
                }
                return iJ2;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i5 == 2) {
                    g9 g9Var = (g9) l9VarJ;
                    int iJ8 = r7.j(bArr, iJ2, q7Var);
                    int i16 = q7Var.a + iJ8;
                    while (iJ8 < i16) {
                        g9Var.i(r7.b(bArr, iJ8));
                        iJ8 += 4;
                    }
                    if (iJ8 == i16) {
                        return iJ8;
                    }
                    throw o9.f();
                }
                if (i5 == 5) {
                    g9 g9Var2 = (g9) l9VarJ;
                    g9Var2.i(r7.b(bArr, i));
                    while (true) {
                        i11 = iJ2 + 4;
                        if (i11 < i2) {
                            iJ2 = r7.j(bArr, i11, q7Var);
                            if (i3 == q7Var.a) {
                                g9Var2.i(r7.b(bArr, iJ2));
                            }
                        }
                    }
                    return i11;
                }
                return iJ2;
            case 25:
            case 42:
                if (i5 == 2) {
                    s7 s7Var = (s7) l9VarJ;
                    iJ = r7.j(bArr, iJ2, q7Var);
                    int i17 = q7Var.a + iJ;
                    while (iJ < i17) {
                        iJ = r7.m(bArr, iJ, q7Var);
                        s7Var.f(q7Var.b != 0);
                    }
                    if (iJ != i17) {
                        throw o9.f();
                    }
                    return iJ;
                }
                if (i5 == 0) {
                    s7 s7Var2 = (s7) l9VarJ;
                    int iM2 = r7.m(bArr, iJ2, q7Var);
                    s7Var2.f(q7Var.b != 0);
                    while (iM2 < i2) {
                        int iJ9 = r7.j(bArr, iM2, q7Var);
                        if (i3 != q7Var.a) {
                            return iM2;
                        }
                        iM2 = r7.m(bArr, iJ9, q7Var);
                        s7Var2.f(q7Var.b != 0);
                    }
                    return iM2;
                }
                return iJ2;
            case 26:
                if (i5 == 2) {
                    if ((j & 536870912) == 0) {
                        iJ2 = r7.j(bArr, iJ2, q7Var);
                        int i18 = q7Var.a;
                        if (i18 < 0) {
                            throw o9.d();
                        }
                        if (i18 == 0) {
                            l9VarJ.add(BuildConfig.FLAVOR);
                        } else {
                            l9VarJ.add(new String(bArr, iJ2, i18, m9.b));
                            iJ2 += i18;
                        }
                        while (iJ2 < i2) {
                            int iJ10 = r7.j(bArr, iJ2, q7Var);
                            if (i3 == q7Var.a) {
                                iJ2 = r7.j(bArr, iJ10, q7Var);
                                int i19 = q7Var.a;
                                if (i19 < 0) {
                                    throw o9.d();
                                }
                                if (i19 == 0) {
                                    l9VarJ.add(BuildConfig.FLAVOR);
                                } else {
                                    l9VarJ.add(new String(bArr, iJ2, i19, m9.b));
                                    iJ2 += i19;
                                }
                            }
                        }
                    } else {
                        iJ2 = r7.j(bArr, iJ2, q7Var);
                        int i20 = q7Var.a;
                        if (i20 < 0) {
                            throw o9.d();
                        }
                        if (i20 == 0) {
                            l9VarJ.add(BuildConfig.FLAVOR);
                        } else {
                            int i21 = iJ2 + i20;
                            if (!ec.f(bArr, iJ2, i21)) {
                                throw o9.c();
                            }
                            l9VarJ.add(new String(bArr, iJ2, i20, m9.b));
                            iJ2 = i21;
                        }
                        while (iJ2 < i2) {
                            int iJ11 = r7.j(bArr, iJ2, q7Var);
                            if (i3 == q7Var.a) {
                                iJ2 = r7.j(bArr, iJ11, q7Var);
                                int i22 = q7Var.a;
                                if (i22 < 0) {
                                    throw o9.d();
                                }
                                if (i22 == 0) {
                                    l9VarJ.add(BuildConfig.FLAVOR);
                                } else {
                                    int i23 = iJ2 + i22;
                                    if (!ec.f(bArr, iJ2, i23)) {
                                        throw o9.c();
                                    }
                                    l9VarJ.add(new String(bArr, iJ2, i22, m9.b));
                                    iJ2 = i23;
                                }
                            }
                        }
                    }
                }
                return iJ2;
            case 27:
                if (i5 == 2) {
                    return r7.e(n(i6), i3, bArr, i, i2, l9VarJ, q7Var);
                }
                return iJ2;
            case 28:
                if (i5 == 2) {
                    int iJ12 = r7.j(bArr, iJ2, q7Var);
                    int i24 = q7Var.a;
                    if (i24 < 0) {
                        throw o9.d();
                    }
                    if (i24 > bArr.length - iJ12) {
                        throw o9.f();
                    }
                    if (i24 == 0) {
                        l9VarJ.add(e8.b);
                    } else {
                        l9VarJ.add(e8.s(bArr, iJ12, i24));
                        iJ12 += i24;
                    }
                    while (iJ12 < i2) {
                        int iJ13 = r7.j(bArr, iJ12, q7Var);
                        if (i3 != q7Var.a) {
                            return iJ12;
                        }
                        iJ12 = r7.j(bArr, iJ13, q7Var);
                        int i25 = q7Var.a;
                        if (i25 < 0) {
                            throw o9.d();
                        }
                        if (i25 > bArr.length - iJ12) {
                            throw o9.f();
                        }
                        if (i25 == 0) {
                            l9VarJ.add(e8.b);
                        } else {
                            l9VarJ.add(e8.s(bArr, iJ12, i25));
                            iJ12 += i25;
                        }
                    }
                    return iJ12;
                }
                return iJ2;
            case 30:
            case 44:
                if (i5 != 2) {
                    if (i5 == 0) {
                        iJ = r7.l(i3, bArr, i, i2, l9VarJ, q7Var);
                    }
                    return iJ2;
                }
                iJ = r7.f(bArr, iJ2, l9VarJ, q7Var);
                f9 f9Var = (f9) obj;
                pb pbVar = f9Var.zzc;
                if (pbVar == pb.c()) {
                    pbVar = null;
                }
                Object objC = ya.c(i4, l9VarJ, m(i6), pbVar, this.l);
                if (objC != null) {
                    f9Var.zzc = (pb) objC;
                    return iJ;
                }
                return iJ;
            case 33:
            case 47:
                if (i5 == 2) {
                    g9 g9Var3 = (g9) l9VarJ;
                    int iJ14 = r7.j(bArr, iJ2, q7Var);
                    int i26 = q7Var.a + iJ14;
                    while (iJ14 < i26) {
                        iJ14 = r7.j(bArr, iJ14, q7Var);
                        g9Var3.i(i8.a(q7Var.a));
                    }
                    if (iJ14 == i26) {
                        return iJ14;
                    }
                    throw o9.f();
                }
                if (i5 == 0) {
                    g9 g9Var4 = (g9) l9VarJ;
                    int iJ15 = r7.j(bArr, iJ2, q7Var);
                    g9Var4.i(i8.a(q7Var.a));
                    while (iJ15 < i2) {
                        int iJ16 = r7.j(bArr, iJ15, q7Var);
                        if (i3 != q7Var.a) {
                            return iJ15;
                        }
                        iJ15 = r7.j(bArr, iJ16, q7Var);
                        g9Var4.i(i8.a(q7Var.a));
                    }
                    return iJ15;
                }
                return iJ2;
            case 34:
            case 48:
                if (i5 == 2) {
                    aa aaVar5 = (aa) l9VarJ;
                    int iJ17 = r7.j(bArr, iJ2, q7Var);
                    int i27 = q7Var.a + iJ17;
                    while (iJ17 < i27) {
                        iJ17 = r7.m(bArr, iJ17, q7Var);
                        aaVar5.h(i8.b(q7Var.b));
                    }
                    if (iJ17 == i27) {
                        return iJ17;
                    }
                    throw o9.f();
                }
                if (i5 == 0) {
                    aa aaVar6 = (aa) l9VarJ;
                    int iM3 = r7.m(bArr, iJ2, q7Var);
                    aaVar6.h(i8.b(q7Var.b));
                    while (iM3 < i2) {
                        int iJ18 = r7.j(bArr, iM3, q7Var);
                        if (i3 != q7Var.a) {
                            return iM3;
                        }
                        iM3 = r7.m(bArr, iJ18, q7Var);
                        aaVar6.h(i8.b(q7Var.b));
                    }
                    return iM3;
                }
                return iJ2;
            default:
                if (i5 == 3) {
                    wa waVarN = n(i6);
                    int i28 = (i3 & (-8)) | 4;
                    int iC = r7.c(waVarN, bArr, i, i2, i28, q7Var);
                    l9VarJ.add(q7Var.c);
                    while (iC < i2) {
                        int iJ19 = r7.j(bArr, iC, q7Var);
                        if (i3 != q7Var.a) {
                            return iC;
                        }
                        iC = r7.c(waVarN, bArr, iJ19, i2, i28, q7Var);
                        l9VarJ.add(q7Var.c);
                    }
                    return iC;
                }
                return iJ2;
        }
    }

    private static int j(int i) {
        return (i >>> 20) & 255;
    }

    private static final void C(int i, Object obj, hc hcVar) {
        if (obj instanceof String) {
            hcVar.g(i, (String) obj);
        } else {
            hcVar.q(i, (e8) obj);
        }
    }

    static pb E(Object obj) {
        f9 f9Var = (f9) obj;
        pb pbVar = f9Var.zzc;
        if (pbVar != pb.c()) {
            return pbVar;
        }
        pb pbVarE = pb.e();
        f9Var.zzc = pbVarE;
        return pbVarE;
    }

    static oa F(Class cls, ia iaVar, qa qaVar, y9 y9Var, ob obVar, s8 s8Var, ga gaVar) {
        if (iaVar instanceof va) {
            return G((va) iaVar, qaVar, y9Var, obVar, s8Var, gaVar);
        }
        throw null;
    }

    private final int K(Object obj) {
        int iA;
        int iA2;
        int iA3;
        int iB;
        int iA4;
        int iZ;
        int iA5;
        int iA6;
        int iH;
        int iA7;
        int iQ;
        int iD;
        int iA8;
        int i;
        Unsafe unsafe = q;
        int i2 = 0;
        for (int i3 = 0; i3 < this.a.length; i3 += 3) {
            int iK = k(i3);
            int iJ = j(iK);
            int i4 = this.a[i3];
            long j = iK & 1048575;
            if (iJ >= x8.V.b() && iJ <= x8.l0.b()) {
                int i5 = this.a[i3 + 2];
            }
            switch (iJ) {
                case 0:
                    if (x(obj, i3)) {
                        iA = m8.a(i4 << 3);
                        iQ = iA + 8;
                        i2 += iQ;
                    }
                    break;
                case 1:
                    if (x(obj, i3)) {
                        iA2 = m8.a(i4 << 3);
                        iQ = iA2 + 4;
                        i2 += iQ;
                    }
                    break;
                case 2:
                    if (x(obj, i3)) {
                        long jI = yb.i(obj, j);
                        iA3 = m8.a(i4 << 3);
                        iB = m8.b(jI);
                        i2 += iA3 + iB;
                    }
                    break;
                case 3:
                    if (x(obj, i3)) {
                        long jI2 = yb.i(obj, j);
                        iA3 = m8.a(i4 << 3);
                        iB = m8.b(jI2);
                        i2 += iA3 + iB;
                    }
                    break;
                case 4:
                    if (x(obj, i3)) {
                        int iH2 = yb.h(obj, j);
                        iA4 = m8.a(i4 << 3);
                        iZ = m8.z(iH2);
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 5:
                    if (x(obj, i3)) {
                        iA = m8.a(i4 << 3);
                        iQ = iA + 8;
                        i2 += iQ;
                    }
                    break;
                case 6:
                    if (x(obj, i3)) {
                        iA2 = m8.a(i4 << 3);
                        iQ = iA2 + 4;
                        i2 += iQ;
                    }
                    break;
                case 7:
                    if (x(obj, i3)) {
                        iA5 = m8.a(i4 << 3);
                        iQ = iA5 + 1;
                        i2 += iQ;
                    }
                    break;
                case 8:
                    if (x(obj, i3)) {
                        Object objK = yb.k(obj, j);
                        if (objK instanceof e8) {
                            iA6 = m8.a(i4 << 3);
                            iH = ((e8) objK).h();
                            iA7 = m8.a(iH);
                            i = iA6 + iA7 + iH;
                            i2 += i;
                        } else {
                            iA4 = m8.a(i4 << 3);
                            iZ = m8.C((String) objK);
                            i = iA4 + iZ;
                            i2 += i;
                        }
                    }
                    break;
                case 9:
                    if (x(obj, i3)) {
                        iQ = ya.Q(i4, yb.k(obj, j), n(i3));
                        i2 += iQ;
                    }
                    break;
                case 10:
                    if (x(obj, i3)) {
                        e8 e8Var = (e8) yb.k(obj, j);
                        iA6 = m8.a(i4 << 3);
                        iH = e8Var.h();
                        iA7 = m8.a(iH);
                        i = iA6 + iA7 + iH;
                        i2 += i;
                    }
                    break;
                case 11:
                    if (x(obj, i3)) {
                        int iH3 = yb.h(obj, j);
                        iA4 = m8.a(i4 << 3);
                        iZ = m8.a(iH3);
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 12:
                    if (x(obj, i3)) {
                        int iH4 = yb.h(obj, j);
                        iA4 = m8.a(i4 << 3);
                        iZ = m8.z(iH4);
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 13:
                    if (x(obj, i3)) {
                        iA2 = m8.a(i4 << 3);
                        iQ = iA2 + 4;
                        i2 += iQ;
                    }
                    break;
                case 14:
                    if (x(obj, i3)) {
                        iA = m8.a(i4 << 3);
                        iQ = iA + 8;
                        i2 += iQ;
                    }
                    break;
                case 15:
                    if (x(obj, i3)) {
                        int iH5 = yb.h(obj, j);
                        iA4 = m8.a(i4 << 3);
                        iZ = m8.a((iH5 >> 31) ^ (iH5 + iH5));
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 16:
                    if (x(obj, i3)) {
                        long jI3 = yb.i(obj, j);
                        iA4 = m8.a(i4 << 3);
                        iZ = m8.b((jI3 >> 63) ^ (jI3 + jI3));
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 17:
                    if (x(obj, i3)) {
                        iQ = m8.y(i4, (la) yb.k(obj, j), n(i3));
                        i2 += iQ;
                    }
                    break;
                case 18:
                    iQ = ya.J(i4, (List) yb.k(obj, j), false);
                    i2 += iQ;
                    break;
                case 19:
                    iQ = ya.H(i4, (List) yb.k(obj, j), false);
                    i2 += iQ;
                    break;
                case 20:
                    iQ = ya.O(i4, (List) yb.k(obj, j), false);
                    i2 += iQ;
                    break;
                case 21:
                    iQ = ya.Z(i4, (List) yb.k(obj, j), false);
                    i2 += iQ;
                    break;
                case 22:
                    iQ = ya.M(i4, (List) yb.k(obj, j), false);
                    i2 += iQ;
                    break;
                case 23:
                    iQ = ya.J(i4, (List) yb.k(obj, j), false);
                    i2 += iQ;
                    break;
                case 24:
                    iQ = ya.H(i4, (List) yb.k(obj, j), false);
                    i2 += iQ;
                    break;
                case 25:
                    iQ = ya.A(i4, (List) yb.k(obj, j), false);
                    i2 += iQ;
                    break;
                case 26:
                    iQ = ya.W(i4, (List) yb.k(obj, j));
                    i2 += iQ;
                    break;
                case 27:
                    iQ = ya.R(i4, (List) yb.k(obj, j), n(i3));
                    i2 += iQ;
                    break;
                case 28:
                    iQ = ya.E(i4, (List) yb.k(obj, j));
                    i2 += iQ;
                    break;
                case 29:
                    iQ = ya.X(i4, (List) yb.k(obj, j), false);
                    i2 += iQ;
                    break;
                case 30:
                    iQ = ya.F(i4, (List) yb.k(obj, j), false);
                    i2 += iQ;
                    break;
                case 31:
                    iQ = ya.H(i4, (List) yb.k(obj, j), false);
                    i2 += iQ;
                    break;
                case 32:
                    iQ = ya.J(i4, (List) yb.k(obj, j), false);
                    i2 += iQ;
                    break;
                case 33:
                    iQ = ya.S(i4, (List) yb.k(obj, j), false);
                    i2 += iQ;
                    break;
                case 34:
                    iQ = ya.U(i4, (List) yb.k(obj, j), false);
                    i2 += iQ;
                    break;
                case 35:
                    iZ = ya.K((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        iD = m8.D(i4);
                        iA8 = m8.a(iZ);
                        iA4 = iD + iA8;
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 36:
                    iZ = ya.I((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        iD = m8.D(i4);
                        iA8 = m8.a(iZ);
                        iA4 = iD + iA8;
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 37:
                    iZ = ya.P((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        iD = m8.D(i4);
                        iA8 = m8.a(iZ);
                        iA4 = iD + iA8;
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 38:
                    iZ = ya.a0((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        iD = m8.D(i4);
                        iA8 = m8.a(iZ);
                        iA4 = iD + iA8;
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 39:
                    iZ = ya.N((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        iD = m8.D(i4);
                        iA8 = m8.a(iZ);
                        iA4 = iD + iA8;
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 40:
                    iZ = ya.K((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        iD = m8.D(i4);
                        iA8 = m8.a(iZ);
                        iA4 = iD + iA8;
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 41:
                    iZ = ya.I((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        iD = m8.D(i4);
                        iA8 = m8.a(iZ);
                        iA4 = iD + iA8;
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 42:
                    iZ = ya.D((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        iD = m8.D(i4);
                        iA8 = m8.a(iZ);
                        iA4 = iD + iA8;
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 43:
                    iZ = ya.Y((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        iD = m8.D(i4);
                        iA8 = m8.a(iZ);
                        iA4 = iD + iA8;
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 44:
                    iZ = ya.G((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        iD = m8.D(i4);
                        iA8 = m8.a(iZ);
                        iA4 = iD + iA8;
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 45:
                    iZ = ya.I((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        iD = m8.D(i4);
                        iA8 = m8.a(iZ);
                        iA4 = iD + iA8;
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 46:
                    iZ = ya.K((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        iD = m8.D(i4);
                        iA8 = m8.a(iZ);
                        iA4 = iD + iA8;
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 47:
                    iZ = ya.T((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        iD = m8.D(i4);
                        iA8 = m8.a(iZ);
                        iA4 = iD + iA8;
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 48:
                    iZ = ya.V((List) unsafe.getObject(obj, j));
                    if (iZ > 0) {
                        iD = m8.D(i4);
                        iA8 = m8.a(iZ);
                        iA4 = iD + iA8;
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 49:
                    iQ = ya.L(i4, (List) yb.k(obj, j), n(i3));
                    i2 += iQ;
                    break;
                case 50:
                    ga.a(i4, yb.k(obj, j), o(i3));
                    break;
                case 51:
                    if (A(obj, i4, i3)) {
                        iA = m8.a(i4 << 3);
                        iQ = iA + 8;
                        i2 += iQ;
                    }
                    break;
                case 52:
                    if (A(obj, i4, i3)) {
                        iA2 = m8.a(i4 << 3);
                        iQ = iA2 + 4;
                        i2 += iQ;
                    }
                    break;
                case 53:
                    if (A(obj, i4, i3)) {
                        long jL = l(obj, j);
                        iA3 = m8.a(i4 << 3);
                        iB = m8.b(jL);
                        i2 += iA3 + iB;
                    }
                    break;
                case 54:
                    if (A(obj, i4, i3)) {
                        long jL2 = l(obj, j);
                        iA3 = m8.a(i4 << 3);
                        iB = m8.b(jL2);
                        i2 += iA3 + iB;
                    }
                    break;
                case 55:
                    if (A(obj, i4, i3)) {
                        int iL = L(obj, j);
                        iA4 = m8.a(i4 << 3);
                        iZ = m8.z(iL);
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 56:
                    if (A(obj, i4, i3)) {
                        iA = m8.a(i4 << 3);
                        iQ = iA + 8;
                        i2 += iQ;
                    }
                    break;
                case 57:
                    if (A(obj, i4, i3)) {
                        iA2 = m8.a(i4 << 3);
                        iQ = iA2 + 4;
                        i2 += iQ;
                    }
                    break;
                case 58:
                    if (A(obj, i4, i3)) {
                        iA5 = m8.a(i4 << 3);
                        iQ = iA5 + 1;
                        i2 += iQ;
                    }
                    break;
                case 59:
                    if (A(obj, i4, i3)) {
                        Object objK2 = yb.k(obj, j);
                        if (objK2 instanceof e8) {
                            iA6 = m8.a(i4 << 3);
                            iH = ((e8) objK2).h();
                            iA7 = m8.a(iH);
                            i = iA6 + iA7 + iH;
                            i2 += i;
                        } else {
                            iA4 = m8.a(i4 << 3);
                            iZ = m8.C((String) objK2);
                            i = iA4 + iZ;
                            i2 += i;
                        }
                    }
                    break;
                case 60:
                    if (A(obj, i4, i3)) {
                        iQ = ya.Q(i4, yb.k(obj, j), n(i3));
                        i2 += iQ;
                    }
                    break;
                case 61:
                    if (A(obj, i4, i3)) {
                        e8 e8Var2 = (e8) yb.k(obj, j);
                        iA6 = m8.a(i4 << 3);
                        iH = e8Var2.h();
                        iA7 = m8.a(iH);
                        i = iA6 + iA7 + iH;
                        i2 += i;
                    }
                    break;
                case 62:
                    if (A(obj, i4, i3)) {
                        int iL2 = L(obj, j);
                        iA4 = m8.a(i4 << 3);
                        iZ = m8.a(iL2);
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 63:
                    if (A(obj, i4, i3)) {
                        int iL3 = L(obj, j);
                        iA4 = m8.a(i4 << 3);
                        iZ = m8.z(iL3);
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 64:
                    if (A(obj, i4, i3)) {
                        iA2 = m8.a(i4 << 3);
                        iQ = iA2 + 4;
                        i2 += iQ;
                    }
                    break;
                case 65:
                    if (A(obj, i4, i3)) {
                        iA = m8.a(i4 << 3);
                        iQ = iA + 8;
                        i2 += iQ;
                    }
                    break;
                case 66:
                    if (A(obj, i4, i3)) {
                        int iL4 = L(obj, j);
                        iA4 = m8.a(i4 << 3);
                        iZ = m8.a((iL4 >> 31) ^ (iL4 + iL4));
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 67:
                    if (A(obj, i4, i3)) {
                        long jL3 = l(obj, j);
                        iA4 = m8.a(i4 << 3);
                        iZ = m8.b((jL3 >> 63) ^ (jL3 + jL3));
                        i = iA4 + iZ;
                        i2 += i;
                    }
                    break;
                case 68:
                    if (A(obj, i4, i3)) {
                        iQ = m8.y(i4, (la) yb.k(obj, j), n(i3));
                        i2 += iQ;
                    }
                    break;
            }
        }
        ob obVar = this.l;
        return i2 + obVar.a(obVar.c(obj));
    }

    private final int M(Object obj, byte[] bArr, int i, int i2, int i3, long j, q7 q7Var) {
        Unsafe unsafe = q;
        Object objO = o(i3);
        Object object = unsafe.getObject(obj, j);
        if (!((fa) object).e()) {
            fa faVarB = fa.a().b();
            ga.b(faVarB, object);
            unsafe.putObject(obj, j, faVarB);
        }
        throw null;
    }

    private final int Q(int i) {
        if (i < this.c || i > this.d) {
            return -1;
        }
        return T(i, 0);
    }

    private final int R(int i, int i2) {
        if (i < this.c || i > this.d) {
            return -1;
        }
        return T(i, i2);
    }

    private final int S(int i) {
        return this.a[i + 2];
    }

    private final int T(int i, int i2) {
        int length = (this.a.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = this.a[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    private final int k(int i) {
        return this.a[i + 1];
    }

    private final i9 m(int i) {
        int i2 = i / 3;
        return (i9) this.b[i2 + i2 + 1];
    }

    private final wa n(int i) {
        int i2 = i / 3;
        int i3 = i2 + i2;
        wa waVar = (wa) this.b[i3];
        if (waVar != null) {
            return waVar;
        }
        wa waVarB = ta.a().b((Class) this.b[i3 + 1]);
        this.b[i3] = waVarB;
        return waVarB;
    }

    private final Object o(int i) {
        int i2 = i / 3;
        return this.b[i2 + i2];
    }

    private final void u(Object obj, hc hcVar) {
        int i;
        if (this.f) {
            this.m.a(obj);
            throw null;
        }
        int length = this.a.length;
        Unsafe unsafe = q;
        int i2 = 1048575;
        int i3 = 0;
        int i4 = 0;
        int i5 = 1048575;
        while (i3 < length) {
            int iK = k(i3);
            int[] iArr = this.a;
            int i6 = iArr[i3];
            int iJ = j(iK);
            if (iJ <= 17) {
                int i7 = iArr[i3 + 2];
                int i8 = i7 & i2;
                if (i8 != i5) {
                    i4 = unsafe.getInt(obj, i8);
                    i5 = i8;
                }
                i = 1 << (i7 >>> 20);
            } else {
                i = 0;
            }
            long j = iK & i2;
            switch (iJ) {
                case 0:
                    if ((i4 & i) != 0) {
                        hcVar.s(i6, yb.f(obj, j));
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 1:
                    if ((i4 & i) != 0) {
                        hcVar.v(i6, yb.g(obj, j));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 2:
                    if ((i4 & i) != 0) {
                        hcVar.h(i6, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 3:
                    if ((i4 & i) != 0) {
                        hcVar.C(i6, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 4:
                    if ((i4 & i) != 0) {
                        hcVar.p(i6, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 5:
                    if ((i4 & i) != 0) {
                        hcVar.G(i6, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 6:
                    if ((i4 & i) != 0) {
                        hcVar.d(i6, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 7:
                    if ((i4 & i) != 0) {
                        hcVar.e(i6, yb.B(obj, j));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 8:
                    if ((i4 & i) != 0) {
                        C(i6, unsafe.getObject(obj, j), hcVar);
                    } else {
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 9:
                    if ((i4 & i) != 0) {
                        hcVar.F(i6, unsafe.getObject(obj, j), n(i3));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 10:
                    if ((i4 & i) != 0) {
                        hcVar.q(i6, (e8) unsafe.getObject(obj, j));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 11:
                    if ((i4 & i) != 0) {
                        hcVar.a(i6, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 12:
                    if ((i4 & i) != 0) {
                        hcVar.n(i6, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 13:
                    if ((i4 & i) != 0) {
                        hcVar.u(i6, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 14:
                    if ((i4 & i) != 0) {
                        hcVar.j(i6, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 15:
                    if ((i4 & i) != 0) {
                        hcVar.f(i6, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 16:
                    if ((i4 & i) != 0) {
                        hcVar.I(i6, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 17:
                    if ((i4 & i) != 0) {
                        hcVar.y(i6, unsafe.getObject(obj, j), n(i3));
                    } else {
                        continue;
                    }
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 18:
                    ya.j(this.a[i3], (List) unsafe.getObject(obj, j), hcVar, false);
                    continue;
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 19:
                    ya.n(this.a[i3], (List) unsafe.getObject(obj, j), hcVar, false);
                    continue;
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 20:
                    ya.q(this.a[i3], (List) unsafe.getObject(obj, j), hcVar, false);
                    continue;
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 21:
                    ya.y(this.a[i3], (List) unsafe.getObject(obj, j), hcVar, false);
                    continue;
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 22:
                    ya.p(this.a[i3], (List) unsafe.getObject(obj, j), hcVar, false);
                    continue;
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 23:
                    ya.m(this.a[i3], (List) unsafe.getObject(obj, j), hcVar, false);
                    continue;
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 24:
                    ya.l(this.a[i3], (List) unsafe.getObject(obj, j), hcVar, false);
                    continue;
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 25:
                    ya.h(this.a[i3], (List) unsafe.getObject(obj, j), hcVar, false);
                    continue;
                    i3 += 3;
                    i2 = 1048575;
                    break;
                case 26:
                    ya.w(this.a[i3], (List) unsafe.getObject(obj, j), hcVar);
                    break;
                case 27:
                    ya.r(this.a[i3], (List) unsafe.getObject(obj, j), hcVar, n(i3));
                    break;
                case 28:
                    ya.i(this.a[i3], (List) unsafe.getObject(obj, j), hcVar);
                    break;
                case 29:
                    ya.x(this.a[i3], (List) unsafe.getObject(obj, j), hcVar, false);
                    break;
                case 30:
                    ya.k(this.a[i3], (List) unsafe.getObject(obj, j), hcVar, false);
                    break;
                case 31:
                    ya.s(this.a[i3], (List) unsafe.getObject(obj, j), hcVar, false);
                    break;
                case 32:
                    ya.t(this.a[i3], (List) unsafe.getObject(obj, j), hcVar, false);
                    break;
                case 33:
                    ya.u(this.a[i3], (List) unsafe.getObject(obj, j), hcVar, false);
                    break;
                case 34:
                    ya.v(this.a[i3], (List) unsafe.getObject(obj, j), hcVar, false);
                    break;
                case 35:
                    ya.j(this.a[i3], (List) unsafe.getObject(obj, j), hcVar, true);
                    break;
                case 36:
                    ya.n(this.a[i3], (List) unsafe.getObject(obj, j), hcVar, true);
                    break;
                case 37:
                    ya.q(this.a[i3], (List) unsafe.getObject(obj, j), hcVar, true);
                    break;
                case 38:
                    ya.y(this.a[i3], (List) unsafe.getObject(obj, j), hcVar, true);
                    break;
                case 39:
                    ya.p(this.a[i3], (List) unsafe.getObject(obj, j), hcVar, true);
                    break;
                case 40:
                    ya.m(this.a[i3], (List) unsafe.getObject(obj, j), hcVar, true);
                    break;
                case 41:
                    ya.l(this.a[i3], (List) unsafe.getObject(obj, j), hcVar, true);
                    break;
                case 42:
                    ya.h(this.a[i3], (List) unsafe.getObject(obj, j), hcVar, true);
                    break;
                case 43:
                    ya.x(this.a[i3], (List) unsafe.getObject(obj, j), hcVar, true);
                    break;
                case 44:
                    ya.k(this.a[i3], (List) unsafe.getObject(obj, j), hcVar, true);
                    break;
                case 45:
                    ya.s(this.a[i3], (List) unsafe.getObject(obj, j), hcVar, true);
                    break;
                case 46:
                    ya.t(this.a[i3], (List) unsafe.getObject(obj, j), hcVar, true);
                    break;
                case 47:
                    ya.u(this.a[i3], (List) unsafe.getObject(obj, j), hcVar, true);
                    break;
                case 48:
                    ya.v(this.a[i3], (List) unsafe.getObject(obj, j), hcVar, true);
                    break;
                case 49:
                    ya.o(this.a[i3], (List) unsafe.getObject(obj, j), hcVar, n(i3));
                    break;
                case 50:
                    v(hcVar, i6, unsafe.getObject(obj, j), i3);
                    break;
                case 51:
                    if (A(obj, i6, i3)) {
                        hcVar.s(i6, H(obj, j));
                    }
                    break;
                case 52:
                    if (A(obj, i6, i3)) {
                        hcVar.v(i6, I(obj, j));
                    }
                    break;
                case 53:
                    if (A(obj, i6, i3)) {
                        hcVar.h(i6, l(obj, j));
                    }
                    break;
                case 54:
                    if (A(obj, i6, i3)) {
                        hcVar.C(i6, l(obj, j));
                    }
                    break;
                case 55:
                    if (A(obj, i6, i3)) {
                        hcVar.p(i6, L(obj, j));
                    }
                    break;
                case 56:
                    if (A(obj, i6, i3)) {
                        hcVar.G(i6, l(obj, j));
                    }
                    break;
                case 57:
                    if (A(obj, i6, i3)) {
                        hcVar.d(i6, L(obj, j));
                    }
                    break;
                case 58:
                    if (A(obj, i6, i3)) {
                        hcVar.e(i6, B(obj, j));
                    }
                    break;
                case 59:
                    if (A(obj, i6, i3)) {
                        C(i6, unsafe.getObject(obj, j), hcVar);
                    }
                    break;
                case 60:
                    if (A(obj, i6, i3)) {
                        hcVar.F(i6, unsafe.getObject(obj, j), n(i3));
                    }
                    break;
                case 61:
                    if (A(obj, i6, i3)) {
                        hcVar.q(i6, (e8) unsafe.getObject(obj, j));
                    }
                    break;
                case 62:
                    if (A(obj, i6, i3)) {
                        hcVar.a(i6, L(obj, j));
                    }
                    break;
                case 63:
                    if (A(obj, i6, i3)) {
                        hcVar.n(i6, L(obj, j));
                    }
                    break;
                case 64:
                    if (A(obj, i6, i3)) {
                        hcVar.u(i6, L(obj, j));
                    }
                    break;
                case 65:
                    if (A(obj, i6, i3)) {
                        hcVar.j(i6, l(obj, j));
                    }
                    break;
                case 66:
                    if (A(obj, i6, i3)) {
                        hcVar.f(i6, L(obj, j));
                    }
                    break;
                case 67:
                    if (A(obj, i6, i3)) {
                        hcVar.I(i6, l(obj, j));
                    }
                    break;
                case 68:
                    if (A(obj, i6, i3)) {
                        hcVar.y(i6, unsafe.getObject(obj, j), n(i3));
                    }
                    break;
            }
            i3 += 3;
            i2 = 1048575;
        }
        ob obVar = this.l;
        obVar.i(obVar.c(obj), hcVar);
    }

    private final void v(hc hcVar, int i, Object obj, int i2) {
        if (obj == null) {
            return;
        }
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:117:0x036a */
    /* JADX WARN: Code duplicated, block: B:119:0x0384 */
    final int D(Object obj, byte[] bArr, int i, int i2, int i3, q7 q7Var) throws o9 {
        Unsafe unsafe;
        int i4;
        Object obj2;
        oa<T> oaVar;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        q7 q7Var2;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int iG;
        this = this;
        Object obj3 = obj;
        bArr = bArr;
        i2 = i2;
        i3 = i3;
        q7 q7Var3 = q7Var;
        Unsafe unsafe2 = q;
        int i19 = i;
        int i20 = 0;
        int i21 = -1;
        int i22 = 0;
        int i23 = 0;
        int i24 = 1048575;
        while (true) {
            if (i19 < i2) {
                int i25 = i19 + 1;
                byte b = bArr[i19];
                if (b < 0) {
                    int iK = r7.k(b, bArr, i25, q7Var3);
                    i5 = q7Var3.a;
                    i25 = iK;
                } else {
                    i5 = b;
                }
                int i26 = i5 >>> 3;
                int i27 = i5 & 7;
                int iR = i26 > i21 ? this.R(i26, i22 / 3) : this.Q(i26);
                if (iR == -1) {
                    i6 = i26;
                    i7 = i25;
                    i8 = i5;
                    i9 = i23;
                    unsafe = unsafe2;
                    i3 = i3;
                    i10 = 0;
                } else {
                    int[] iArr = this.a;
                    int i28 = iArr[iR + 1];
                    int iJ = j(i28);
                    int i29 = i25;
                    long j = i28 & 1048575;
                    if (iJ <= 17) {
                        int i30 = iArr[iR + 2];
                        int i31 = 1 << (i30 >>> 20);
                        int i32 = i30 & 1048575;
                        if (i32 != i24) {
                            if (i24 != 1048575) {
                                unsafe2.putInt(obj3, i24, i23);
                            }
                            i23 = unsafe2.getInt(obj3, i32);
                            i24 = i32;
                        } else {
                            i24 = i24;
                        }
                        int i33 = i23;
                        switch (iJ) {
                            case 0:
                                i13 = iR;
                                i14 = i26;
                                i15 = i29;
                                if (i27 == 1) {
                                    yb.t(obj3, j, Double.longBitsToDouble(r7.n(bArr, i15)));
                                    i19 = i15 + 8;
                                    i23 = i33 | i31;
                                    i21 = i14;
                                    i22 = i13;
                                    i20 = i5;
                                    i24 = i24;
                                    i2 = i2;
                                } else {
                                    i6 = i14;
                                    i9 = i33;
                                    unsafe = unsafe2;
                                    i7 = i15;
                                    i10 = i13;
                                    i8 = i5;
                                    i24 = i24;
                                }
                                break;
                            case 1:
                                i13 = iR;
                                i14 = i26;
                                i15 = i29;
                                if (i27 == 5) {
                                    yb.u(obj3, j, Float.intBitsToFloat(r7.b(bArr, i15)));
                                    i19 = i15 + 4;
                                    i23 = i33 | i31;
                                    i21 = i14;
                                    i22 = i13;
                                    i20 = i5;
                                    i24 = i24;
                                    i2 = i2;
                                } else {
                                    i6 = i14;
                                    i9 = i33;
                                    unsafe = unsafe2;
                                    i7 = i15;
                                    i10 = i13;
                                    i8 = i5;
                                    i24 = i24;
                                }
                                break;
                            case 2:
                            case 3:
                                i13 = iR;
                                i14 = i26;
                                i15 = i29;
                                if (i27 == 0) {
                                    int iM = r7.m(bArr, i15, q7Var3);
                                    unsafe2.putLong(obj, j, q7Var3.b);
                                    i23 = i33 | i31;
                                    i21 = i14;
                                    i19 = iM;
                                    i22 = i13;
                                    i20 = i5;
                                    i24 = i24;
                                    i2 = i2;
                                } else {
                                    i6 = i14;
                                    i9 = i33;
                                    unsafe = unsafe2;
                                    i7 = i15;
                                    i10 = i13;
                                    i8 = i5;
                                    i24 = i24;
                                }
                                break;
                            case 4:
                            case 11:
                                i13 = iR;
                                i14 = i26;
                                i15 = i29;
                                if (i27 == 0) {
                                    i19 = r7.j(bArr, i15, q7Var3);
                                    unsafe2.putInt(obj3, j, q7Var3.a);
                                    i23 = i33 | i31;
                                    i21 = i14;
                                    i22 = i13;
                                    i20 = i5;
                                    i24 = i24;
                                    i2 = i2;
                                } else {
                                    i6 = i14;
                                    i9 = i33;
                                    unsafe = unsafe2;
                                    i7 = i15;
                                    i10 = i13;
                                    i8 = i5;
                                    i24 = i24;
                                }
                                break;
                            case 5:
                            case 14:
                                i16 = iR;
                                i17 = i5;
                                i14 = i26;
                                i18 = i29;
                                if (i27 == 1) {
                                    i13 = i16;
                                    i5 = i17;
                                    i15 = i18;
                                    unsafe2.putLong(obj, j, r7.n(bArr, i18));
                                    i19 = i15 + 8;
                                    i23 = i33 | i31;
                                    i21 = i14;
                                    i22 = i13;
                                    i20 = i5;
                                    i24 = i24;
                                    i2 = i2;
                                } else {
                                    i13 = i16;
                                    i5 = i17;
                                    i15 = i18;
                                    i6 = i14;
                                    i9 = i33;
                                    unsafe = unsafe2;
                                    i7 = i15;
                                    i10 = i13;
                                    i8 = i5;
                                    i24 = i24;
                                }
                                break;
                            case 6:
                            case 13:
                                i16 = iR;
                                i17 = i5;
                                i14 = i26;
                                i18 = i29;
                                if (i27 == 5) {
                                    unsafe2.putInt(obj3, j, r7.b(bArr, i18));
                                    i19 = i18 + 4;
                                    i23 = i33 | i31;
                                    i21 = i14;
                                    i22 = i16;
                                    i20 = i17;
                                    i3 = i3;
                                } else {
                                    i13 = i16;
                                    i5 = i17;
                                    i15 = i18;
                                    i6 = i14;
                                    i9 = i33;
                                    unsafe = unsafe2;
                                    i7 = i15;
                                    i10 = i13;
                                    i8 = i5;
                                    i24 = i24;
                                }
                                break;
                            case 7:
                                i16 = iR;
                                i17 = i5;
                                i14 = i26;
                                i18 = i29;
                                if (i27 == 0) {
                                    i19 = r7.m(bArr, i18, q7Var3);
                                    yb.r(obj3, j, q7Var3.b != 0);
                                    i23 = i33 | i31;
                                    i21 = i14;
                                    i22 = i16;
                                    i20 = i17;
                                    i3 = i3;
                                } else {
                                    i13 = i16;
                                    i5 = i17;
                                    i15 = i18;
                                    i6 = i14;
                                    i9 = i33;
                                    unsafe = unsafe2;
                                    i7 = i15;
                                    i10 = i13;
                                    i8 = i5;
                                    i24 = i24;
                                }
                                break;
                            case 8:
                                i16 = iR;
                                i17 = i5;
                                i14 = i26;
                                i18 = i29;
                                if (i27 == 2) {
                                    iG = (536870912 & i28) == 0 ? r7.g(bArr, i18, q7Var3) : r7.h(bArr, i18, q7Var3);
                                    unsafe2.putObject(obj3, j, q7Var3.c);
                                    i23 = i33 | i31;
                                    i19 = iG;
                                    i22 = i16;
                                    i20 = i17;
                                    i21 = i14;
                                    i3 = i3;
                                } else {
                                    i13 = i16;
                                    i5 = i17;
                                    i15 = i18;
                                    i6 = i14;
                                    i9 = i33;
                                    unsafe = unsafe2;
                                    i7 = i15;
                                    i10 = i13;
                                    i8 = i5;
                                    i24 = i24;
                                }
                                break;
                            case 9:
                                i16 = iR;
                                i17 = i5;
                                i14 = i26;
                                i18 = i29;
                                if (i27 == 2) {
                                    iG = r7.d(this.n(i16), bArr, i18, i2, q7Var3);
                                    if ((i33 & i31) == 0) {
                                        unsafe2.putObject(obj3, j, q7Var3.c);
                                    } else {
                                        unsafe2.putObject(obj3, j, m9.g(unsafe2.getObject(obj3, j), q7Var3.c));
                                    }
                                    i23 = i33 | i31;
                                    i19 = iG;
                                    i22 = i16;
                                    i20 = i17;
                                    i21 = i14;
                                    i3 = i3;
                                } else {
                                    i13 = i16;
                                    i5 = i17;
                                    i15 = i18;
                                    i6 = i14;
                                    i9 = i33;
                                    unsafe = unsafe2;
                                    i7 = i15;
                                    i10 = i13;
                                    i8 = i5;
                                    i24 = i24;
                                }
                                break;
                            case 10:
                                i16 = iR;
                                i17 = i5;
                                i14 = i26;
                                i18 = i29;
                                if (i27 == 2) {
                                    iG = r7.a(bArr, i18, q7Var3);
                                    unsafe2.putObject(obj3, j, q7Var3.c);
                                    i23 = i33 | i31;
                                    i19 = iG;
                                    i22 = i16;
                                    i20 = i17;
                                    i21 = i14;
                                    i3 = i3;
                                } else {
                                    i13 = i16;
                                    i5 = i17;
                                    i15 = i18;
                                    i6 = i14;
                                    i9 = i33;
                                    unsafe = unsafe2;
                                    i7 = i15;
                                    i10 = i13;
                                    i8 = i5;
                                    i24 = i24;
                                }
                                break;
                            case 12:
                                i16 = iR;
                                i17 = i5;
                                i14 = i26;
                                i18 = i29;
                                if (i27 == 0) {
                                    iG = r7.j(bArr, i18, q7Var3);
                                    int i34 = q7Var3.a;
                                    i9 i9VarM = this.m(i16);
                                    if (i9VarM == null || i9VarM.b(i34)) {
                                        unsafe2.putInt(obj3, j, i34);
                                        i23 = i33 | i31;
                                        i19 = iG;
                                        i22 = i16;
                                    } else {
                                        E(obj).h(i17, Long.valueOf(i34));
                                        i19 = iG;
                                        i22 = i16;
                                        i23 = i33;
                                    }
                                    i20 = i17;
                                    i21 = i14;
                                    i3 = i3;
                                } else {
                                    i13 = i16;
                                    i5 = i17;
                                    i15 = i18;
                                    i6 = i14;
                                    i9 = i33;
                                    unsafe = unsafe2;
                                    i7 = i15;
                                    i10 = i13;
                                    i8 = i5;
                                    i24 = i24;
                                }
                                break;
                            case 15:
                                i16 = iR;
                                i17 = i5;
                                i14 = i26;
                                i18 = i29;
                                if (i27 == 0) {
                                    i19 = r7.j(bArr, i18, q7Var3);
                                    unsafe2.putInt(obj3, j, i8.a(q7Var3.a));
                                    i23 = i33 | i31;
                                    i21 = i14;
                                    i22 = i16;
                                    i20 = i17;
                                    i3 = i3;
                                } else {
                                    i13 = i16;
                                    i5 = i17;
                                    i15 = i18;
                                    i6 = i14;
                                    i9 = i33;
                                    unsafe = unsafe2;
                                    i7 = i15;
                                    i10 = i13;
                                    i8 = i5;
                                    i24 = i24;
                                }
                                break;
                            case 16:
                                if (i27 == 0) {
                                    int iM2 = r7.m(bArr, i29, q7Var3);
                                    int i35 = iR;
                                    i17 = i5;
                                    unsafe2.putLong(obj, j, i8.b(q7Var3.b));
                                    i23 = i33 | i31;
                                    i21 = i26;
                                    i19 = iM2;
                                    i22 = i35;
                                    i20 = i17;
                                    i3 = i3;
                                } else {
                                    i14 = i26;
                                    i13 = iR;
                                    i15 = i29;
                                    i6 = i14;
                                    i9 = i33;
                                    unsafe = unsafe2;
                                    i7 = i15;
                                    i10 = i13;
                                    i8 = i5;
                                    i24 = i24;
                                }
                                break;
                            default:
                                i13 = iR;
                                i14 = i26;
                                i15 = i29;
                                if (i27 == 3) {
                                    i19 = r7.c(this.n(i13), bArr, i15, i2, (i14 << 3) | 4, q7Var);
                                    if ((i33 & i31) == 0) {
                                        unsafe2.putObject(obj3, j, q7Var3.c);
                                    } else {
                                        unsafe2.putObject(obj3, j, m9.g(unsafe2.getObject(obj3, j), q7Var3.c));
                                    }
                                    i23 = i33 | i31;
                                    i21 = i14;
                                    i22 = i13;
                                    i20 = i5;
                                    i24 = i24;
                                    i2 = i2;
                                } else {
                                    i6 = i14;
                                    i9 = i33;
                                    unsafe = unsafe2;
                                    i7 = i15;
                                    i10 = i13;
                                    i8 = i5;
                                    i24 = i24;
                                }
                                break;
                        }
                    } else {
                        int i36 = iR;
                        i5 = i5;
                        if (iJ != 27) {
                            i9 = i23;
                            i24 = i24;
                            if (iJ <= 49) {
                                i6 = i26;
                                unsafe = unsafe2;
                                i10 = i36;
                                i19 = P(obj, bArr, i29, i2, i5, i6, i27, i36, i28, iJ, j, q7Var);
                                if (i19 != i29) {
                                    obj3 = obj;
                                    i3 = i3;
                                    q7Var3 = q7Var;
                                    i20 = i5;
                                    i22 = i10;
                                    i23 = i9;
                                    i21 = i6;
                                    i24 = i24;
                                } else {
                                    i7 = i19;
                                    i8 = i5;
                                    i24 = i24;
                                    i3 = i3;
                                }
                                unsafe2 = unsafe;
                            } else {
                                i6 = i26;
                                unsafe = unsafe2;
                                i12 = i29;
                                i10 = i36;
                                if (iJ != 50) {
                                    i19 = N(obj, bArr, i12, i2, i5, i6, i27, i28, iJ, j, i10, q7Var);
                                    if (i19 != i12) {
                                        obj3 = obj;
                                        i3 = i3;
                                        q7Var3 = q7Var;
                                        i20 = i5;
                                        i22 = i10;
                                        i23 = i9;
                                        i21 = i6;
                                        i24 = i24;
                                    } else {
                                        i7 = i19;
                                        i8 = i5;
                                        i24 = i24;
                                        i3 = i3;
                                    }
                                    unsafe2 = unsafe;
                                } else if (i27 == 2) {
                                    i19 = M(obj, bArr, i12, i2, i10, j, q7Var);
                                    if (i19 != i12) {
                                        obj3 = obj;
                                        i3 = i3;
                                        q7Var3 = q7Var;
                                        i20 = i5;
                                        i22 = i10;
                                        i23 = i9;
                                        i21 = i6;
                                        i24 = i24;
                                    } else {
                                        i7 = i19;
                                        i8 = i5;
                                        i24 = i24;
                                        i3 = i3;
                                    }
                                    unsafe2 = unsafe;
                                }
                            }
                        } else if (i27 == 2) {
                            l9 l9VarJ = (l9) unsafe2.getObject(obj3, j);
                            if (!l9VarJ.d()) {
                                int size = l9VarJ.size();
                                l9VarJ = l9VarJ.j(size == 0 ? 10 : size + size);
                                unsafe2.putObject(obj3, j, l9VarJ);
                            }
                            i20 = i5;
                            i24 = i24;
                            i19 = r7.e(this.n(i36), i20, bArr, i29, i2, l9VarJ, q7Var);
                            i3 = i3;
                            i21 = i26;
                            i22 = i36;
                            i23 = i23;
                            i24 = i24;
                            i2 = i2;
                        } else {
                            i9 = i23;
                            i24 = i24;
                            i6 = i26;
                            unsafe = unsafe2;
                            i12 = i29;
                            i10 = i36;
                        }
                        i7 = i12;
                        i8 = i5;
                        i24 = i24;
                    }
                }
                if (i8 != i3 || i3 == 0) {
                    int i37 = i3;
                    if (this.f) {
                        q7Var2 = q7Var;
                        r8 r8Var = q7Var2.d;
                        if (r8Var != r8.c) {
                            i11 = i6;
                            if (r8Var.b(this.e, i11) != null) {
                                throw null;
                            }
                            i19 = r7.i(i8, bArr, i7, i2, E(obj), q7Var);
                            obj = obj;
                        }
                        i20 = i8;
                        i21 = i11;
                        obj3 = obj;
                        i22 = i10;
                        i23 = i9;
                        i3 = i37;
                        q7Var3 = q7Var2;
                        unsafe2 = unsafe;
                    } else {
                        q7Var2 = q7Var;
                    }
                    i11 = i6;
                    i19 = r7.i(i8, bArr, i7, i2, E(obj), q7Var);
                    i20 = i8;
                    i21 = i11;
                    obj3 = obj;
                    i22 = i10;
                    i23 = i9;
                    i3 = i37;
                    q7Var3 = q7Var2;
                    unsafe2 = unsafe;
                } else {
                    oaVar = this;
                    obj2 = obj;
                    i4 = i3;
                    i19 = i7;
                    i20 = i8;
                    i23 = i9;
                }
            } else {
                unsafe = unsafe2;
                i4 = i3;
                obj2 = obj3;
                oaVar = this;
            }
        }
        if (i24 != 1048575) {
            unsafe.putInt(obj2, i24, i23);
        }
        for (int i38 = oaVar.i; i38 < oaVar.j; i38++) {
            int i39 = oaVar.h[i38];
            int i40 = oaVar.a[i39];
            Object objK = yb.k(obj2, oaVar.k(i39) & 1048575);
            if (objK != null && oaVar.m(i39) != null) {
                throw null;
            }
        }
        if (i4 == 0) {
            if (i19 != i2) {
                throw o9.e();
            }
        } else if (i19 > i2 || i20 != i4) {
            throw o9.e();
        }
        return i19;
    }

    @Override // com.google.android.gms.internal.measurement.wa
    public final void a(Object obj) {
        int i;
        int i2 = this.i;
        while (true) {
            i = this.j;
            if (i2 >= i) {
                break;
            }
            long jK = k(this.h[i2]) & 1048575;
            Object objK = yb.k(obj, jK);
            if (objK != null) {
                ((fa) objK).c();
                yb.x(obj, jK, objK);
            }
            i2++;
        }
        int length = this.h.length;
        while (i < length) {
            this.k.a(obj, this.h[i]);
            i++;
        }
        this.l.g(obj);
        if (this.f) {
            this.m.b(obj);
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00a0 */
    /* JADX WARN: Code duplicated, block: B:44:0x00af */
    /* JADX WARN: Code duplicated, block: B:47:0x00ba */
    /* JADX WARN: Code duplicated, block: B:50:0x00c5 */
    /* JADX WARN: Code duplicated, block: B:67:0x00c4 */
    /* JADX WARN: Code duplicated, block: B:71:0x00e3 */
    @Override // com.google.android.gms.internal.measurement.wa
    public final boolean b(Object obj) {
        int i;
        int i2;
        List list;
        wa waVarN;
        int i3;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        while (i6 < this.i) {
            int i7 = this.h[i6];
            int i8 = this.a[i7];
            int iK = k(i7);
            int i9 = this.a[i7 + 2];
            int i10 = i9 & 1048575;
            int i11 = 1 << (i9 >>> 20);
            if (i10 != i4) {
                if (i10 != 1048575) {
                    i5 = q.getInt(obj, i10);
                }
                i2 = i5;
                i = i10;
            } else {
                i = i4;
                i2 = i5;
            }
            if ((268435456 & iK) != 0 && !y(obj, i7, i, i2, i11)) {
                return false;
            }
            int iJ = j(iK);
            if (iJ == 9 || iJ == 17) {
                if (y(obj, i7, i, i2, i11) && !z(obj, iK, n(i7))) {
                    return false;
                }
            } else if (iJ == 27) {
                list = (List) yb.k(obj, iK & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    waVarN = n(i7);
                    for (i3 = 0; i3 < list.size(); i3++) {
                        if (!waVarN.b(list.get(i3))) {
                            return false;
                        }
                    }
                }
            } else if (iJ == 60 || iJ == 68) {
                if (A(obj, i8, i7) && !z(obj, iK, n(i7))) {
                    return false;
                }
            } else if (iJ == 49) {
                list = (List) yb.k(obj, iK & 1048575);
                if (list.isEmpty()) {
                    waVarN = n(i7);
                    while (i3 < list.size()) {
                        if (!waVarN.b(list.get(i3))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (iJ == 50 && !((fa) yb.k(obj, iK & 1048575)).isEmpty()) {
                throw null;
            }
            i6++;
            i4 = i;
            i5 = i2;
        }
        if (!this.f) {
            return true;
        }
        this.m.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.wa
    public final int c(Object obj) {
        int i;
        int iC;
        int length = this.a.length;
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3 += 3) {
            int iK = k(i3);
            int i4 = this.a[i3];
            long j = 1048575 & iK;
            int iHashCode = 37;
            switch (j(iK)) {
                case 0:
                    i = i2 * 53;
                    iC = m9.c(Double.doubleToLongBits(yb.f(obj, j)));
                    i2 = i + iC;
                    break;
                case 1:
                    i = i2 * 53;
                    iC = Float.floatToIntBits(yb.g(obj, j));
                    i2 = i + iC;
                    break;
                case 2:
                    i = i2 * 53;
                    iC = m9.c(yb.i(obj, j));
                    i2 = i + iC;
                    break;
                case 3:
                    i = i2 * 53;
                    iC = m9.c(yb.i(obj, j));
                    i2 = i + iC;
                    break;
                case 4:
                    i = i2 * 53;
                    iC = yb.h(obj, j);
                    i2 = i + iC;
                    break;
                case 5:
                    i = i2 * 53;
                    iC = m9.c(yb.i(obj, j));
                    i2 = i + iC;
                    break;
                case 6:
                    i = i2 * 53;
                    iC = yb.h(obj, j);
                    i2 = i + iC;
                    break;
                case 7:
                    i = i2 * 53;
                    iC = m9.a(yb.B(obj, j));
                    i2 = i + iC;
                    break;
                case 8:
                    i = i2 * 53;
                    iC = ((String) yb.k(obj, j)).hashCode();
                    i2 = i + iC;
                    break;
                case 9:
                    Object objK = yb.k(obj, j);
                    if (objK != null) {
                        iHashCode = objK.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode;
                    break;
                case 10:
                    i = i2 * 53;
                    iC = yb.k(obj, j).hashCode();
                    i2 = i + iC;
                    break;
                case 11:
                    i = i2 * 53;
                    iC = yb.h(obj, j);
                    i2 = i + iC;
                    break;
                case 12:
                    i = i2 * 53;
                    iC = yb.h(obj, j);
                    i2 = i + iC;
                    break;
                case 13:
                    i = i2 * 53;
                    iC = yb.h(obj, j);
                    i2 = i + iC;
                    break;
                case 14:
                    i = i2 * 53;
                    iC = m9.c(yb.i(obj, j));
                    i2 = i + iC;
                    break;
                case 15:
                    i = i2 * 53;
                    iC = yb.h(obj, j);
                    i2 = i + iC;
                    break;
                case 16:
                    i = i2 * 53;
                    iC = m9.c(yb.i(obj, j));
                    i2 = i + iC;
                    break;
                case 17:
                    Object objK2 = yb.k(obj, j);
                    if (objK2 != null) {
                        iHashCode = objK2.hashCode();
                    }
                    i2 = (i2 * 53) + iHashCode;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i = i2 * 53;
                    iC = yb.k(obj, j).hashCode();
                    i2 = i + iC;
                    break;
                case 50:
                    i = i2 * 53;
                    iC = yb.k(obj, j).hashCode();
                    i2 = i + iC;
                    break;
                case 51:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = m9.c(Double.doubleToLongBits(H(obj, j)));
                        i2 = i + iC;
                    }
                    break;
                case 52:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = Float.floatToIntBits(I(obj, j));
                        i2 = i + iC;
                    }
                    break;
                case 53:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = m9.c(l(obj, j));
                        i2 = i + iC;
                    }
                    break;
                case 54:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = m9.c(l(obj, j));
                        i2 = i + iC;
                    }
                    break;
                case 55:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = L(obj, j);
                        i2 = i + iC;
                    }
                    break;
                case 56:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = m9.c(l(obj, j));
                        i2 = i + iC;
                    }
                    break;
                case 57:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = L(obj, j);
                        i2 = i + iC;
                    }
                    break;
                case 58:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = m9.a(B(obj, j));
                        i2 = i + iC;
                    }
                    break;
                case 59:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = ((String) yb.k(obj, j)).hashCode();
                        i2 = i + iC;
                    }
                    break;
                case 60:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = yb.k(obj, j).hashCode();
                        i2 = i + iC;
                    }
                    break;
                case 61:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = yb.k(obj, j).hashCode();
                        i2 = i + iC;
                    }
                    break;
                case 62:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = L(obj, j);
                        i2 = i + iC;
                    }
                    break;
                case 63:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = L(obj, j);
                        i2 = i + iC;
                    }
                    break;
                case 64:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = L(obj, j);
                        i2 = i + iC;
                    }
                    break;
                case 65:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = m9.c(l(obj, j));
                        i2 = i + iC;
                    }
                    break;
                case 66:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = L(obj, j);
                        i2 = i + iC;
                    }
                    break;
                case 67:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = m9.c(l(obj, j));
                        i2 = i + iC;
                    }
                    break;
                case 68:
                    if (A(obj, i4, i3)) {
                        i = i2 * 53;
                        iC = yb.k(obj, j).hashCode();
                        i2 = i + iC;
                    }
                    break;
            }
        }
        int iHashCode2 = (i2 * 53) + this.l.c(obj).hashCode();
        if (!this.f) {
            return iHashCode2;
        }
        this.m.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.wa
    public final void d(Object obj, hc hcVar) {
        if (!this.g) {
            u(obj, hcVar);
            return;
        }
        if (this.f) {
            this.m.a(obj);
            throw null;
        }
        int length = this.a.length;
        for (int i = 0; i < length; i += 3) {
            int iK = k(i);
            int i2 = this.a[i];
            switch (j(iK)) {
                case 0:
                    if (x(obj, i)) {
                        hcVar.s(i2, yb.f(obj, iK & 1048575));
                    }
                    break;
                case 1:
                    if (x(obj, i)) {
                        hcVar.v(i2, yb.g(obj, iK & 1048575));
                    }
                    break;
                case 2:
                    if (x(obj, i)) {
                        hcVar.h(i2, yb.i(obj, iK & 1048575));
                    }
                    break;
                case 3:
                    if (x(obj, i)) {
                        hcVar.C(i2, yb.i(obj, iK & 1048575));
                    }
                    break;
                case 4:
                    if (x(obj, i)) {
                        hcVar.p(i2, yb.h(obj, iK & 1048575));
                    }
                    break;
                case 5:
                    if (x(obj, i)) {
                        hcVar.G(i2, yb.i(obj, iK & 1048575));
                    }
                    break;
                case 6:
                    if (x(obj, i)) {
                        hcVar.d(i2, yb.h(obj, iK & 1048575));
                    }
                    break;
                case 7:
                    if (x(obj, i)) {
                        hcVar.e(i2, yb.B(obj, iK & 1048575));
                    }
                    break;
                case 8:
                    if (x(obj, i)) {
                        C(i2, yb.k(obj, iK & 1048575), hcVar);
                    }
                    break;
                case 9:
                    if (x(obj, i)) {
                        hcVar.F(i2, yb.k(obj, iK & 1048575), n(i));
                    }
                    break;
                case 10:
                    if (x(obj, i)) {
                        hcVar.q(i2, (e8) yb.k(obj, iK & 1048575));
                    }
                    break;
                case 11:
                    if (x(obj, i)) {
                        hcVar.a(i2, yb.h(obj, iK & 1048575));
                    }
                    break;
                case 12:
                    if (x(obj, i)) {
                        hcVar.n(i2, yb.h(obj, iK & 1048575));
                    }
                    break;
                case 13:
                    if (x(obj, i)) {
                        hcVar.u(i2, yb.h(obj, iK & 1048575));
                    }
                    break;
                case 14:
                    if (x(obj, i)) {
                        hcVar.j(i2, yb.i(obj, iK & 1048575));
                    }
                    break;
                case 15:
                    if (x(obj, i)) {
                        hcVar.f(i2, yb.h(obj, iK & 1048575));
                    }
                    break;
                case 16:
                    if (x(obj, i)) {
                        hcVar.I(i2, yb.i(obj, iK & 1048575));
                    }
                    break;
                case 17:
                    if (x(obj, i)) {
                        hcVar.y(i2, yb.k(obj, iK & 1048575), n(i));
                    }
                    break;
                case 18:
                    ya.j(i2, (List) yb.k(obj, iK & 1048575), hcVar, false);
                    break;
                case 19:
                    ya.n(i2, (List) yb.k(obj, iK & 1048575), hcVar, false);
                    break;
                case 20:
                    ya.q(i2, (List) yb.k(obj, iK & 1048575), hcVar, false);
                    break;
                case 21:
                    ya.y(i2, (List) yb.k(obj, iK & 1048575), hcVar, false);
                    break;
                case 22:
                    ya.p(i2, (List) yb.k(obj, iK & 1048575), hcVar, false);
                    break;
                case 23:
                    ya.m(i2, (List) yb.k(obj, iK & 1048575), hcVar, false);
                    break;
                case 24:
                    ya.l(i2, (List) yb.k(obj, iK & 1048575), hcVar, false);
                    break;
                case 25:
                    ya.h(i2, (List) yb.k(obj, iK & 1048575), hcVar, false);
                    break;
                case 26:
                    ya.w(i2, (List) yb.k(obj, iK & 1048575), hcVar);
                    break;
                case 27:
                    ya.r(i2, (List) yb.k(obj, iK & 1048575), hcVar, n(i));
                    break;
                case 28:
                    ya.i(i2, (List) yb.k(obj, iK & 1048575), hcVar);
                    break;
                case 29:
                    ya.x(i2, (List) yb.k(obj, iK & 1048575), hcVar, false);
                    break;
                case 30:
                    ya.k(i2, (List) yb.k(obj, iK & 1048575), hcVar, false);
                    break;
                case 31:
                    ya.s(i2, (List) yb.k(obj, iK & 1048575), hcVar, false);
                    break;
                case 32:
                    ya.t(i2, (List) yb.k(obj, iK & 1048575), hcVar, false);
                    break;
                case 33:
                    ya.u(i2, (List) yb.k(obj, iK & 1048575), hcVar, false);
                    break;
                case 34:
                    ya.v(i2, (List) yb.k(obj, iK & 1048575), hcVar, false);
                    break;
                case 35:
                    ya.j(i2, (List) yb.k(obj, iK & 1048575), hcVar, true);
                    break;
                case 36:
                    ya.n(i2, (List) yb.k(obj, iK & 1048575), hcVar, true);
                    break;
                case 37:
                    ya.q(i2, (List) yb.k(obj, iK & 1048575), hcVar, true);
                    break;
                case 38:
                    ya.y(i2, (List) yb.k(obj, iK & 1048575), hcVar, true);
                    break;
                case 39:
                    ya.p(i2, (List) yb.k(obj, iK & 1048575), hcVar, true);
                    break;
                case 40:
                    ya.m(i2, (List) yb.k(obj, iK & 1048575), hcVar, true);
                    break;
                case 41:
                    ya.l(i2, (List) yb.k(obj, iK & 1048575), hcVar, true);
                    break;
                case 42:
                    ya.h(i2, (List) yb.k(obj, iK & 1048575), hcVar, true);
                    break;
                case 43:
                    ya.x(i2, (List) yb.k(obj, iK & 1048575), hcVar, true);
                    break;
                case 44:
                    ya.k(i2, (List) yb.k(obj, iK & 1048575), hcVar, true);
                    break;
                case 45:
                    ya.s(i2, (List) yb.k(obj, iK & 1048575), hcVar, true);
                    break;
                case 46:
                    ya.t(i2, (List) yb.k(obj, iK & 1048575), hcVar, true);
                    break;
                case 47:
                    ya.u(i2, (List) yb.k(obj, iK & 1048575), hcVar, true);
                    break;
                case 48:
                    ya.v(i2, (List) yb.k(obj, iK & 1048575), hcVar, true);
                    break;
                case 49:
                    ya.o(i2, (List) yb.k(obj, iK & 1048575), hcVar, n(i));
                    break;
                case 50:
                    v(hcVar, i2, yb.k(obj, iK & 1048575), i);
                    break;
                case 51:
                    if (A(obj, i2, i)) {
                        hcVar.s(i2, H(obj, iK & 1048575));
                    }
                    break;
                case 52:
                    if (A(obj, i2, i)) {
                        hcVar.v(i2, I(obj, iK & 1048575));
                    }
                    break;
                case 53:
                    if (A(obj, i2, i)) {
                        hcVar.h(i2, l(obj, iK & 1048575));
                    }
                    break;
                case 54:
                    if (A(obj, i2, i)) {
                        hcVar.C(i2, l(obj, iK & 1048575));
                    }
                    break;
                case 55:
                    if (A(obj, i2, i)) {
                        hcVar.p(i2, L(obj, iK & 1048575));
                    }
                    break;
                case 56:
                    if (A(obj, i2, i)) {
                        hcVar.G(i2, l(obj, iK & 1048575));
                    }
                    break;
                case 57:
                    if (A(obj, i2, i)) {
                        hcVar.d(i2, L(obj, iK & 1048575));
                    }
                    break;
                case 58:
                    if (A(obj, i2, i)) {
                        hcVar.e(i2, B(obj, iK & 1048575));
                    }
                    break;
                case 59:
                    if (A(obj, i2, i)) {
                        C(i2, yb.k(obj, iK & 1048575), hcVar);
                    }
                    break;
                case 60:
                    if (A(obj, i2, i)) {
                        hcVar.F(i2, yb.k(obj, iK & 1048575), n(i));
                    }
                    break;
                case 61:
                    if (A(obj, i2, i)) {
                        hcVar.q(i2, (e8) yb.k(obj, iK & 1048575));
                    }
                    break;
                case 62:
                    if (A(obj, i2, i)) {
                        hcVar.a(i2, L(obj, iK & 1048575));
                    }
                    break;
                case 63:
                    if (A(obj, i2, i)) {
                        hcVar.n(i2, L(obj, iK & 1048575));
                    }
                    break;
                case 64:
                    if (A(obj, i2, i)) {
                        hcVar.u(i2, L(obj, iK & 1048575));
                    }
                    break;
                case 65:
                    if (A(obj, i2, i)) {
                        hcVar.j(i2, l(obj, iK & 1048575));
                    }
                    break;
                case 66:
                    if (A(obj, i2, i)) {
                        hcVar.f(i2, L(obj, iK & 1048575));
                    }
                    break;
                case 67:
                    if (A(obj, i2, i)) {
                        hcVar.I(i2, l(obj, iK & 1048575));
                    }
                    break;
                case 68:
                    if (A(obj, i2, i)) {
                        hcVar.y(i2, yb.k(obj, iK & 1048575), n(i));
                    }
                    break;
            }
        }
        ob obVar = this.l;
        obVar.i(obVar.c(obj), hcVar);
    }

    @Override // com.google.android.gms.internal.measurement.wa
    public final int e(Object obj) {
        return this.g ? K(obj) : J(obj);
    }

    @Override // com.google.android.gms.internal.measurement.wa
    public final Object g() {
        return ((f9) this.e).w(4, null, null);
    }

    @Override // com.google.android.gms.internal.measurement.wa
    public final void h(Object obj, byte[] bArr, int i, int i2, q7 q7Var) throws o9 {
        if (this.g) {
            O(obj, bArr, i, i2, q7Var);
        } else {
            D(obj, bArr, i, i2, 0, q7Var);
        }
    }

    @Override // com.google.android.gms.internal.measurement.wa
    public final boolean i(Object obj, Object obj2) {
        boolean z;
        int length = this.a.length;
        for (int i = 0; i < length; i += 3) {
            int iK = k(i);
            long j = iK & 1048575;
            switch (j(iK)) {
                case 0:
                    if (!w(obj, obj2, i) || Double.doubleToLongBits(yb.f(obj, j)) != Double.doubleToLongBits(yb.f(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 1:
                    if (!w(obj, obj2, i) || Float.floatToIntBits(yb.g(obj, j)) != Float.floatToIntBits(yb.g(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 2:
                    if (!w(obj, obj2, i) || yb.i(obj, j) != yb.i(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 3:
                    if (!w(obj, obj2, i) || yb.i(obj, j) != yb.i(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 4:
                    if (!w(obj, obj2, i) || yb.h(obj, j) != yb.h(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 5:
                    if (!w(obj, obj2, i) || yb.i(obj, j) != yb.i(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 6:
                    if (!w(obj, obj2, i) || yb.h(obj, j) != yb.h(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 7:
                    if (!w(obj, obj2, i) || yb.B(obj, j) != yb.B(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 8:
                    if (!w(obj, obj2, i) || !ya.z(yb.k(obj, j), yb.k(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 9:
                    if (!w(obj, obj2, i) || !ya.z(yb.k(obj, j), yb.k(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 10:
                    if (!w(obj, obj2, i) || !ya.z(yb.k(obj, j), yb.k(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 11:
                    if (!w(obj, obj2, i) || yb.h(obj, j) != yb.h(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 12:
                    if (!w(obj, obj2, i) || yb.h(obj, j) != yb.h(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 13:
                    if (!w(obj, obj2, i) || yb.h(obj, j) != yb.h(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 14:
                    if (!w(obj, obj2, i) || yb.i(obj, j) != yb.i(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 15:
                    if (!w(obj, obj2, i) || yb.h(obj, j) != yb.h(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 16:
                    if (!w(obj, obj2, i) || yb.i(obj, j) != yb.i(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 17:
                    if (!w(obj, obj2, i) || !ya.z(yb.k(obj, j), yb.k(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    z = ya.z(yb.k(obj, j), yb.k(obj2, j));
                    break;
                case 50:
                    z = ya.z(yb.k(obj, j), yb.k(obj2, j));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                case 60:
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                case 68:
                    long jS = S(i) & 1048575;
                    if (yb.h(obj, jS) != yb.h(obj2, jS) || !ya.z(yb.k(obj, j), yb.k(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                default:
                    continue;
                    break;
            }
            if (!z) {
                return false;
            }
        }
        if (!this.l.c(obj).equals(this.l.c(obj2))) {
            return false;
        }
        if (!this.f) {
            return true;
        }
        this.m.a(obj);
        this.m.a(obj2);
        throw null;
    }

    private final boolean A(Object obj, int i, int i2) {
        if (yb.h(obj, S(i2) & 1048575) == i) {
            return true;
        }
        return false;
    }

    private static boolean B(Object obj, long j) {
        return ((Boolean) yb.k(obj, j)).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:123:0x025d */
    /* JADX WARN: Code duplicated, block: B:124:0x0260 */
    /* JADX WARN: Code duplicated, block: B:127:0x0278 */
    /* JADX WARN: Code duplicated, block: B:128:0x027b */
    /* JADX WARN: Code duplicated, block: B:162:0x032b */
    /* JADX WARN: Code duplicated, block: B:177:0x0378 */
    /* JADX WARN: Code duplicated, block: B:180:0x0385 */
    static oa G(va vaVar, qa qaVar, y9 y9Var, ob obVar, s8 s8Var, ga gaVar) {
        boolean z;
        int i;
        int iCharAt;
        int iCharAt2;
        int iCharAt3;
        int[] iArr;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        char cCharAt;
        int i7;
        char cCharAt2;
        int i8;
        char cCharAt3;
        int i9;
        char cCharAt4;
        int i10;
        char cCharAt5;
        int i11;
        char cCharAt6;
        int i12;
        char cCharAt7;
        int i13;
        char cCharAt8;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int iObjectFieldOffset;
        int i19;
        int i20;
        int iObjectFieldOffset2;
        Field fieldP;
        char cCharAt9;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        Object obj;
        Field fieldP2;
        int i27;
        Object obj2;
        Field fieldP3;
        int i28;
        char cCharAt10;
        int i29;
        char cCharAt11;
        int i30;
        char cCharAt12;
        int i31;
        char cCharAt13;
        if (vaVar.d() == 2) {
            z = true;
        } else {
            z = false;
        }
        String strA = vaVar.a();
        int length = strA.length();
        char c = 55296;
        if (strA.charAt(0) >= 55296) {
            int i32 = 1;
            while (true) {
                i = i32 + 1;
                if (strA.charAt(i32) < 55296) {
                    break;
                }
                i32 = i;
            }
        } else {
            i = 1;
        }
        int i33 = i + 1;
        int iCharAt4 = strA.charAt(i);
        if (iCharAt4 >= 55296) {
            int i34 = iCharAt4 & 8191;
            int i35 = 13;
            while (true) {
                i31 = i33 + 1;
                cCharAt13 = strA.charAt(i33);
                if (cCharAt13 < 55296) {
                    break;
                }
                i34 |= (cCharAt13 & 8191) << i35;
                i35 += 13;
                i33 = i31;
            }
            iCharAt4 = i34 | (cCharAt13 << i35);
            i33 = i31;
        }
        if (iCharAt4 == 0) {
            iArr = p;
            i3 = 0;
            iCharAt = 0;
            i5 = 0;
            iCharAt2 = 0;
            i4 = 0;
            iCharAt3 = 0;
            i2 = 0;
        } else {
            int i36 = i33 + 1;
            int iCharAt5 = strA.charAt(i33);
            if (iCharAt5 >= 55296) {
                int i37 = iCharAt5 & 8191;
                int i38 = 13;
                while (true) {
                    i13 = i36 + 1;
                    cCharAt8 = strA.charAt(i36);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i37 |= (cCharAt8 & 8191) << i38;
                    i38 += 13;
                    i36 = i13;
                }
                iCharAt5 = i37 | (cCharAt8 << i38);
                i36 = i13;
            }
            int i39 = i36 + 1;
            int iCharAt6 = strA.charAt(i36);
            if (iCharAt6 >= 55296) {
                int i40 = iCharAt6 & 8191;
                int i41 = 13;
                while (true) {
                    i12 = i39 + 1;
                    cCharAt7 = strA.charAt(i39);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i40 |= (cCharAt7 & 8191) << i41;
                    i41 += 13;
                    i39 = i12;
                }
                iCharAt6 = i40 | (cCharAt7 << i41);
                i39 = i12;
            }
            int i42 = i39 + 1;
            iCharAt = strA.charAt(i39);
            if (iCharAt >= 55296) {
                int i43 = iCharAt & 8191;
                int i44 = 13;
                while (true) {
                    i11 = i42 + 1;
                    cCharAt6 = strA.charAt(i42);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i43 |= (cCharAt6 & 8191) << i44;
                    i44 += 13;
                    i42 = i11;
                }
                iCharAt = i43 | (cCharAt6 << i44);
                i42 = i11;
            }
            int i45 = i42 + 1;
            int iCharAt7 = strA.charAt(i42);
            if (iCharAt7 >= 55296) {
                int i46 = iCharAt7 & 8191;
                int i47 = 13;
                while (true) {
                    i10 = i45 + 1;
                    cCharAt5 = strA.charAt(i45);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i46 |= (cCharAt5 & 8191) << i47;
                    i47 += 13;
                    i45 = i10;
                }
                iCharAt7 = i46 | (cCharAt5 << i47);
                i45 = i10;
            }
            int i48 = i45 + 1;
            iCharAt2 = strA.charAt(i45);
            if (iCharAt2 >= 55296) {
                int i49 = iCharAt2 & 8191;
                int i50 = 13;
                while (true) {
                    i9 = i48 + 1;
                    cCharAt4 = strA.charAt(i48);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i49 |= (cCharAt4 & 8191) << i50;
                    i50 += 13;
                    i48 = i9;
                }
                iCharAt2 = i49 | (cCharAt4 << i50);
                i48 = i9;
            }
            int i51 = i48 + 1;
            int iCharAt8 = strA.charAt(i48);
            if (iCharAt8 >= 55296) {
                int i52 = iCharAt8 & 8191;
                int i53 = 13;
                while (true) {
                    i8 = i51 + 1;
                    cCharAt3 = strA.charAt(i51);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i52 |= (cCharAt3 & 8191) << i53;
                    i53 += 13;
                    i51 = i8;
                }
                iCharAt8 = i52 | (cCharAt3 << i53);
                i51 = i8;
            }
            int i54 = i51 + 1;
            int iCharAt9 = strA.charAt(i51);
            if (iCharAt9 >= 55296) {
                int i55 = iCharAt9 & 8191;
                int i56 = 13;
                while (true) {
                    i7 = i54 + 1;
                    cCharAt2 = strA.charAt(i54);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i55 |= (cCharAt2 & 8191) << i56;
                    i56 += 13;
                    i54 = i7;
                }
                iCharAt9 = i55 | (cCharAt2 << i56);
                i54 = i7;
            }
            int i57 = i54 + 1;
            iCharAt3 = strA.charAt(i54);
            if (iCharAt3 >= 55296) {
                int i58 = iCharAt3 & 8191;
                int i59 = 13;
                while (true) {
                    i6 = i57 + 1;
                    cCharAt = strA.charAt(i57);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i58 |= (cCharAt & 8191) << i59;
                    i59 += 13;
                    i57 = i6;
                }
                iCharAt3 = i58 | (cCharAt << i59);
                i57 = i6;
            }
            iArr = new int[iCharAt3 + iCharAt8 + iCharAt9];
            i2 = iCharAt5 + iCharAt5 + iCharAt6;
            i3 = iCharAt5;
            i33 = i57;
            int i60 = iCharAt8;
            i4 = iCharAt7;
            i5 = i60;
        }
        Unsafe unsafe = q;
        Object[] objArrE = vaVar.e();
        Class<?> cls = vaVar.b().getClass();
        int[] iArr2 = new int[iCharAt2 * 3];
        Object[] objArr = new Object[iCharAt2 + iCharAt2];
        int i61 = iCharAt3 + i5;
        int i62 = iCharAt3;
        int i63 = i61;
        int i64 = 0;
        int i65 = 0;
        while (i33 < length) {
            int i66 = i33 + 1;
            int iCharAt10 = strA.charAt(i33);
            if (iCharAt10 >= c) {
                int i67 = iCharAt10 & 8191;
                int i68 = i66;
                int i69 = 13;
                while (true) {
                    i30 = i68 + 1;
                    cCharAt12 = strA.charAt(i68);
                    if (cCharAt12 < c) {
                        break;
                    }
                    i67 |= (cCharAt12 & 8191) << i69;
                    i69 += 13;
                    i68 = i30;
                }
                iCharAt10 = i67 | (cCharAt12 << i69);
                i14 = i30;
            } else {
                i14 = i66;
            }
            int i70 = i14 + 1;
            int iCharAt11 = strA.charAt(i14);
            if (iCharAt11 >= c) {
                int i71 = iCharAt11 & 8191;
                int i72 = i70;
                int i73 = 13;
                while (true) {
                    i29 = i72 + 1;
                    cCharAt11 = strA.charAt(i72);
                    i15 = length;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i71 |= (cCharAt11 & 8191) << i73;
                    i73 += 13;
                    i72 = i29;
                    length = i15;
                }
                iCharAt11 = i71 | (cCharAt11 << i73);
                i16 = i29;
            } else {
                i15 = length;
                i16 = i70;
            }
            int i74 = iCharAt11 & 255;
            int i75 = iCharAt3;
            if ((iCharAt11 & 1024) != 0) {
                iArr[i65] = i64;
                i65++;
            }
            if (i74 >= 51) {
                int i76 = i16 + 1;
                int iCharAt12 = strA.charAt(i16);
                if (iCharAt12 >= 55296) {
                    int i77 = iCharAt12 & 8191;
                    int i78 = i76;
                    int i79 = 13;
                    while (true) {
                        i28 = i78 + 1;
                        cCharAt10 = strA.charAt(i78);
                        i17 = i4;
                        if (cCharAt10 < 55296) {
                            break;
                        }
                        i77 |= (cCharAt10 & 8191) << i79;
                        i79 += 13;
                        i78 = i28;
                        i4 = i17;
                    }
                    iCharAt12 = i77 | (cCharAt10 << i79);
                    i24 = i28;
                } else {
                    i17 = i4;
                    i24 = i76;
                }
                int i80 = i74 - 51;
                i19 = i24;
                if (i80 != 9 && i80 != 17) {
                    if (i80 == 12 && !z) {
                        int i81 = i64 / 3;
                        i25 = i2 + 1;
                        objArr[i81 + i81 + 1] = objArrE[i2];
                    }
                    i26 = iCharAt12 + iCharAt12;
                    obj = objArrE[i26];
                    if (obj instanceof Field) {
                        fieldP2 = (Field) obj;
                    } else {
                        fieldP2 = p(cls, (String) obj);
                        objArrE[i26] = fieldP2;
                    }
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldP2);
                    i27 = i26 + 1;
                    obj2 = objArrE[i27];
                    if (obj2 instanceof Field) {
                        fieldP3 = (Field) obj2;
                    } else {
                        fieldP3 = p(cls, (String) obj2);
                        objArrE[i27] = fieldP3;
                    }
                    strA = strA;
                    i3 = i3;
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldP3);
                    iObjectFieldOffset = iObjectFieldOffset3;
                    i20 = 0;
                } else {
                    int i82 = i64 / 3;
                    i25 = i2 + 1;
                    objArr[i82 + i82 + 1] = objArrE[i2];
                }
                i2 = i25;
                i26 = iCharAt12 + iCharAt12;
                obj = objArrE[i26];
                if (obj instanceof Field) {
                    fieldP2 = (Field) obj;
                } else {
                    fieldP2 = p(cls, (String) obj);
                    objArrE[i26] = fieldP2;
                }
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldP2);
                i27 = i26 + 1;
                obj2 = objArrE[i27];
                if (obj2 instanceof Field) {
                    fieldP3 = (Field) obj2;
                } else {
                    fieldP3 = p(cls, (String) obj2);
                    objArrE[i27] = fieldP3;
                }
                strA = strA;
                i3 = i3;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldP3);
                iObjectFieldOffset = iObjectFieldOffset4;
                i20 = 0;
            } else {
                i17 = i4;
                int i83 = i2 + 1;
                Field fieldP4 = p(cls, (String) objArrE[i2]);
                if (i74 != 9 && i74 != 17) {
                    if (i74 != 27 && i74 != 49) {
                        if (i74 != 12 && i74 != 30 && i74 != 44) {
                            if (i74 == 50) {
                                int i84 = i62 + 1;
                                iArr[i62] = i64;
                                int i85 = i64 / 3;
                                int i86 = i85 + i85;
                                int i87 = i83 + 1;
                                objArr[i86] = objArrE[i83];
                                if ((iCharAt11 & 2048) != 0) {
                                    i83 = i87 + 1;
                                    objArr[i86 + 1] = objArrE[i87];
                                    i62 = i84;
                                } else {
                                    i62 = i84;
                                    i18 = i87;
                                }
                                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldP4);
                                if ((iCharAt11 & 4096) != 4096 && i74 <= 17) {
                                    int i88 = i16 + 1;
                                    int iCharAt13 = strA.charAt(i16);
                                    if (iCharAt13 >= 55296) {
                                        int i89 = iCharAt13 & 8191;
                                        int i90 = 13;
                                        while (true) {
                                            i19 = i88 + 1;
                                            cCharAt9 = strA.charAt(i88);
                                            if (cCharAt9 < 55296) {
                                                break;
                                            }
                                            i89 |= (cCharAt9 & 8191) << i90;
                                            i90 += 13;
                                            i88 = i19;
                                        }
                                        iCharAt13 = i89 | (cCharAt9 << i90);
                                    } else {
                                        i19 = i88;
                                    }
                                    int i91 = i3 + i3 + (iCharAt13 / 32);
                                    Object obj3 = objArrE[i91];
                                    if (obj3 instanceof Field) {
                                        fieldP = (Field) obj3;
                                    } else {
                                        fieldP = p(cls, (String) obj3);
                                        objArrE[i91] = fieldP;
                                    }
                                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldP);
                                    i20 = iCharAt13 % 32;
                                } else {
                                    i19 = i16;
                                    i20 = 0;
                                    iObjectFieldOffset2 = 1048575;
                                }
                                if (i74 >= 18 && i74 <= 49) {
                                    iArr[i63] = iObjectFieldOffset;
                                    i63++;
                                }
                                i2 = i18;
                            }
                        } else if (!z) {
                            int i92 = i64 / 3;
                            i21 = i83 + 1;
                            objArr[i92 + i92 + 1] = objArrE[i83];
                        }
                    } else {
                        int i93 = i64 / 3;
                        i21 = i83 + 1;
                        objArr[i93 + i93 + 1] = objArrE[i83];
                    }
                    i18 = i21;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldP4);
                    if ((iCharAt11 & 4096) != 4096) {
                        i19 = i16;
                        i20 = 0;
                        iObjectFieldOffset2 = 1048575;
                    } else {
                        i19 = i16;
                        i20 = 0;
                        iObjectFieldOffset2 = 1048575;
                    }
                    if (i74 >= 18) {
                        iArr[i63] = iObjectFieldOffset;
                        i63++;
                    }
                    i2 = i18;
                } else {
                    int i94 = i64 / 3;
                    objArr[i94 + i94 + 1] = fieldP4.getType();
                }
                i18 = i83;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldP4);
                if ((iCharAt11 & 4096) != 4096) {
                    i19 = i16;
                    i20 = 0;
                    iObjectFieldOffset2 = 1048575;
                } else {
                    i19 = i16;
                    i20 = 0;
                    iObjectFieldOffset2 = 1048575;
                }
                if (i74 >= 18) {
                    iArr[i63] = iObjectFieldOffset;
                    i63++;
                }
                i2 = i18;
            }
            int i95 = i64 + 1;
            iArr2[i64] = iCharAt10;
            int i96 = i95 + 1;
            if ((iCharAt11 & 512) != 0) {
                i22 = 536870912;
            } else {
                i22 = 0;
            }
            if ((iCharAt11 & 256) != 0) {
                i23 = 268435456;
            } else {
                i23 = 0;
            }
            iArr2[i95] = i23 | i22 | (i74 << 20) | iObjectFieldOffset;
            i64 = i96 + 1;
            iArr2[i96] = (i20 << 20) | iObjectFieldOffset2;
            i3 = i3;
            iCharAt = iCharAt;
            iCharAt3 = i75;
            i33 = i19;
            length = i15;
            objArr = objArr;
            strA = strA;
            iArr2 = iArr2;
            i4 = i17;
            c = 55296;
        }
        return new oa(iArr2, objArr, iCharAt, i4, vaVar.b(), z, false, iArr, iCharAt3, i61, qaVar, y9Var, obVar, s8Var, gaVar, null);
    }

    private static double H(Object obj, long j) {
        return ((Double) yb.k(obj, j)).doubleValue();
    }

    private static float I(Object obj, long j) {
        return ((Float) yb.k(obj, j)).floatValue();
    }

    private static int L(Object obj, long j) {
        return ((Integer) yb.k(obj, j)).intValue();
    }

    private static long l(Object obj, long j) {
        return ((Long) yb.k(obj, j)).longValue();
    }

    private static Field p(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields));
        }
    }

    private final void q(Object obj, Object obj2, int i) {
        long jK = k(i) & 1048575;
        if (!x(obj2, i)) {
            return;
        }
        Object objK = yb.k(obj, jK);
        Object objK2 = yb.k(obj2, jK);
        if (objK != null && objK2 != null) {
            yb.x(obj, jK, m9.g(objK, objK2));
            s(obj, i);
        } else if (objK2 != null) {
            yb.x(obj, jK, objK2);
            s(obj, i);
        }
    }

    private final void r(Object obj, Object obj2, int i) {
        Object objK;
        int iK = k(i);
        int i2 = this.a[i];
        long j = iK & 1048575;
        if (!A(obj2, i2, i)) {
            return;
        }
        if (A(obj, i2, i)) {
            objK = yb.k(obj, j);
        } else {
            objK = null;
        }
        Object objK2 = yb.k(obj2, j);
        if (objK != null && objK2 != null) {
            yb.x(obj, j, m9.g(objK, objK2));
            t(obj, i2, i);
        } else if (objK2 != null) {
            yb.x(obj, j, objK2);
            t(obj, i2, i);
        }
    }

    private final void s(Object obj, int i) {
        int iS = S(i);
        long j = 1048575 & iS;
        if (j == 1048575) {
            return;
        }
        yb.v(obj, j, (1 << (iS >>> 20)) | yb.h(obj, j));
    }

    private final void t(Object obj, int i, int i2) {
        yb.v(obj, S(i2) & 1048575, i);
    }

    private final boolean w(Object obj, Object obj2, int i) {
        if (x(obj, i) == x(obj2, i)) {
            return true;
        }
        return false;
    }

    private final boolean x(Object obj, int i) {
        int iS = S(i);
        long j = iS & 1048575;
        if (j == 1048575) {
            int iK = k(i);
            long j3 = iK & 1048575;
            switch (j(iK)) {
                case 0:
                    if (Double.doubleToRawLongBits(yb.f(obj, j3)) == 0) {
                        return false;
                    }
                    return true;
                case 1:
                    if (Float.floatToRawIntBits(yb.g(obj, j3)) == 0) {
                        return false;
                    }
                    return true;
                case 2:
                    if (yb.i(obj, j3) == 0) {
                        return false;
                    }
                    return true;
                case 3:
                    if (yb.i(obj, j3) == 0) {
                        return false;
                    }
                    return true;
                case 4:
                    if (yb.h(obj, j3) == 0) {
                        return false;
                    }
                    return true;
                case 5:
                    if (yb.i(obj, j3) == 0) {
                        return false;
                    }
                    return true;
                case 6:
                    if (yb.h(obj, j3) == 0) {
                        return false;
                    }
                    return true;
                case 7:
                    return yb.B(obj, j3);
                case 8:
                    Object objK = yb.k(obj, j3);
                    if (objK instanceof String) {
                        if (((String) objK).isEmpty()) {
                            return false;
                        }
                        return true;
                    }
                    if (objK instanceof e8) {
                        if (e8.b.equals(objK)) {
                            return false;
                        }
                        return true;
                    }
                    throw new IllegalArgumentException();
                case 9:
                    if (yb.k(obj, j3) == null) {
                        return false;
                    }
                    return true;
                case 10:
                    if (e8.b.equals(yb.k(obj, j3))) {
                        return false;
                    }
                    return true;
                case 11:
                    if (yb.h(obj, j3) == 0) {
                        return false;
                    }
                    return true;
                case 12:
                    if (yb.h(obj, j3) == 0) {
                        return false;
                    }
                    return true;
                case 13:
                    if (yb.h(obj, j3) == 0) {
                        return false;
                    }
                    return true;
                case 14:
                    if (yb.i(obj, j3) == 0) {
                        return false;
                    }
                    return true;
                case 15:
                    if (yb.h(obj, j3) == 0) {
                        return false;
                    }
                    return true;
                case 16:
                    if (yb.i(obj, j3) == 0) {
                        return false;
                    }
                    return true;
                case 17:
                    if (yb.k(obj, j3) == null) {
                        return false;
                    }
                    return true;
                default:
                    throw new IllegalArgumentException();
            }
        }
        if ((yb.h(obj, j) & (1 << (iS >>> 20))) == 0) {
            return false;
        }
        return true;
    }

    private final boolean y(Object obj, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return x(obj, i);
        }
        if ((i3 & i4) != 0) {
            return true;
        }
        return false;
    }

    private static boolean z(Object obj, int i, wa waVar) {
        return waVar.b(yb.k(obj, i & 1048575));
    }

    @Override // com.google.android.gms.internal.measurement.wa
    public final void f(Object obj, Object obj2) {
        obj2.getClass();
        for (int i = 0; i < this.a.length; i += 3) {
            int iK = k(i);
            long j = 1048575 & iK;
            int i2 = this.a[i];
            switch (j(iK)) {
                case 0:
                    if (x(obj2, i)) {
                        yb.t(obj, j, yb.f(obj2, j));
                        s(obj, i);
                    }
                    break;
                case 1:
                    if (x(obj2, i)) {
                        yb.u(obj, j, yb.g(obj2, j));
                        s(obj, i);
                    }
                    break;
                case 2:
                    if (x(obj2, i)) {
                        yb.w(obj, j, yb.i(obj2, j));
                        s(obj, i);
                    }
                    break;
                case 3:
                    if (x(obj2, i)) {
                        yb.w(obj, j, yb.i(obj2, j));
                        s(obj, i);
                    }
                    break;
                case 4:
                    if (x(obj2, i)) {
                        yb.v(obj, j, yb.h(obj2, j));
                        s(obj, i);
                    }
                    break;
                case 5:
                    if (x(obj2, i)) {
                        yb.w(obj, j, yb.i(obj2, j));
                        s(obj, i);
                    }
                    break;
                case 6:
                    if (x(obj2, i)) {
                        yb.v(obj, j, yb.h(obj2, j));
                        s(obj, i);
                    }
                    break;
                case 7:
                    if (x(obj2, i)) {
                        yb.r(obj, j, yb.B(obj2, j));
                        s(obj, i);
                    }
                    break;
                case 8:
                    if (x(obj2, i)) {
                        yb.x(obj, j, yb.k(obj2, j));
                        s(obj, i);
                    }
                    break;
                case 9:
                    q(obj, obj2, i);
                    break;
                case 10:
                    if (x(obj2, i)) {
                        yb.x(obj, j, yb.k(obj2, j));
                        s(obj, i);
                    }
                    break;
                case 11:
                    if (x(obj2, i)) {
                        yb.v(obj, j, yb.h(obj2, j));
                        s(obj, i);
                    }
                    break;
                case 12:
                    if (x(obj2, i)) {
                        yb.v(obj, j, yb.h(obj2, j));
                        s(obj, i);
                    }
                    break;
                case 13:
                    if (x(obj2, i)) {
                        yb.v(obj, j, yb.h(obj2, j));
                        s(obj, i);
                    }
                    break;
                case 14:
                    if (x(obj2, i)) {
                        yb.w(obj, j, yb.i(obj2, j));
                        s(obj, i);
                    }
                    break;
                case 15:
                    if (x(obj2, i)) {
                        yb.v(obj, j, yb.h(obj2, j));
                        s(obj, i);
                    }
                    break;
                case 16:
                    if (x(obj2, i)) {
                        yb.w(obj, j, yb.i(obj2, j));
                        s(obj, i);
                    }
                    break;
                case 17:
                    q(obj, obj2, i);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    this.k.b(obj, obj2, j);
                    break;
                case 50:
                    ya.B(this.o, obj, obj2, j);
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (A(obj2, i2, i)) {
                        yb.x(obj, j, yb.k(obj2, j));
                        t(obj, i2, i);
                    }
                    break;
                case 60:
                    r(obj, obj2, i);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (A(obj2, i2, i)) {
                        yb.x(obj, j, yb.k(obj2, j));
                        t(obj, i2, i);
                    }
                    break;
                case 68:
                    r(obj, obj2, i);
                    break;
            }
        }
        ya.f(this.l, obj, obj2);
        if (this.f) {
            ya.e(this.m, obj, obj2);
        }
    }
}
