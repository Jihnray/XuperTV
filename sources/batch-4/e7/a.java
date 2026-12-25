package e7;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class a extends RuntimeException {
    private int a;
    private int b;

    public a(int i) {
        this.a = i;
    }

    public int a() {
        return this.a;
    }

    public int b() {
        return this.b;
    }

    public a(int i, String str) {
        super(str);
        this.a = i;
    }

    public a(int i, int i2, String str) {
        super(str);
        this.a = i;
        this.b = i2;
    }

    public a(int i, String str, Throwable th) {
        super(str, th);
        this.a = i;
    }

    public a(int i, Throwable th) {
        super(th);
        this.a = i;
    }
}
