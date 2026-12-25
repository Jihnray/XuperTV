package bf;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class m {
    protected k a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f349b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected k f350c;
    protected int[] d;
    protected String e;

    public m(k kVar, int i, k kVar2, int[] iArr, String str) {
        this.a = kVar;
        this.f349b = i;
        this.f350c = kVar2;
        this.d = iArr;
        this.e = str;
    }

    public int a(int i) {
        return this.d[i];
    }

    public int b(byte b8) {
        return this.a.d(b8 & 255);
    }

    public String c() {
        return this.e;
    }

    public int d(int i, int i2) {
        return this.f350c.d((i2 * this.f349b) + i);
    }
}
