package io.appmetrica.analytics.impl;

import android.os.Handler;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class S3 {
    public final R3 a;
    public volatile A9 b;
    public volatile A9 c;

    public S3() {
        this(new R3());
    }

    public S3(R3 r3) {
        this.a = r3;
    }

    public final IHandlerExecutor a() {
        if (this.b == null) {
            synchronized (this) {
                if (this.b == null) {
                    this.a.getClass();
                    db dbVarA = A9.a("IAA-CDE");
                    this.b = new A9(dbVarA, dbVarA.getLooper(), new Handler(dbVarA.getLooper()));
                }
            }
        }
        return this.b;
    }

    public final ICommonExecutor b() {
        if (this.c == null) {
            synchronized (this) {
                if (this.c == null) {
                    this.a.getClass();
                    db dbVarA = A9.a("IAA-CRS");
                    this.c = new A9(dbVarA, dbVarA.getLooper(), new Handler(dbVarA.getLooper()));
                }
            }
        }
        return this.c;
    }
}
