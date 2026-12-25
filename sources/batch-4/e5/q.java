package e5;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class q implements Thread.UncaughtExceptionHandler {
    private final a a;
    private final l5.i b;
    private final Thread.UncaughtExceptionHandler c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b5.a f511d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicBoolean f512e = new AtomicBoolean(false);

    interface a {
        void a(l5.i iVar, Thread thread, Throwable th);
    }

    private boolean b(Thread thread, Throwable th) {
        if (thread == null) {
            b5.f.f().d("Crashlytics will not record uncaught exception; null thread");
            return false;
        }
        if (th == null) {
            b5.f.f().d("Crashlytics will not record uncaught exception; null throwable");
            return false;
        }
        if (!this.f511d.b()) {
            return true;
        }
        b5.f.f().b("Crashlytics will not record uncaught exception; native crash exists for session.");
        return false;
    }

    boolean a() {
        return this.f512e.get();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Thread$UncaughtExceptionHandler] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Thread$UncaughtExceptionHandler] */
    /* JADX WARN: Type inference failed for: r2v3, types: [b5.f] */
    /* JADX WARN: Type inference failed for: r3v1, types: [b5.f] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Thread] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.Thread] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.util.concurrent.atomic.AtomicBoolean] */
    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        ?? r0 = "Completed exception processing. Invoking default exception handler.";
        this.f512e.set(true);
        try {
            try {
                if (b(thread, th)) {
                    this.a.a(this.b, thread, th);
                } else {
                    b5.f.f().b("Uncaught exception will not be recorded by Crashlytics.");
                }
            } catch (Exception e8) {
                b5.f.f().e("An error occurred in the uncaught exception handler", e8);
            }
        } finally {
            b5.f.f().b(r0);
            this.c.uncaughtException(thread, th);
            this.f512e.set(false);
        }
    }

    public q(a aVar, l5.i iVar, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, b5.a aVar2) {
        this.a = aVar;
        this.b = iVar;
        this.c = uncaughtExceptionHandler;
        this.f511d = aVar2;
    }
}
