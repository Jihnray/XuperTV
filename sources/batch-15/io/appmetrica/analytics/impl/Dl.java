package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Dl implements ProtobufConverter {
    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final a6 fromModel(El el) {
        a6 a6Var = new a6();
        a6Var.a = (String) WrapUtils.getOrDefault(el.a, a6Var.a);
        a6Var.b = (String) WrapUtils.getOrDefault(el.b, a6Var.b);
        a6Var.c = ((Integer) WrapUtils.getOrDefault(el.c, Integer.valueOf(a6Var.c))).intValue();
        a6Var.f = ((Integer) WrapUtils.getOrDefault(el.d, Integer.valueOf(a6Var.f))).intValue();
        a6Var.d = (String) WrapUtils.getOrDefault(el.e, a6Var.d);
        a6Var.e = ((Boolean) WrapUtils.getOrDefault(el.f, Boolean.valueOf(a6Var.e))).booleanValue();
        return a6Var;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final El a(a6 a6Var) {
        throw new UnsupportedOperationException();
    }
}
