package y5;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class b implements Runnable {
    public final /* synthetic */ com.google.firebase.installations.c a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ b(com.google.firebase.installations.c cVar, boolean z) {
        this.a = cVar;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.google.firebase.installations.c.b(this.a, this.b);
    }
}
