package io.appmetrica.analytics.screenshot.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class c0 implements Converter {
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final P fromModel(a0 a0Var) {
        P p = new P();
        p.a = a0Var.a;
        p.b = a0Var.b;
        return p;
    }

    public final Object toModel(Object obj) {
        P p = (P) obj;
        return new a0(p.a, p.b);
    }

    public final a0 a(P p) {
        return new a0(p.a, p.b);
    }
}
