package io.reactivex.internal.operators.flowable;

import cf.b;
import cf.c;
import io.reactivex.Flowable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class FlowableTakePublisher<T> extends Flowable<T> {
    final long limit;
    final b<T> source;

    protected void subscribeActual(c<? super T> cVar) {
        this.source.subscribe(new FlowableTake.TakeSubscriber(cVar, this.limit));
    }

    public FlowableTakePublisher(b<T> bVar, long j) {
        this.source = bVar;
        this.limit = j;
    }
}
