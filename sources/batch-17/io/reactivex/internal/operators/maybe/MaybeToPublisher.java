package io.reactivex.internal.operators.maybe;

import cf.b;
import io.reactivex.MaybeSource;
import io.reactivex.functions.Function;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public enum MaybeToPublisher implements Function<MaybeSource<Object>, b<Object>> {
    INSTANCE;

    public static <T> Function<MaybeSource<T>, b<T>> instance() {
        return INSTANCE;
    }

    public b<Object> apply(MaybeSource<Object> maybeSource) {
        return new MaybeToFlowable(maybeSource);
    }
}
