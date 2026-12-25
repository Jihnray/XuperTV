package bf;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class k {
    private int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f347b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f348c;
    private int d;
    private int[] e;

    public k(int i, int i2, int i3, int i4, int[] iArr) {
        this.a = i;
        this.f347b = i2;
        this.f348c = i3;
        this.d = i4;
        this.e = iArr;
    }

    public static int a(int i, int i2) {
        return i | (i2 << 16);
    }

    public static int b(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        return c(i | (i2 << 4), (i4 << 4) | i3, (i6 << 4) | i5, (i8 << 4) | i7);
    }

    public static int c(int i, int i2, int i3, int i4) {
        return a(i | (i2 << 8), (i4 << 8) | i3);
    }

    public int d(int i) {
        return (this.e[i >> this.a] >> ((i & this.f347b) << this.f348c)) & this.d;
    }
}
