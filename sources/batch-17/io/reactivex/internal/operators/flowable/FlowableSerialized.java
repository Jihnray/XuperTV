package io.reactivex.internal.operators.flowable;

import cf.c;
import io.reactivex.Flowable;
import io.reactivex.subscribers.SerializedSubscriber;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class FlowableSerialized<T> extends AbstractFlowableWithUpstream<T, T> {
    protected void subscribeActual(c<? super T> cVar) {
        this.source.subscribe(new SerializedSubscriber(cVar));
    }

    public FlowableSerialized(Flowable<T> flowable) {
        super(flowable);
    }
}
