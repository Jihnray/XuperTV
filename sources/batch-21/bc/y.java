package bc;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes3.dex */
public final /* synthetic */ class y implements Runnable {
    public final /* synthetic */ m0 a;
    public final /* synthetic */ String b;
    public final /* synthetic */ zb.b c;
    public final /* synthetic */ zb.c d;

    public /* synthetic */ y(m0 m0Var, String str, zb.b bVar, zb.c cVar) {
        this.a = m0Var;
        this.b = str;
        this.c = bVar;
        this.d = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m0.q(this.a, this.b, this.c, this.d);
    }
}
