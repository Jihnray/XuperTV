package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ze, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0275ze implements ProtobufConverter {
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final C0167um fromModel(C0253ye c0253ye) {
        C0167um c0167um = new C0167um();
        c0167um.a = c0253ye.a;
        c0167um.b = c0253ye.b;
        return c0167um;
    }

    public final Object toModel(Object obj) {
        C0167um c0167um = (C0167um) obj;
        return new C0253ye(c0167um.a, c0167um.b);
    }

    public final C0253ye a(C0167um c0167um) {
        return new C0253ye(c0167um.a, c0167um.b);
    }
}
