package z3;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class x implements Runnable {
    final /* synthetic */ t4.l a;
    final /* synthetic */ z b;

    x(z zVar, t4.l lVar) {
        this.b = zVar;
        this.a = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z.i0(this.b, this.a);
    }
}
