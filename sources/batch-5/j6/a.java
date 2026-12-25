package j6;

import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a implements Cloneable {
    private int[] a;
    private int b;

    public a() {
        this.b = 0;
        this.a = new int[1];
    }

    public void j(int i8, byte[] bArr, int i9, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            int i12 = 0;
            for (int i13 = 0; i13 < 8; i13++) {
                if (f(i8)) {
                    i12 |= 1 << (7 - i13);
                }
                i8++;
            }
            bArr[i9 + i11] = (byte) i12;
        }
    }

    private void e(int i8) {
        if (i8 > (this.a.length << 5)) {
            int[] iArrI = i(i8);
            int[] iArr = this.a;
            System.arraycopy(iArr, 0, iArrI, 0, iArr.length);
            this.a = iArrI;
        }
    }

    private static int[] i(int i8) {
        return new int[(i8 + 31) / 32];
    }

    public void a(boolean z) {
        e(this.b + 1);
        if (z) {
            int[] iArr = this.a;
            int i8 = this.b;
            int i9 = i8 / 32;
            iArr[i9] = (1 << (i8 & 31)) | iArr[i9];
        }
        this.b++;
    }

    public void b(a aVar) {
        int i8 = aVar.b;
        e(this.b + i8);
        for (int i9 = 0; i9 < i8; i9++) {
            a(aVar.f(i9));
        }
    }

    public void c(int i8, int i9) {
        if (i9 < 0 || i9 > 32) {
            throw new IllegalArgumentException("Num bits must be between 0 and 32");
        }
        e(this.b + i9);
        while (i9 > 0) {
            boolean z = true;
            if (((i8 >> (i9 - 1)) & 1) != 1) {
                z = false;
            }
            a(z);
            i9--;
        }
    }

    /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
    public a clone() {
        return new a((int[]) this.a.clone(), this.b);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.b == aVar.b && Arrays.equals(this.a, aVar.a);
    }

    public boolean f(int i8) {
        return ((1 << (i8 & 31)) & this.a[i8 / 32]) != 0;
    }

    public int g() {
        return this.b;
    }

    public int h() {
        return (this.b + 7) / 8;
    }

    public int hashCode() {
        return (this.b * 31) + Arrays.hashCode(this.a);
    }

    public void k(a aVar) {
        if (this.b != aVar.b) {
            throw new IllegalArgumentException("Sizes don't match");
        }
        int i8 = 0;
        while (true) {
            int[] iArr = this.a;
            if (i8 >= iArr.length) {
                return;
            }
            iArr[i8] = iArr[i8] ^ aVar.a[i8];
            i8++;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(this.b);
        for (int i8 = 0; i8 < this.b; i8++) {
            if ((i8 & 7) == 0) {
                sb.append(' ');
            }
            sb.append(f(i8) ? 'X' : '.');
        }
        return sb.toString();
    }

    a(int[] iArr, int i8) {
        this.a = iArr;
        this.b = i8;
    }
}
