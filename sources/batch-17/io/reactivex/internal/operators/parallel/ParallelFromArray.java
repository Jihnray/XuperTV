package io.reactivex.internal.operators.parallel;

import cf.b;
import cf.c;
import io.reactivex.parallel.ParallelFlowable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ParallelFromArray<T> extends ParallelFlowable<T> {
    final b<T>[] sources;

    public int parallelism() {
        return this.sources.length;
    }

    public ParallelFromArray(b<T>[] bVarArr) {
        this.sources = bVarArr;
    }

    public void subscribe(c<? super T>[] cVarArr) {
        if (!validate(cVarArr)) {
            return;
        }
        int length = cVarArr.length;
        for (int i = 0; i < length; i++) {
            this.sources[i].subscribe(cVarArr[i]);
        }
    }
}
