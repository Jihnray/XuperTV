package io.reactivex;

import io.reactivex.annotations.NonNull;
import io.reactivex.annotations.Nullable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.schedulers.NewThreadWorker;
import io.reactivex.schedulers.SchedulerRunnableIntrospection;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class Scheduler$DisposeTask implements Disposable, Runnable, SchedulerRunnableIntrospection {

    @NonNull
    final Runnable decoratedRun;

    @Nullable
    Thread runner;

    @NonNull
    final Scheduler$Worker w;

    @Override // io.reactivex.disposables.Disposable
    public void dispose() {
        if (this.runner == Thread.currentThread()) {
            Scheduler$Worker scheduler$Worker = this.w;
            if (scheduler$Worker instanceof NewThreadWorker) {
                ((NewThreadWorker) scheduler$Worker).shutdown();
                return;
            }
        }
        this.w.dispose();
    }

    @Override // io.reactivex.schedulers.SchedulerRunnableIntrospection
    public Runnable getWrappedRunnable() {
        return this.decoratedRun;
    }

    @Override // io.reactivex.disposables.Disposable
    public boolean isDisposed() {
        return this.w.isDisposed();
    }

    Scheduler$DisposeTask(@NonNull Runnable runnable, @NonNull Scheduler$Worker scheduler$Worker) {
        this.decoratedRun = runnable;
        this.w = scheduler$Worker;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.runner = Thread.currentThread();
        try {
            this.decoratedRun.run();
        } finally {
            dispose();
            this.runner = null;
        }
    }
}
