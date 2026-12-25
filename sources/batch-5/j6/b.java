package j6;

import java.util.Arrays;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class b implements Cloneable {
    private final int a;
    private final int b;
    private final int c;
    private final int[] d;

    public b(int i8, int i9) {
        if (i8 <= 0 || i9 <= 0) {
            throw new IllegalArgumentException("Both dimensions must be greater than 0");
        }
        this.a = i8;
        this.b = i9;
        int i10 = (i8 + 31) / 32;
        this.c = i10;
        this.d = new int[i10 * i9];
    }

    private String a(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(this.b * (this.a + 1));
        for (int i8 = 0; i8 < this.b; i8++) {
            for (int i9 = 0; i9 < this.a; i9++) {
                sb.append(c(i9, i8) ? str : str2);
            }
            sb.append(str3);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public b clone() {
        return new b(this.a, this.b, this.c, (int[]) this.d.clone());
    }

    public boolean c(int i8, int i9) {
        return ((this.d[(i9 * this.c) + (i8 / 32)] >>> (i8 & 31)) & 1) != 0;
    }

    public int d() {
        return this.b;
    }

    public int e() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.a == bVar.a && this.b == bVar.b && this.c == bVar.c && Arrays.equals(this.d, bVar.d);
    }

    public void f(int i8, int i9, int i10, int i11) {
        if (i9 < 0 || i8 < 0) {
            throw new IllegalArgumentException("Left and top must be nonnegative");
        }
        if (i11 <= 0 || i10 <= 0) {
            throw new IllegalArgumentException("Height and width must be at least 1");
        }
        int i12 = i10 + i8;
        int i13 = i11 + i9;
        if (i13 > this.b || i12 > this.a) {
            throw new IllegalArgumentException("The region must fit inside the matrix");
        }
        while (i9 < i13) {
            int i14 = this.c * i9;
            for (int i15 = i8; i15 < i12; i15++) {
                int[] iArr = this.d;
                int i16 = (i15 / 32) + i14;
                iArr[i16] = iArr[i16] | (1 << (i15 & 31));
            }
            i9++;
        }
    }

    public String g(String str, String str2) {
        return a(str, str2, "\n");
    }

    public int hashCode() {
        int i8 = this.a;
        return (((((((i8 * 31) + i8) * 31) + this.b) * 31) + this.c) * 31) + Arrays.hashCode(this.d);
    }

    public String toString() {
        return g("X ", "  ");
    }

    private b(int i8, int i9, int i10, int[] iArr) {
        this.a = i8;
        this.b = i9;
        this.c = i10;
        this.d = iArr;
    }
}
