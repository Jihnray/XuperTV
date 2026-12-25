package e5;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import v4.Task;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class h {
    private final Executor a;
    private Task<Void> b = v4.k.e(null);
    private final Object c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ThreadLocal<Boolean> f491d = new ThreadLocal<>();

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            h.this.f491d.set(Boolean.TRUE);
        }
    }

    class b implements Callable<Void> {
        final /* synthetic */ Runnable a;

        b(Runnable runnable) {
            this.a = runnable;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
        public Void call() {
            this.a.run();
            return null;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class c<T> implements v4.a<Void, T> {
        final /* synthetic */ Callable a;

        c(Callable callable) {
            this.a = callable;
        }

        @Override // v4.a
        public T a(Task<Void> task) {
            return (T) this.a.call();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    class d<T> implements v4.a<T, Void> {
        @Override // v4.a
        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public Void a(Task<T> task) {
            return null;
        }

        d() {
        }
    }

    private <T> Task<Void> d(Task<T> task) {
        return task.f(this.a, new d());
    }

    private boolean e() {
        return Boolean.TRUE.equals(this.f491d.get());
    }

    private <T> v4.a<Void, T> f(Callable<T> callable) {
        return new c(callable);
    }

    public Executor c() {
        return this.a;
    }

    Task<Void> g(Runnable runnable) {
        return h(new b(runnable));
    }

    public <T> Task<T> h(Callable<T> callable) {
        Task taskF;
        synchronized (this.c) {
            taskF = this.b.f(this.a, f(callable));
            this.b = d(taskF);
        }
        return taskF;
    }

    public <T> Task<T> i(Callable<Task<T>> callable) {
        Task taskH;
        synchronized (this.c) {
            taskH = this.b.h(this.a, f(callable));
            this.b = d(taskH);
        }
        return taskH;
    }

    public h(Executor executor) {
        this.a = executor;
        executor.execute(new a());
    }

    public void b() {
        if (e()) {
        } else {
            throw new IllegalStateException("Not running on background worker thread as intended.");
        }
    }
}
