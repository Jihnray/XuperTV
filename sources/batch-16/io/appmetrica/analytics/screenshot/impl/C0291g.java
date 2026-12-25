package io.appmetrica.analytics.screenshot.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;

/* JADX INFO: renamed from: io.appmetrica.analytics.screenshot.impl.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0291g implements Converter {
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final N fromModel(C0289e c0289e) {
        N n = new N();
        n.a = c0289e.a;
        return n;
    }

    public final Object toModel(Object obj) {
        return new C0289e(((N) obj).a);
    }

    public final C0289e a(N n) {
        return new C0289e(n.a);
    }
}
