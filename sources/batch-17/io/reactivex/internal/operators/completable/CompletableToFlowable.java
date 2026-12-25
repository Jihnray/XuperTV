package io.reactivex.internal.operators.completable;

import cf.c;
import io.reactivex.CompletableSource;
import io.reactivex.Flowable;
import io.reactivex.internal.observers.SubscriberCompletableObserver;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class CompletableToFlowable<T> extends Flowable<T> {
    final CompletableSource source;

    protected void subscribeActual(c<? super T> cVar) {
        this.source.subscribe(new SubscriberCompletableObserver(cVar));
    }

    public CompletableToFlowable(CompletableSource completableSource) {
        this.source = completableSource;
    }
}
