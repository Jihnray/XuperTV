package io.reactivex.observables;

import io.reactivex.Observable;
import io.reactivex.annotations.Nullable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class GroupedObservable<K, T> extends Observable<T> {
    final K key;

    @Nullable
    public K getKey() {
        return this.key;
    }

    protected GroupedObservable(@Nullable K k) {
        this.key = k;
    }
}
