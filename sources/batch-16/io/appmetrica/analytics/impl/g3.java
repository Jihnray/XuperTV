package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class g3 implements ProtobufConverter {
    public final C0059pm a(e3 e3Var) {
        C0059pm c0059pm = new C0059pm();
        c0059pm.a = e3Var.a;
        return c0059pm;
    }

    public final Object fromModel(Object obj) {
        C0059pm c0059pm = new C0059pm();
        c0059pm.a = ((e3) obj).a;
        return c0059pm;
    }

    public final Object toModel(Object obj) {
        return new e3(((C0059pm) obj).a);
    }

    public final e3 a(C0059pm c0059pm) {
        return new e3(c0059pm.a);
    }
}
