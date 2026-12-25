package l6;

import j6.b;
import java.util.Map;
import n6.c;
import n6.f;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a {
    private static b b(f fVar, int i8, int i9, int i10) {
        n6.b bVarA = fVar.a();
        if (bVarA != null) {
            int iE = bVarA.e();
            int iD = bVarA.d();
            int i11 = i10 << 1;
            int i12 = iE + i11;
            int i13 = i11 + iD;
            int iMax = Math.max(i8, i12);
            int iMax2 = Math.max(i9, i13);
            int iMin = Math.min(iMax / i12, iMax2 / i13);
            int i14 = (iMax - (iE * iMin)) / 2;
            int i15 = (iMax2 - (iD * iMin)) / 2;
            b bVar = new b(iMax, iMax2);
            int i16 = 0;
            while (i16 < iD) {
                int i17 = i14;
                int i18 = 0;
                while (i18 < iE) {
                    if (bVarA.b(i18, i16) == 1) {
                        bVar.f(i17, i15, iMin, iMin);
                    }
                    i18++;
                    i17 += iMin;
                }
                i16++;
                i15 += iMin;
            }
            return bVar;
        }
        throw new IllegalStateException();
    }

    public b a(String str, i6.a aVar, int i8, int i9, Map<i6.b, ?> map) {
        if (!str.isEmpty()) {
            if (aVar == i6.a.QR_CODE) {
                if (i8 >= 0 && i9 >= 0) {
                    m6.a aVarValueOf = m6.a.b;
                    int i10 = 4;
                    if (map != null) {
                        i6.b bVar = i6.b.ERROR_CORRECTION;
                        if (map.containsKey(bVar)) {
                            aVarValueOf = m6.a.valueOf(map.get(bVar).toString());
                        }
                        i6.b bVar2 = i6.b.MARGIN;
                        if (map.containsKey(bVar2)) {
                            i10 = Integer.parseInt(map.get(bVar2).toString());
                        }
                    }
                    return b(c.n(str, aVarValueOf, map), i8, i9, i10);
                }
                throw new IllegalArgumentException("Requested dimensions are too small: " + i8 + 'x' + i9);
            }
            throw new IllegalArgumentException("Can only encode QR_CODE, but got " + aVar);
        }
        throw new IllegalArgumentException("Found empty contents");
    }
}
