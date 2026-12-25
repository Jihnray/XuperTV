package io.reactivex;

import io.reactivex.annotations.NonNull;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.schedulers.SchedulerRunnableIntrospection;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class Scheduler$Worker implements Disposable {

    final class PeriodicTask implements Runnable, SchedulerRunnableIntrospection {
        long count;

        @NonNull
        final Runnable decoratedRun;
        long lastNowNanoseconds;
        final long periodInNanoseconds;

        @NonNull
        final SequentialDisposable sd;
        long startInNanoseconds;

        PeriodicTask(@NonNull long j, Runnable runnable, @NonNull long j2, SequentialDisposable sequentialDisposable, long j3) {
            this.decoratedRun = runnable;
            this.sd = sequentialDisposable;
            this.periodInNanoseconds = j3;
            this.lastNowNanoseconds = j2;
            this.startInNanoseconds = j;
        }

        @Override // io.reactivex.schedulers.SchedulerRunnableIntrospection
        public Runnable getWrappedRunnable() {
            return this.decoratedRun;
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0035 */
        @Override // java.lang.Runnable
        public void run() {
            long j;
            this.decoratedRun.run();
            if (this.sd.isDisposed()) {
                return;
            }
            Scheduler$Worker scheduler$Worker = Scheduler$Worker.this;
            TimeUnit timeUnit = TimeUnit.NANOSECONDS;
            long jNow = scheduler$Worker.now(timeUnit);
            long j2 = Scheduler.CLOCK_DRIFT_TOLERANCE_NANOSECONDS;
            long j3 = jNow + j2;
            long j4 = this.lastNowNanoseconds;
            if (j3 >= j4) {
                long j5 = this.periodInNanoseconds;
                if (jNow >= j4 + j5 + j2) {
                    long j6 = this.periodInNanoseconds;
                    long j7 = jNow + j6;
                    long j8 = this.count + 1;
                    this.count = j8;
                    this.startInNanoseconds = j7 - (j6 * j8);
                    j = j7;
                } else {
                    long j9 = this.startInNanoseconds;
                    long j10 = this.count + 1;
                    this.count = j10;
                    j = j9 + (j10 * j5);
                }
            } else {
                long j11 = this.periodInNanoseconds;
                long j12 = jNow + j11;
                long j13 = this.count + 1;
                this.count = j13;
                this.startInNanoseconds = j12 - (j11 * j13);
                j = j12;
            }
            this.lastNowNanoseconds = jNow;
            this.sd.replace(Scheduler$Worker.this.schedule(this, j - jNow, timeUnit));
        }
    }

    @NonNull
    public Disposable schedule(@NonNull Runnable runnable) {
        return schedule(runnable, 0L, TimeUnit.NANOSECONDS);
    }

    @NonNull
    public abstract Disposable schedule(@NonNull Runnable runnable, long j, @NonNull TimeUnit timeUnit);

    @NonNull
    public Disposable schedulePeriodically(@NonNull Runnable runnable, long j, long j2, @NonNull TimeUnit timeUnit) {
        SequentialDisposable sequentialDisposable = new SequentialDisposable();
        SequentialDisposable sequentialDisposable2 = new SequentialDisposable(sequentialDisposable);
        Runnable runnableOnSchedule = RxJavaPlugins.onSchedule(runnable);
        long nanos = timeUnit.toNanos(j2);
        long jNow = now(TimeUnit.NANOSECONDS);
        Disposable disposableSchedule = schedule(new PeriodicTask(jNow + timeUnit.toNanos(j), runnableOnSchedule, jNow, sequentialDisposable2, nanos), j, timeUnit);
        if (disposableSchedule == EmptyDisposable.INSTANCE) {
            return disposableSchedule;
        }
        sequentialDisposable.replace(disposableSchedule);
        return sequentialDisposable2;
    }

    public long now(@NonNull TimeUnit timeUnit) {
        return Scheduler.computeNow(timeUnit);
    }
}
