package kotlinx.coroutines.scheduling;

import ne.g0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class k extends h {
    public final Runnable c;

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.c.run();
        } finally {
            this.b.a();
        }
    }

    public String toString() {
        return "Task[" + g0.a(this.c) + '@' + g0.b(this.c) + ", " + this.a + ", " + this.b + ']';
    }

    public k(Runnable runnable, long j2, i iVar) {
        super(j2, iVar);
        this.c = runnable;
    }
}
