package io.appmetrica.analytics.screenshot.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class r implements Converter {
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final O fromModel(C0300p c0300p) {
        O o = new O();
        o.a = c0300p.a;
        Object[] array = c0300p.b.toArray(new String[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }
        o.c = (String[]) array;
        o.b = c0300p.c;
        return o;
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final C0300p toModel(O o) {
        return new C0300p(o.a, ud.d.u(o.c), o.b);
    }
}
