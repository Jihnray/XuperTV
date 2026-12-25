package bc;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class j0 implements Runnable {
    public final /* synthetic */ m0 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ String c;

    public /* synthetic */ j0(m0 m0Var, int i, String str) {
        this.a = m0Var;
        this.b = i;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m0.g(this.a, this.b, this.c);
    }
}
