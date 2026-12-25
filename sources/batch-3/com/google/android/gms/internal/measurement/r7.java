package com.google.android.gms.internal.measurement;

import com.bytedance.boost_multidex.BuildConfig;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class r7 {
    static int b(byte[] bArr, int i) {
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    static int c(wa waVar, byte[] bArr, int i, int i2, int i3, q7 q7Var) {
        oa oaVar = (oa) waVar;
        Object objG = oaVar.g();
        int iD = oaVar.D(objG, bArr, i, i2, i3, q7Var);
        oaVar.a(objG);
        q7Var.c = objG;
        return iD;
    }

    static int d(wa waVar, byte[] bArr, int i, int i2, q7 q7Var) {
        int iK = i + 1;
        int i3 = bArr[i];
        if (i3 < 0) {
            iK = k(i3, bArr, iK, q7Var);
            i3 = q7Var.a;
        }
        int i4 = iK;
        if (i3 < 0 || i3 > i2 - i4) {
            throw o9.f();
        }
        Object objG = waVar.g();
        int i5 = i3 + i4;
        waVar.h(objG, bArr, i4, i5, q7Var);
        waVar.a(objG);
        q7Var.c = objG;
        return i5;
    }

    static int f(byte[] bArr, int i, l9 l9Var, q7 q7Var) {
        g9 g9Var = (g9) l9Var;
        int iJ = j(bArr, i, q7Var);
        int i2 = q7Var.a + iJ;
        while (iJ < i2) {
            iJ = j(bArr, iJ, q7Var);
            g9Var.i(q7Var.a);
        }
        if (iJ == i2) {
            return iJ;
        }
        throw o9.f();
    }

    static int i(int i, byte[] bArr, int i2, int i3, pb pbVar, q7 q7Var) {
        if ((i >>> 3) == 0) {
            throw o9.b();
        }
        int i4 = i & 7;
        if (i4 == 0) {
            int iM = m(bArr, i2, q7Var);
            pbVar.h(i, Long.valueOf(q7Var.b));
            return iM;
        }
        if (i4 == 1) {
            pbVar.h(i, Long.valueOf(n(bArr, i2)));
            return i2 + 8;
        }
        if (i4 == 2) {
            int iJ = j(bArr, i2, q7Var);
            int i5 = q7Var.a;
            if (i5 < 0) {
                throw o9.d();
            }
            if (i5 > bArr.length - iJ) {
                throw o9.f();
            }
            if (i5 == 0) {
                pbVar.h(i, e8.b);
            } else {
                pbVar.h(i, e8.s(bArr, iJ, i5));
            }
            return iJ + i5;
        }
        if (i4 != 3) {
            if (i4 != 5) {
                throw o9.b();
            }
            pbVar.h(i, Integer.valueOf(b(bArr, i2)));
            return i2 + 4;
        }
        int i6 = (i & (-8)) | 4;
        pb pbVarE = pb.e();
        int i7 = 0;
        while (i2 < i3) {
            int iJ2 = j(bArr, i2, q7Var);
            int i8 = q7Var.a;
            if (i8 == i6) {
                i7 = i8;
                i2 = iJ2;
                break;
            }
            i7 = i8;
            i2 = i(i8, bArr, iJ2, i3, pbVarE, q7Var);
        }
        if (i2 > i3 || i7 != i6) {
            throw o9.e();
        }
        pbVar.h(i, pbVarE);
        return i2;
    }

    static int j(byte[] bArr, int i, q7 q7Var) {
        int i2 = i + 1;
        byte b = bArr[i];
        if (b < 0) {
            return k(b, bArr, i2, q7Var);
        }
        q7Var.a = b;
        return i2;
    }

    static int k(int i, byte[] bArr, int i2, q7 q7Var) {
        int i3 = i & 127;
        int i4 = i2 + 1;
        byte b = bArr[i2];
        if (b >= 0) {
            q7Var.a = i3 | (b << 7);
            return i4;
        }
        int i5 = i3 | ((b & 127) << 7);
        int i6 = i4 + 1;
        byte b2 = bArr[i4];
        if (b2 >= 0) {
            q7Var.a = i5 | (b2 << 14);
            return i6;
        }
        int i7 = i5 | ((b2 & 127) << 14);
        int i8 = i6 + 1;
        byte b3 = bArr[i6];
        if (b3 >= 0) {
            q7Var.a = i7 | (b3 << 21);
            return i8;
        }
        int i9 = i7 | ((b3 & 127) << 21);
        int i10 = i8 + 1;
        byte b4 = bArr[i8];
        if (b4 >= 0) {
            q7Var.a = i9 | (b4 << 28);
            return i10;
        }
        int i11 = i9 | ((b4 & 127) << 28);
        while (true) {
            int i12 = i10 + 1;
            if (bArr[i10] >= 0) {
                q7Var.a = i11;
                return i12;
            }
            i10 = i12;
        }
    }

    static int l(int i, byte[] bArr, int i2, int i3, l9 l9Var, q7 q7Var) {
        g9 g9Var = (g9) l9Var;
        int iJ = j(bArr, i2, q7Var);
        g9Var.i(q7Var.a);
        while (iJ < i3) {
            int iJ2 = j(bArr, iJ, q7Var);
            if (i != q7Var.a) {
                break;
            }
            iJ = j(bArr, iJ2, q7Var);
            g9Var.i(q7Var.a);
        }
        return iJ;
    }

    static int m(byte[] bArr, int i, q7 q7Var) {
        int i2 = i + 1;
        long j = bArr[i];
        if (j >= 0) {
            q7Var.b = j;
            return i2;
        }
        int i3 = i2 + 1;
        byte b = bArr[i2];
        long j3 = (j & 127) | (((long) (b & 127)) << 7);
        int i4 = 7;
        while (b < 0) {
            int i5 = i3 + 1;
            byte b2 = bArr[i3];
            i4 += 7;
            j3 |= ((long) (b2 & 127)) << i4;
            b = b2;
            i3 = i5;
        }
        q7Var.b = j3;
        return i3;
    }

    static long n(byte[] bArr, int i) {
        return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
    }

    static int a(byte[] bArr, int i, q7 q7Var) {
        int iJ = j(bArr, i, q7Var);
        int i2 = q7Var.a;
        if (i2 >= 0) {
            if (i2 <= bArr.length - iJ) {
                if (i2 == 0) {
                    q7Var.c = e8.b;
                    return iJ;
                }
                q7Var.c = e8.s(bArr, iJ, i2);
                return iJ + i2;
            }
            throw o9.f();
        }
        throw o9.d();
    }

    static int e(wa waVar, int i, byte[] bArr, int i2, int i3, l9 l9Var, q7 q7Var) {
        int iD = d(waVar, bArr, i2, i3, q7Var);
        l9Var.add(q7Var.c);
        while (iD < i3) {
            int iJ = j(bArr, iD, q7Var);
            if (i != q7Var.a) {
                break;
            }
            iD = d(waVar, bArr, iJ, i3, q7Var);
            l9Var.add(q7Var.c);
        }
        return iD;
    }

    static int g(byte[] bArr, int i, q7 q7Var) throws o9 {
        int iJ = j(bArr, i, q7Var);
        int i2 = q7Var.a;
        if (i2 >= 0) {
            if (i2 == 0) {
                q7Var.c = BuildConfig.FLAVOR;
                return iJ;
            }
            q7Var.c = new String(bArr, iJ, i2, m9.b);
            return iJ + i2;
        }
        throw o9.d();
    }

    static int h(byte[] bArr, int i, q7 q7Var) throws o9 {
        int iJ = j(bArr, i, q7Var);
        int i2 = q7Var.a;
        if (i2 >= 0) {
            if (i2 == 0) {
                q7Var.c = BuildConfig.FLAVOR;
                return iJ;
            }
            q7Var.c = ec.d(bArr, iJ, i2);
            return iJ + i2;
        }
        throw o9.d();
    }
}
