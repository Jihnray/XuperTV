package n6;

import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c {
    private static final int[] a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 36, -1, -1, -1, 37, 38, -1, -1, -1, -1, 39, 40, -1, 41, 42, 43, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 44, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, -1, -1, -1, -1, -1};

    private static m6.c m(int i, m6.a aVar) throws i6.c {
        for (int i2 = 1; i2 <= 40; i2++) {
            m6.c cVarE = m6.c.e(i2);
            if (v(i, cVarE, aVar)) {
                return cVarE;
            }
        }
        throw new i6.c("Data too big");
    }

    static byte[] o(byte[] bArr, int i) {
        int length = bArr.length;
        int[] iArr = new int[length + i];
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = bArr[i2] & 255;
        }
        new k6.c(k6.a.l).b(iArr, i);
        byte[] bArr2 = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr2[i3] = (byte) iArr[length + i3];
        }
        return bArr2;
    }

    private static boolean s(String str) {
        try {
            byte[] bytes = str.getBytes("Shift_JIS");
            int length = bytes.length;
            if (length % 2 != 0) {
                return false;
            }
            for (int i = 0; i < length; i += 2) {
                int i2 = bytes[i] & 255;
                if ((i2 < 129 || i2 > 159) && (i2 < 224 || i2 > 235)) {
                    return false;
                }
            }
            return true;
        } catch (UnsupportedEncodingException unused) {
            return false;
        }
    }

    private static m6.c t(m6.a aVar, m6.b bVar, j6.a aVar2, j6.a aVar3) {
        return m(i(bVar, aVar2, aVar3, m(i(bVar, aVar2, aVar3, m6.c.e(1)), aVar)), aVar);
    }

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[m6.b.values().length];
            a = iArr;
            try {
                iArr[m6.b.NUMERIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[m6.b.ALPHANUMERIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[m6.b.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[m6.b.KANJI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static void c(String str, m6.b bVar, j6.a aVar, String str2) throws i6.c {
        int i = a.a[bVar.ordinal()];
        if (i == 1) {
            h(str, aVar);
            return;
        }
        if (i == 2) {
            b(str, aVar);
            return;
        }
        if (i == 3) {
            a(str, aVar, str2);
        } else if (i == 4) {
            e(str, aVar);
        } else {
            throw new i6.c("Invalid mode: " + bVar);
        }
    }

    private static void d(j6.c cVar, j6.a aVar) {
        aVar.c(m6.b.ECI.a(), 4);
        aVar.c(cVar.e(), 8);
    }

    static void e(String str, j6.a aVar) throws i6.c {
        int i;
        try {
            byte[] bytes = str.getBytes("Shift_JIS");
            int length = bytes.length;
            for (int i2 = 0; i2 < length; i2 += 2) {
                int i3 = ((bytes[i2] & 255) << 8) | (bytes[i2 + 1] & 255);
                int i4 = 33088;
                if (i3 >= 33088 && i3 <= 40956) {
                    i = i3 - i4;
                } else if (i3 < 57408 || i3 > 60351) {
                    i = -1;
                } else {
                    i4 = 49472;
                    i = i3 - i4;
                }
                if (i == -1) {
                    throw new i6.c("Invalid byte sequence");
                }
                aVar.c(((i >> 8) * 192) + (i & 255), 13);
            }
        } catch (UnsupportedEncodingException e) {
            throw new i6.c(e);
        }
    }

    private static m6.b l(String str, String str2) {
        if ("Shift_JIS".equals(str2) && s(str)) {
            return m6.b.KANJI;
        }
        boolean z = false;
        boolean z2 = false;
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt >= '0' && cCharAt <= '9') {
                z2 = true;
            } else {
                if (p(cCharAt) == -1) {
                    return m6.b.BYTE;
                }
                z = true;
            }
        }
        if (z) {
            return m6.b.ALPHANUMERIC;
        }
        return z2 ? m6.b.NUMERIC : m6.b.BYTE;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x006c */
    /* JADX WARN: Code duplicated, block: B:7:0x0016 */
    public static f n(String str, m6.a aVar, Map<i6.b, ?> map) throws i6.c {
        String string;
        m6.c cVarT;
        j6.c cVarA;
        if (map != null) {
            i6.b bVar = i6.b.b;
            if (map.containsKey(bVar)) {
                string = map.get(bVar).toString();
            } else {
                string = "ISO-8859-1";
            }
        } else {
            string = "ISO-8859-1";
        }
        m6.b bVarL = l(str, string);
        j6.a aVar2 = new j6.a();
        m6.b bVar2 = m6.b.BYTE;
        if (bVarL == bVar2 && !"ISO-8859-1".equals(string) && (cVarA = j6.c.a(string)) != null) {
            d(cVarA, aVar2);
        }
        g(bVarL, aVar2);
        j6.a aVar3 = new j6.a();
        c(str, bVarL, aVar3, string);
        if (map != null) {
            i6.b bVar3 = i6.b.k;
            if (map.containsKey(bVar3)) {
                cVarT = m6.c.e(Integer.parseInt(map.get(bVar3).toString()));
                if (!v(i(bVarL, aVar2, aVar3, cVarT), cVarT, aVar)) {
                    throw new i6.c("Data too big for requested version");
                }
            } else {
                cVarT = t(aVar, bVarL, aVar2, aVar3);
            }
        } else {
            cVarT = t(aVar, bVarL, aVar2, aVar3);
        }
        j6.a aVar4 = new j6.a();
        aVar4.b(aVar2);
        f(bVarL == bVar2 ? aVar3.h() : str.length(), cVarT, bVarL, aVar4);
        aVar4.b(aVar3);
        m6.c.b bVarC = cVarT.c(aVar);
        int iD = cVarT.d() - bVarC.d();
        u(iD, aVar4);
        j6.a aVarR = r(aVar4, cVarT.d(), iD, bVarC.c());
        f fVar = new f();
        fVar.c(aVar);
        fVar.f(bVarL);
        fVar.g(cVarT);
        int iB = cVarT.b();
        b bVar4 = new b(iB, iB);
        int iK = k(aVarR, aVar, cVarT, bVar4);
        fVar.d(iK);
        e.a(aVarR, aVar, cVarT, iK, bVar4);
        fVar.e(bVar4);
        return fVar;
    }

    static int p(int i) {
        int[] iArr = a;
        if (i < iArr.length) {
            return iArr[i];
        }
        return -1;
    }

    static void q(int i, int i2, int i3, int i4, int[] iArr, int[] iArr2) throws i6.c {
        if (i4 >= i3) {
            throw new i6.c("Block ID too large");
        }
        int i5 = i % i3;
        int i6 = i3 - i5;
        int i7 = i / i3;
        int i8 = i7 + 1;
        int i9 = i2 / i3;
        int i10 = i9 + 1;
        int i11 = i7 - i9;
        int i12 = i8 - i10;
        if (i11 != i12) {
            throw new i6.c("EC bytes mismatch");
        }
        if (i3 != i6 + i5) {
            throw new i6.c("RS blocks mismatch");
        }
        if (i != ((i9 + i11) * i6) + ((i10 + i12) * i5)) {
            throw new i6.c("Total bytes mismatch");
        }
        if (i4 < i6) {
            iArr[0] = i9;
            iArr2[0] = i11;
        } else {
            iArr[0] = i10;
            iArr2[0] = i12;
        }
    }

    static j6.a r(j6.a aVar, int i, int i2, int i3) throws i6.c {
        if (aVar.h() != i2) {
            throw new i6.c("Number of bits and data bytes does not match");
        }
        ArrayList arrayList = new ArrayList(i3);
        int i4 = 0;
        int iMax = 0;
        int iMax2 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            int[] iArr = new int[1];
            int[] iArr2 = new int[1];
            q(i, i2, i3, i5, iArr, iArr2);
            int i6 = iArr[0];
            byte[] bArr = new byte[i6];
            aVar.j(i4 << 3, bArr, 0, i6);
            byte[] bArrO = o(bArr, iArr2[0]);
            arrayList.add(new n6.a(bArr, bArrO));
            iMax = Math.max(iMax, i6);
            iMax2 = Math.max(iMax2, bArrO.length);
            i4 += iArr[0];
        }
        if (i2 != i4) {
            throw new i6.c("Data bytes does not match offset");
        }
        j6.a aVar2 = new j6.a();
        for (int i7 = 0; i7 < iMax; i7++) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                byte[] bArrA = ((n6.a) it.next()).a();
                if (i7 < bArrA.length) {
                    aVar2.c(bArrA[i7], 8);
                }
            }
        }
        for (int i8 = 0; i8 < iMax2; i8++) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                byte[] bArrB = ((n6.a) it2.next()).b();
                if (i8 < bArrB.length) {
                    aVar2.c(bArrB[i8], 8);
                }
            }
        }
        if (i == aVar2.h()) {
            return aVar2;
        }
        throw new i6.c("Interleaving error: " + i + " and " + aVar2.h() + " differ.");
    }

    static void u(int i, j6.a aVar) throws i6.c {
        int i2 = i << 3;
        if (aVar.g() > i2) {
            throw new i6.c("data bits cannot fit in the QR Code" + aVar.g() + " > " + i2);
        }
        for (int i3 = 0; i3 < 4 && aVar.g() < i2; i3++) {
            aVar.a(false);
        }
        int iG = aVar.g() & 7;
        if (iG > 0) {
            while (iG < 8) {
                aVar.a(false);
                iG++;
            }
        }
        int iH = i - aVar.h();
        for (int i4 = 0; i4 < iH; i4++) {
            aVar.c((i4 & 1) == 0 ? 236 : 17, 8);
        }
        if (aVar.g() != i2) {
            throw new i6.c("Bits size does not equal capacity");
        }
    }

    static void a(String str, j6.a aVar, String str2) throws i6.c {
        try {
            for (byte b : str.getBytes(str2)) {
                aVar.c(b, 8);
            }
        } catch (UnsupportedEncodingException e) {
            throw new i6.c(e);
        }
    }

    static void b(CharSequence charSequence, j6.a aVar) throws i6.c {
        int length = charSequence.length();
        int i = 0;
        while (i < length) {
            int iP = p(charSequence.charAt(i));
            if (iP != -1) {
                int i2 = i + 1;
                if (i2 < length) {
                    int iP2 = p(charSequence.charAt(i2));
                    if (iP2 != -1) {
                        aVar.c((iP * 45) + iP2, 11);
                        i += 2;
                    } else {
                        throw new i6.c();
                    }
                } else {
                    aVar.c(iP, 6);
                    i = i2;
                }
            } else {
                throw new i6.c();
            }
        }
    }

    static void f(int i, m6.c cVar, m6.b bVar, j6.a aVar) throws i6.c {
        int iE = bVar.e(cVar);
        int i2 = 1 << iE;
        if (i < i2) {
            aVar.c(i, iE);
            return;
        }
        throw new i6.c(i + " is bigger than " + (i2 - 1));
    }

    static void g(m6.b bVar, j6.a aVar) {
        aVar.c(bVar.a(), 4);
    }

    static void h(CharSequence charSequence, j6.a aVar) {
        int length = charSequence.length();
        int i = 0;
        while (i < length) {
            int iCharAt = charSequence.charAt(i) - '0';
            int i2 = i + 2;
            if (i2 < length) {
                aVar.c((iCharAt * 100) + ((charSequence.charAt(i + 1) - '0') * 10) + (charSequence.charAt(i2) - '0'), 10);
                i += 3;
            } else {
                i++;
                if (i < length) {
                    aVar.c((iCharAt * 10) + (charSequence.charAt(i) - '0'), 7);
                    i = i2;
                } else {
                    aVar.c(iCharAt, 4);
                }
            }
        }
    }

    private static int i(m6.b bVar, j6.a aVar, j6.a aVar2, m6.c cVar) {
        return aVar.g() + bVar.e(cVar) + aVar2.g();
    }

    private static int j(b bVar) {
        return d.a(bVar) + d.c(bVar) + d.d(bVar) + d.e(bVar);
    }

    private static int k(j6.a aVar, m6.a aVar2, m6.c cVar, b bVar) throws i6.c {
        int i = Integer.MAX_VALUE;
        int i2 = -1;
        for (int i3 = 0; i3 < 8; i3++) {
            e.a(aVar, aVar2, cVar, i3, bVar);
            int iJ = j(bVar);
            if (iJ < i) {
                i2 = i3;
                i = iJ;
            }
        }
        return i2;
    }

    private static boolean v(int i, m6.c cVar, m6.a aVar) {
        if (cVar.d() - cVar.c(aVar).d() >= (i + 7) / 8) {
            return true;
        }
        return false;
    }
}
