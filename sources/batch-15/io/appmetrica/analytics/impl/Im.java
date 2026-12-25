package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Im implements ProtobufConverter {
    public final wm a(Hm hm) {
        wm wmVar = new wm();
        wmVar.a = hm.a;
        return wmVar;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object fromModel(Object obj) {
        wm wmVar = new wm();
        wmVar.a = ((Hm) obj).a;
        return wmVar;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        return new Hm(((wm) obj).a);
    }

    public final Hm a(wm wmVar) {
        return new Hm(wmVar.a);
    }
}
