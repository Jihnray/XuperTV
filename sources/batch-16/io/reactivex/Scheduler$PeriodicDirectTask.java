package io.reactivex;

import io.reactivex.annotations.NonNull;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.schedulers.SchedulerRunnableIntrospection;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class Scheduler$PeriodicDirectTask implements Disposable, Runnable, SchedulerRunnableIntrospection {
    volatile boolean disposed;

    @NonNull
    final Runnable run;

    @NonNull
    final Scheduler$Worker worker;

    @Override // io.reactivex.disposables.Disposable
    public void dispose() {
        this.disposed = true;
        this.worker.dispose();
    }

    @Override // io.reactivex.schedulers.SchedulerRunnableIntrospection
    public Runnable getWrappedRunnable() {
        return this.run;
    }

    @Override // io.reactivex.disposables.Disposable
    public boolean isDisposed() {
        return this.disposed;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.disposed) {
            return;
        }
        try {
            this.run.run();
        } catch (Throwable th) {
            Exceptions.throwIfFatal(th);
            this.worker.dispose();
            throw ExceptionHelper.wrapOrThrow(th);
        }
    }

    Scheduler$PeriodicDirectTask(@NonNull Runnable runnable, @NonNull Scheduler$Worker scheduler$Worker) {
        this.run = runnable;
        this.worker = scheduler$Worker;
    }
}
