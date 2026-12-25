package k4;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class j implements Runnable {
    final /* synthetic */ l a;

    /* synthetic */ j(l lVar, i iVar) {
        this.a = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long jB = this.a.b();
        if (jB == -1 || e4.g.b().currentTimeMillis() <= jB) {
            return;
        }
        l.f(this.a.a);
    }
}
