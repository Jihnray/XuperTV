package io.reactivex.internal.operators.maybe;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.exceptions.Exceptions;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class MaybeFromFuture<T> extends Maybe<T> {
    final Future<? extends T> future;
    final long timeout;
    final TimeUnit unit;

    public MaybeFromFuture(Future<? extends T> future, long j, TimeUnit timeUnit) {
        this.future = future;
        this.timeout = j;
        this.unit = timeUnit;
    }

    protected void subscribeActual(MaybeObserver<? super T> maybeObserver) {
        T t;
        Disposable disposableEmpty = Disposables.empty();
        maybeObserver.onSubscribe(disposableEmpty);
        if (!disposableEmpty.isDisposed()) {
            try {
                long j = this.timeout;
                if (j <= 0) {
                    t = this.future.get();
                } else {
                    t = this.future.get(j, this.unit);
                }
                if (!disposableEmpty.isDisposed()) {
                    if (t == null) {
                        maybeObserver.onComplete();
                    } else {
                        maybeObserver.onSuccess(t);
                    }
                }
            } catch (Throwable th) {
                Throwable th2 = th;
                if (th2 instanceof ExecutionException) {
                    th2 = th2.getCause();
                }
                Exceptions.throwIfFatal(th2);
                if (!disposableEmpty.isDisposed()) {
                    maybeObserver.onError(th2);
                }
            }
        }
    }
}
