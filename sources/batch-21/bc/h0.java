package bc;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class h0 implements Runnable {
    public final /* synthetic */ m0 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ String c;
    public final /* synthetic */ int d;

    public /* synthetic */ h0(m0 m0Var, int i, String str, int i2) {
        this.a = m0Var;
        this.b = i;
        this.c = str;
        this.d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m0.d(this.a, this.b, this.c, this.d);
    }
}
