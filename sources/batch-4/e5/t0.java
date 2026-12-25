package e5;

import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import v4.Task;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class t0 {
    private static final ExecutorService a = u.c("awaitEvenIfOnMainThread task continuation executor");

    class a implements Runnable {
        final /* synthetic */ Callable a;
        final /* synthetic */ v4.i b;

        /* JADX INFO: Add missing generic type declarations: [T] */
        /* JADX INFO: renamed from: e5.t0$a$a, reason: collision with other inner class name */
        class C0008a<T> implements v4.a<T, Void> {
            C0008a() {
            }

            @Override // v4.a
            /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
            public Void a(Task<T> task) {
                if (task.o()) {
                    a.this.b.c(task.k());
                    return null;
                }
                a.this.b.b(task.j());
                return null;
            }
        }

        a(Callable callable, v4.i iVar) {
            this.a = callable;
            this.b = iVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                ((Task) this.a.call()).g(new C0008a());
            } catch (Exception e8) {
                this.b.b(e8);
            }
        }
    }

    public static <T> T d(Task<T> task) throws InterruptedException, TimeoutException {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        task.f(a, new v4.a() { // from class: e5.q0
            @Override // v4.a
            public final Object a(Task task2) {
                return t0.f(countDownLatch, task2);
            }
        });
        countDownLatch.await(4L, TimeUnit.SECONDS);
        if (task.o()) {
            return (T) task.k();
        }
        if (task.m()) {
            throw new CancellationException("Task is already canceled");
        }
        if (task.n()) {
            throw new IllegalStateException(task.j());
        }
        throw new TimeoutException();
    }

    public static <T> Task<T> e(Executor executor, Callable<Task<T>> callable) {
        v4.i iVar = new v4.i();
        executor.execute(new a(callable, iVar));
        return iVar.a();
    }

    public static <T> Task<T> i(Executor executor, Task<T> task, Task<T> task2) {
        final v4.i iVar = new v4.i();
        v4.a aVar = new v4.a() { // from class: e5.r0
            @Override // v4.a
            public final Object a(Task task3) {
                return t0.h(iVar, task3);
            }
        };
        task.f(executor, aVar);
        task2.f(executor, aVar);
        return iVar.a();
    }

    public static <T> Task<T> j(Task<T> task, Task<T> task2) {
        final v4.i iVar = new v4.i();
        v4.a aVar = new v4.a() { // from class: e5.s0
            @Override // v4.a
            public final Object a(Task task3) {
                return t0.g(iVar, task3);
            }
        };
        task.g(aVar);
        task2.g(aVar);
        return iVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object f(CountDownLatch countDownLatch, Task task) {
        countDownLatch.countDown();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Void g(v4.i iVar, Task task) {
        if (task.o()) {
            iVar.e(task.k());
            return null;
        }
        Exception excJ = task.j();
        Objects.requireNonNull(excJ);
        iVar.d(excJ);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Void h(v4.i iVar, Task task) {
        if (task.o()) {
            iVar.e(task.k());
            return null;
        }
        Exception excJ = task.j();
        Objects.requireNonNull(excJ);
        iVar.d(excJ);
        return null;
    }
}
