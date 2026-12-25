package io.reactivex.internal.util;

import io.reactivex.functions.Function;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class SorterFunction<T> implements Function<List<T>, List<T>> {
    final Comparator<? super T> comparator;

    public List<T> apply(List<T> list) {
        Collections.sort(list, this.comparator);
        return list;
    }

    public SorterFunction(Comparator<? super T> comparator) {
        this.comparator = comparator;
    }
}
