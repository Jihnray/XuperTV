package io.appmetrica.analytics.impl;

import android.content.Context;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class T extends kotlin.jvm.internal.l implements ee.a {
    public final /* synthetic */ U a;
    public final /* synthetic */ Hi b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T(U u, Hi hi) {
        super(0);
        this.a = u;
        this.b = hi;
    }

    public final Object invoke() {
        U u = this.a;
        N n = u.h;
        Context context = u.a;
        Hi hi = this.b;
        n.getClass();
        return N.a(new M(n, context, hi));
    }
}
