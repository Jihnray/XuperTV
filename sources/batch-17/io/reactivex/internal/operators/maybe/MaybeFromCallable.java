package io.reactivex.internal.operators.maybe;

import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class MaybeFromCallable<T> extends Maybe<T> implements Callable<T> {
    final Callable<? extends T> callable;

    @Override // java.util.concurrent.Callable
    public T call() {
        return this.callable.call();
    }

    public MaybeFromCallable(Callable<? extends T> callable) {
        this.callable = callable;
    }

    protected void subscribeActual(MaybeObserver<? super T> maybeObserver) {
        Disposable disposableEmpty = Disposables.empty();
        maybeObserver.onSubscribe(disposableEmpty);
        if (!disposableEmpty.isDisposed()) {
            try {
                T tCall = this.callable.call();
                if (!disposableEmpty.isDisposed()) {
                    if (tCall == null) {
                        maybeObserver.onComplete();
                    } else {
                        maybeObserver.onSuccess(tCall);
                    }
                }
            } catch (Throwable th) {
                Exceptions.throwIfFatal(th);
                if (!disposableEmpty.isDisposed()) {
                    maybeObserver.onError(th);
                } else {
                    RxJavaPlugins.onError(th);
                }
            }
        }
    }
}
