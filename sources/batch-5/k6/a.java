package k6;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f195h = new a(4201, 4096, 1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final a f196i = new a(1033, 1024, 1);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final a f197j;
    public static final a k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final a f198l;
    public static final a m;
    public static final a n;
    public static final a o;
    private final int[] a;
    private final int[] b;
    private final b c;
    private final b d;
    private final int e;
    private final int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f199g;

    static int a(int i8, int i9) {
        return i8 ^ i9;
    }

    static {
        a aVar = new a(67, 64, 1);
        f197j = aVar;
        k = new a(19, 16, 1);
        f198l = new a(285, 256, 0);
        a aVar2 = new a(301, 256, 1);
        m = aVar2;
        n = aVar2;
        o = aVar;
    }

    b b(int i8, int i9) {
        if (i8 < 0) {
            throw new IllegalArgumentException();
        }
        if (i9 == 0) {
            return this.c;
        }
        int[] iArr = new int[i8 + 1];
        iArr[0] = i9;
        return new b(this, iArr);
    }

    int c(int i8) {
        return this.a[i8];
    }

    public int d() {
        return this.f199g;
    }

    b e() {
        return this.c;
    }

    int f(int i8) {
        if (i8 != 0) {
            return this.a[(this.e - this.b[i8]) - 1];
        }
        throw new ArithmeticException();
    }

    int g(int i8) {
        if (i8 != 0) {
            return this.b[i8];
        }
        throw new IllegalArgumentException();
    }

    int h(int i8, int i9) {
        if (i8 == 0 || i9 == 0) {
            return 0;
        }
        int[] iArr = this.a;
        int[] iArr2 = this.b;
        return iArr[(iArr2[i8] + iArr2[i9]) % (this.e - 1)];
    }

    public String toString() {
        return "GF(0x" + Integer.toHexString(this.f) + ',' + this.e + ')';
    }

    public a(int i8, int i9, int i10) {
        this.f = i8;
        this.e = i9;
        this.f199g = i10;
        this.a = new int[i9];
        this.b = new int[i9];
        int i11 = 1;
        for (int i12 = 0; i12 < i9; i12++) {
            this.a[i12] = i11;
            i11 <<= 1;
            if (i11 >= i9) {
                i11 = (i11 ^ i8) & (i9 - 1);
            }
        }
        for (int i13 = 0; i13 < i9 - 1; i13++) {
            this.b[this.a[i13]] = i13;
        }
        this.c = new b(this, new int[]{0});
        this.d = new b(this, new int[]{1});
    }
}
