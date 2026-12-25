package okio;

import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class q extends f {
    final transient byte[][] f;
    final transient int[] g;

    q(c cVar, int i) {
        super(null);
        u.b(cVar.b, 0L, i);
        o oVar = cVar.a;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            int i5 = oVar.c;
            int i6 = oVar.b;
            if (i5 == i6) {
                throw new AssertionError("s.limit == s.pos");
            }
            i3 += i5 - i6;
            i4++;
            oVar = oVar.f;
        }
        this.f = new byte[i4][];
        this.g = new int[i4 * 2];
        o oVar2 = cVar.a;
        int i7 = 0;
        while (i2 < i) {
            byte[][] bArr = this.f;
            bArr[i7] = oVar2.a;
            int i8 = oVar2.c;
            int i9 = oVar2.b;
            i2 += i8 - i9;
            if (i2 > i) {
                i2 = i;
            }
            int[] iArr = this.g;
            iArr[i7] = i2;
            iArr[bArr.length + i7] = i9;
            oVar2.d = true;
            i7++;
            oVar2 = oVar2.f;
        }
    }

    @Override // okio.f
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof f) {
            f fVar = (f) obj;
            if (fVar.v() == v() && r(0, fVar, 0, v())) {
                return true;
            }
        }
        return false;
    }

    @Override // okio.f
    public boolean r(int i, f fVar, int i2, int i3) {
        if (i < 0 || i > v() - i3) {
            return false;
        }
        int iC = C(i);
        while (i3 > 0) {
            int i4 = iC == 0 ? 0 : this.g[iC - 1];
            int iMin = Math.min(i3, ((this.g[iC] - i4) + i4) - i);
            int[] iArr = this.g;
            byte[][] bArr = this.f;
            if (!fVar.s(i2, bArr[iC], (i - i4) + iArr[bArr.length + iC], iMin)) {
                return false;
            }
            i += iMin;
            i2 += iMin;
            i3 -= iMin;
            iC++;
        }
        return true;
    }

    @Override // okio.f
    public boolean s(int i, byte[] bArr, int i2, int i3) {
        if (i < 0 || i > v() - i3 || i2 < 0 || i2 > bArr.length - i3) {
            return false;
        }
        int iC = C(i);
        while (i3 > 0) {
            int i4 = iC == 0 ? 0 : this.g[iC - 1];
            int iMin = Math.min(i3, ((this.g[iC] - i4) + i4) - i);
            int[] iArr = this.g;
            byte[][] bArr2 = this.f;
            if (!u.a(bArr2[iC], (i - i4) + iArr[bArr2.length + iC], bArr, i2, iMin)) {
                return false;
            }
            i += iMin;
            i2 += iMin;
            i3 -= iMin;
            iC++;
        }
        return true;
    }

    private int C(int i) {
        int iBinarySearch = Arrays.binarySearch(this.g, 0, this.f.length, i + 1);
        return iBinarySearch >= 0 ? iBinarySearch : iBinarySearch ^ (-1);
    }

    private f D() {
        return new f(z());
    }

    @Override // okio.f
    void B(c cVar) {
        int length = this.f.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr = this.g;
            int i3 = iArr[length + i];
            int i4 = iArr[i];
            o oVar = new o(this.f[i], i3, (i3 + i4) - i2, true, false);
            o oVar2 = cVar.a;
            if (oVar2 == null) {
                oVar.g = oVar;
                oVar.f = oVar;
                cVar.a = oVar;
            } else {
                oVar2.g.c(oVar);
            }
            i++;
            i2 = i4;
        }
        cVar.b += (long) i2;
    }

    @Override // okio.f
    public int hashCode() {
        int i = this.b;
        if (i != 0) {
            return i;
        }
        int length = this.f.length;
        int i2 = 0;
        int i3 = 0;
        int i4 = 1;
        while (i2 < length) {
            byte[] bArr = this.f[i2];
            int[] iArr = this.g;
            int i5 = iArr[length + i2];
            int i6 = iArr[i2];
            int i7 = (i6 - i3) + i5;
            while (i5 < i7) {
                i4 = (i4 * 31) + bArr[i5];
                i5++;
            }
            i2++;
            i3 = i6;
        }
        this.b = i4;
        return i4;
    }

    @Override // okio.f
    public byte m(int i) {
        u.b(this.g[this.f.length - 1], i, 1L);
        int iC = C(i);
        int i2 = iC == 0 ? 0 : this.g[iC - 1];
        int[] iArr = this.g;
        byte[][] bArr = this.f;
        return bArr[iC][(i - i2) + iArr[bArr.length + iC]];
    }

    @Override // okio.f
    public int v() {
        return this.g[this.f.length - 1];
    }

    @Override // okio.f
    public byte[] z() {
        int[] iArr = this.g;
        byte[][] bArr = this.f;
        byte[] bArr2 = new byte[iArr[bArr.length - 1]];
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr2 = this.g;
            int i3 = iArr2[length + i];
            int i4 = iArr2[i];
            System.arraycopy(this.f[i], i3, bArr2, i2, i4 - i2);
            i++;
            i2 = i4;
        }
        return bArr2;
    }

    @Override // okio.f
    public String A() {
        return D().A();
    }

    @Override // okio.f
    public String a() {
        return D().a();
    }

    @Override // okio.f
    public String n() {
        return D().n();
    }

    @Override // okio.f
    byte[] o() {
        return z();
    }

    @Override // okio.f
    public f p() {
        return D().p();
    }

    @Override // okio.f
    public f t() {
        return D().t();
    }

    @Override // okio.f
    public String toString() {
        return D().toString();
    }

    @Override // okio.f
    public f u() {
        return D().u();
    }

    @Override // okio.f
    public f x(int i, int i2) {
        return D().x(i, i2);
    }

    @Override // okio.f
    public f y() {
        return D().y();
    }
}
