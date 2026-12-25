package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.q9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0069q9 implements ProtobufConverter {
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final C0025o9 fromModel(C0047p9 c0047p9) {
        C0025o9 c0025o9 = new C0025o9();
        String str = c0047p9.a;
        if (str != null) {
            c0025o9.a = str.getBytes();
        }
        return c0025o9;
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final C0047p9 toModel(C0025o9 c0025o9) {
        return new C0047p9(new String(c0025o9.a));
    }
}
