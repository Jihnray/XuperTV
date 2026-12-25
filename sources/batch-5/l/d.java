package l;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d {
    private int[] a;
    private int b;
    private int c;
    private int d;

    public d() {
        this(8);
    }

    public d(int i8) {
        if (i8 < 1) {
            throw new IllegalArgumentException("capacity must be >= 1");
        }
        if (i8 > 1073741824) {
            throw new IllegalArgumentException("capacity must be <= 2^30");
        }
        i8 = Integer.bitCount(i8) != 1 ? Integer.highestOneBit(i8 - 1) << 1 : i8;
        this.d = i8 - 1;
        this.a = new int[i8];
    }

    private void c() {
        int[] iArr = this.a;
        int length = iArr.length;
        int i8 = this.b;
        int i9 = length - i8;
        int i10 = length << 1;
        if (i10 < 0) {
            throw new RuntimeException("Max array capacity exceeded");
        }
        int[] iArr2 = new int[i10];
        System.arraycopy(iArr, i8, iArr2, 0, i9);
        System.arraycopy(this.a, 0, iArr2, i9, this.b);
        this.a = iArr2;
        this.b = 0;
        this.c = length;
        this.d = i10 - 1;
    }

    public void a(int i8) {
        int[] iArr = this.a;
        int i9 = this.c;
        iArr[i9] = i8;
        int i10 = this.d & (i9 + 1);
        this.c = i10;
        if (i10 == this.b) {
            c();
        }
    }

    public void b() {
        this.c = this.b;
    }

    public int d(int i8) {
        if (i8 < 0 || i8 >= g()) {
            throw new ArrayIndexOutOfBoundsException();
        }
        return this.a[this.d & (this.b + i8)];
    }

    public int e() {
        int i8 = this.b;
        int i9 = this.c;
        if (i8 != i9) {
            return this.a[(i9 - 1) & this.d];
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public int f() {
        int i8 = this.b;
        int i9 = this.c;
        if (i8 == i9) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int i10 = this.d & (i9 - 1);
        int i11 = this.a[i10];
        this.c = i10;
        return i11;
    }

    public int g() {
        return (this.c - this.b) & this.d;
    }
}
