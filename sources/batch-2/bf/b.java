package bf;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class b {
    protected m a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f345b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected int f346c;
    protected int d;

    public b(m mVar) {
        this.a = mVar;
    }

    public String a() {
        return this.a.c();
    }

    public int b() {
        return this.f346c;
    }

    public int c(byte b8) {
        int iB = this.a.b(b8);
        if (this.f345b == 0) {
            this.d = 0;
            this.f346c = this.a.a(iB);
        }
        int iD = this.a.d(iB, this.f345b);
        this.f345b = iD;
        this.d++;
        return iD;
    }

    public void d() {
        this.f345b = 0;
    }
}
