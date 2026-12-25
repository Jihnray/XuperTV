package v4;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class v implements Runnable {
    final /* synthetic */ Task a;
    final /* synthetic */ w b;

    v(w wVar, Task task) {
        this.b = wVar;
        this.a = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.b.b) {
            w wVar = this.b;
            if (wVar.c != null) {
                wVar.c.onComplete(this.a);
            }
        }
    }
}
