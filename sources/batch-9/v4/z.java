package v4;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class z implements Runnable {
    final /* synthetic */ Task a;
    final /* synthetic */ a0 b;

    z(a0 a0Var, Task task) {
        this.b = a0Var;
        this.a = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.b.b) {
            a0 a0Var = this.b;
            if (a0Var.c != null) {
                a0Var.c.onSuccess(this.a.k());
            }
        }
    }
}
