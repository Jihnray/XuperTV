package v4;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class p implements Runnable {
    final /* synthetic */ Task a;
    final /* synthetic */ q b;

    p(q qVar, Task task) {
        this.b = qVar;
        this.a = task;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a.m()) {
            this.b.c.t();
            return;
        }
        try {
            this.b.c.s(this.b.b.a(this.a));
        } catch (g e) {
            if (e.getCause() instanceof Exception) {
                this.b.c.r((Exception) e.getCause());
            } else {
                this.b.c.r(e);
            }
        } catch (Exception e2) {
            this.b.c.r(e2);
        }
    }
}
