package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class D9 implements ProtobufConverter {
    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final rm fromModel(C9 c9) {
        rm rmVar = new rm();
        if (c9 != null) {
            rmVar.a = c9.a;
        }
        return rmVar;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        return new C9(((rm) obj).a);
    }

    public final C9 a(rm rmVar) {
        return new C9(rmVar.a);
    }
}
