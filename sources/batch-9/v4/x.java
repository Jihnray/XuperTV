package v4;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class x implements Runnable {
    final /* synthetic */ Task a;
    final /* synthetic */ y b;

    x(y yVar, Task task) {
        this.b = yVar;
        this.a = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.b.b) {
            y yVar = this.b;
            if (yVar.c != null) {
                yVar.c.r0((Exception) a4.n.i(this.a.j()));
            }
        }
    }
}
