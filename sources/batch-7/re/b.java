package re;

import java.util.logging.Level;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class b implements Runnable, l {
    private final k a = new k();
    private final c b;
    private volatile boolean c;

    @Override // java.lang.Runnable
    public void run() {
        while (true) {
            try {
                try {
                    j jVarC = this.a.c(1000);
                    if (jVarC == null) {
                        synchronized (this) {
                            jVarC = this.a.b();
                            if (jVarC == null) {
                                this.c = false;
                                this.c = false;
                                return;
                            }
                        }
                    }
                    this.b.h(jVarC);
                } catch (InterruptedException e) {
                    this.b.f().b(Level.WARNING, Thread.currentThread().getName() + " was interruppted", e);
                    this.c = false;
                    return;
                }
            } catch (Throwable th) {
                this.c = false;
                throw th;
            }
        }
    }

    b(c cVar) {
        this.b = cVar;
    }

    @Override // re.l
    public void a(q qVar, Object obj) {
        j jVarA = j.a(qVar, obj);
        synchronized (this) {
            this.a.a(jVarA);
            if (!this.c) {
                this.c = true;
                this.b.e().execute(this);
            }
        }
    }
}
