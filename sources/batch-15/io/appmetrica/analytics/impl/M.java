package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.backport.Provider;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class M implements Provider {
    public final /* synthetic */ Context a;
    public final /* synthetic */ Hi b;
    public final /* synthetic */ N c;

    public M(N n, Context context, Hi hi) {
        this.c = n;
        this.a = context;
        this.b = hi;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.backport.Provider
    public final Object get() {
        return this.c.a.a(this.a, this.b);
    }
}
