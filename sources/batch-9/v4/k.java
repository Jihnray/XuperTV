package v4;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class k {
    @Deprecated
    public static <TResult> Task<TResult> c(Executor executor, Callable<TResult> callable) {
        a4.n.j(executor, "Executor must not be null");
        a4.n.j(callable, "Callback must not be null");
        h0 h0Var = new h0();
        executor.execute(new i0(h0Var, callable));
        return h0Var;
    }

    public static <TResult> Task<TResult> d(Exception exc) {
        h0 h0Var = new h0();
        h0Var.r(exc);
        return h0Var;
    }

    public static <TResult> Task<TResult> e(TResult tresult) {
        h0 h0Var = new h0();
        h0Var.s(tresult);
        return h0Var;
    }

    public static Task<Void> f(Collection<? extends Task<?>> collection) {
        if (collection == null || collection.isEmpty()) {
            return e(null);
        }
        Iterator<? extends Task<?>> it = collection.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                throw new NullPointerException("null tasks are not accepted");
            }
        }
        h0 h0Var = new h0();
        o oVar = new o(collection.size(), h0Var);
        Iterator<? extends Task<?>> it2 = collection.iterator();
        while (it2.hasNext()) {
            i(it2.next(), oVar);
        }
        return h0Var;
    }

    public static Task<Void> g(Task<?>... taskArr) {
        return (taskArr == null || taskArr.length == 0) ? e(null) : f(Arrays.asList(taskArr));
    }

    private static void i(Task task, n nVar) {
        Executor executor = j.b;
        task.e(executor, nVar);
        task.d(executor, nVar);
        task.a(executor, nVar);
    }

    public static <TResult> TResult a(Task<TResult> task) throws InterruptedException {
        a4.n.g();
        a4.n.j(task, "Task must not be null");
        if (task.n()) {
            return (TResult) h(task);
        }
        m mVar = new m(null);
        i(task, mVar);
        mVar.b();
        return (TResult) h(task);
    }

    public static <TResult> TResult b(Task<TResult> task, long j, TimeUnit timeUnit) throws TimeoutException {
        a4.n.g();
        a4.n.j(task, "Task must not be null");
        a4.n.j(timeUnit, "TimeUnit must not be null");
        if (task.n()) {
            return (TResult) h(task);
        }
        m mVar = new m(null);
        i(task, mVar);
        if (mVar.c(j, timeUnit)) {
            return (TResult) h(task);
        }
        throw new TimeoutException("Timed out waiting for Task");
    }

    private static Object h(Task task) throws ExecutionException {
        if (task.o()) {
            return task.k();
        }
        if (task.m()) {
            throw new CancellationException("Task is already canceled");
        }
        throw new ExecutionException(task.j());
    }
}
