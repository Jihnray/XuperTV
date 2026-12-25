package io.reactivex.internal.operators.flowable;

import cf.b;
import cf.c;
import io.reactivex.Flowable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class FlowableFromPublisher<T> extends Flowable<T> {
    final b<? extends T> publisher;

    protected void subscribeActual(c<? super T> cVar) {
        this.publisher.subscribe(cVar);
    }

    public FlowableFromPublisher(b<? extends T> bVar) {
        this.publisher = bVar;
    }
}
