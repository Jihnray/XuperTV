package io.reactivex.flowables;

import io.reactivex.Flowable;
import io.reactivex.annotations.Nullable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class GroupedFlowable<K, T> extends Flowable<T> {
    final K key;

    @Nullable
    public K getKey() {
        return this.key;
    }

    protected GroupedFlowable(@Nullable K k) {
        this.key = k;
    }
}
