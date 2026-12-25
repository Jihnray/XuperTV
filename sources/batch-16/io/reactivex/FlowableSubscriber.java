package io.reactivex;

import cf.c;
import cf.d;
import io.reactivex.annotations.NonNull;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public interface FlowableSubscriber<T> extends c<T> {
    /* synthetic */ void onComplete();

    /* synthetic */ void onError(Throwable th);

    /* synthetic */ void onNext(Object obj);

    void onSubscribe(@NonNull d dVar);
}
