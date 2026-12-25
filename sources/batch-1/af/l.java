package af;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected short[] f253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected byte[] f254b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected float f255c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected boolean f256d;
    protected String e;

    public l(short[] sArr, byte[] bArr, float f2, boolean z2, String str) {
        this.f253a = sArr;
        this.f254b = bArr;
        this.f255c = f2;
        this.f256d = z2;
        this.e = str;
    }

    public String a() {
        return this.e;
    }

    public short b(byte b2) {
        return this.f253a[b2 & 255];
    }

    public byte c(int i) {
        return this.f254b[i];
    }

    public float d() {
        return this.f255c;
    }
}
