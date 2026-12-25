package v4;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class t implements Runnable {
    final /* synthetic */ u a;

    t(u uVar) {
        this.a = uVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.a.b) {
            u uVar = this.a;
            if (uVar.c != null) {
                uVar.c.a();
            }
        }
    }
}
