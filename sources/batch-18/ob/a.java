package ob;

import android.util.SparseArray;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class a implements ExecutorService, Executor {
    private e b;
    private long d;
    private long f;
    private final ArrayDeque<e> a = new ArrayDeque<>();
    private final SparseArray<c> c = new SparseArray<>();
    private final HashMap<String, Integer> e = new HashMap<>();

    /* JADX INFO: renamed from: ob.a$a, reason: collision with other inner class name */
    static final class C0014a extends kotlin.jvm.internal.l implements ee.a<t> {
        final /* synthetic */ Runnable f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0014a(Runnable runnable) {
            super(0);
            this.f = runnable;
        }

        public final void b() {
            a.this.c().remove(this.f.hashCode());
            a.this.d();
        }

        public /* bridge */ /* synthetic */ Object invoke() {
            b();
            return t.a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void d() {
        int activeCount = l.d().getActiveCount();
        int size = l.d().getQueue().size();
        if (this.a.size() > 1000) {
            l.d().setCorePoolSize(l.c());
        } else if (this.a.size() > 100) {
            l.d().setCorePoolSize(l.a());
        } else {
            l.d().setCorePoolSize(l.b());
        }
        if (size <= 10 && activeCount < l.d().getCorePoolSize()) {
            e eVarPoll = this.a.poll();
            e eVar = eVarPoll;
            this.b = eVar;
            if (eVarPoll != null) {
                if (eVar != null) {
                    this.c.put(eVar.a().hashCode(), new c(eVar.b()));
                }
                l.d().execute(this.b);
                this.b = null;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public synchronized void execute(Runnable runnable) {
        kotlin.jvm.internal.k.f(runnable, "r");
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        kotlin.jvm.internal.k.e(stackTrace, "currentThread().stackTrace");
        String strE = l.e(stackTrace);
        b(strE);
        this.a.offer(new e(runnable, strE, new C0014a(runnable)));
        if (this.b == null) {
            d();
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection) throws InterruptedException {
        kotlin.jvm.internal.k.f(collection, "tasks");
        List<Future<T>> listInvokeAll = l.d().invokeAll(collection);
        kotlin.jvm.internal.k.e(listInvokeAll, "threadPoolExecutor.invokeAll(tasks)");
        return listInvokeAll;
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> collection) {
        kotlin.jvm.internal.k.f(collection, "tasks");
        return (T) l.d().invokeAny(collection);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Callable<T> callable) {
        kotlin.jvm.internal.k.f(callable, "task");
        Future<T> futureSubmit = l.d().submit(callable);
        kotlin.jvm.internal.k.e(futureSubmit, "threadPoolExecutor.submit(task)");
        return futureSubmit;
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j, TimeUnit timeUnit) {
        kotlin.jvm.internal.k.f(timeUnit, "unit");
        return l.d().awaitTermination(j, timeUnit);
    }

    public final SparseArray<c> c() {
        return this.c;
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> collection, long j, TimeUnit timeUnit) throws InterruptedException {
        kotlin.jvm.internal.k.f(collection, "tasks");
        kotlin.jvm.internal.k.f(timeUnit, "unit");
        List<Future<T>> listInvokeAll = l.d().invokeAll(collection, j, timeUnit);
        kotlin.jvm.internal.k.e(listInvokeAll, "threadPoolExecutor.invokeAll(tasks, timeout, unit)");
        return listInvokeAll;
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> T invokeAny(Collection<? extends Callable<T>> collection, long j, TimeUnit timeUnit) {
        kotlin.jvm.internal.k.f(collection, "tasks");
        kotlin.jvm.internal.k.f(timeUnit, "unit");
        return (T) l.d().invokeAny(collection, j, timeUnit);
    }

    @Override // java.util.concurrent.ExecutorService
    public <T> Future<T> submit(Runnable runnable, T t) {
        kotlin.jvm.internal.k.f(runnable, "task");
        Future<T> futureSubmit = l.d().submit(runnable, t);
        kotlin.jvm.internal.k.e(futureSubmit, "threadPoolExecutor.submit(task, result)");
        return futureSubmit;
    }

    private final void b(String str) {
        if (i.o()) {
            int i = 0;
            if (System.currentTimeMillis() - this.d > 30000) {
                SparseArray<c> sparseArray = this.c;
                int size = sparseArray.size();
                for (int i2 = 0; i2 < size; i2++) {
                    sparseArray.keyAt(i2);
                    c cVarValueAt = sparseArray.valueAt(i2);
                    if (System.currentTimeMillis() - cVarValueAt.a() > 30000) {
                        cVarValueAt.c();
                        j.d("ThreadPool", "该任务耗时过久，请判断是否需要优化代码\n" + cVarValueAt.b(), null, 4, null);
                    }
                }
                this.d = System.currentTimeMillis();
            }
            Integer num = this.e.get(str);
            if (num == null) {
                num = 0;
            }
            int iIntValue = num.intValue() + 1;
            if (System.currentTimeMillis() - this.f > 5000 && iIntValue > 5) {
                j.d("ThreadPool", "该任务被频繁添加，请判断是否需要优化代码\n" + str, null, 4, null);
            } else {
                i = iIntValue;
            }
            this.e.put(str, Integer.valueOf(i));
            return;
        }
        this.c.clear();
        this.e.clear();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return l.d().isShutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return l.d().isTerminated();
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        l.d().shutdown();
    }

    @Override // java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        List<Runnable> listShutdownNow = l.d().shutdownNow();
        kotlin.jvm.internal.k.e(listShutdownNow, "threadPoolExecutor.shutdownNow()");
        return listShutdownNow;
    }

    @Override // java.util.concurrent.ExecutorService
    public Future<?> submit(Runnable runnable) {
        kotlin.jvm.internal.k.f(runnable, "task");
        Future<?> futureSubmit = l.d().submit(runnable);
        kotlin.jvm.internal.k.e(futureSubmit, "threadPoolExecutor.submit(task)");
        return futureSubmit;
    }
}
