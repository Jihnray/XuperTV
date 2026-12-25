package i;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class c extends e {
    private static volatile c c;
    private static final Executor d = new Executor() { // from class: i.a
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            c.g(runnable);
        }
    };
    private static final Executor e = new Executor() { // from class: i.b
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            c.h(runnable);
        }
    };
    private e a;
    private final e b;

    public static c f() {
        if (c != null) {
            return c;
        }
        synchronized (c.class) {
            if (c == null) {
                c = new c();
            }
        }
        return c;
    }

    @Override // i.e
    public void a(Runnable runnable) {
        this.a.a(runnable);
    }

    @Override // i.e
    public boolean b() {
        return this.a.b();
    }

    @Override // i.e
    public void c(Runnable runnable) {
        this.a.c(runnable);
    }

    private c() {
        d dVar = new d();
        this.b = dVar;
        this.a = dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void g(Runnable runnable) {
        f().c(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void h(Runnable runnable) {
        f().a(runnable);
    }
}
