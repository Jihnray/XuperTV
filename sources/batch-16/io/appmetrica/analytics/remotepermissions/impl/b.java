package io.appmetrica.analytics.remotepermissions.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.protobuf.nano.MessageNano;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class b implements Converter {
    public final c a = new c();

    public final byte[] a(a aVar) {
        return MessageNano.toByteArray(this.a.fromModel(aVar));
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final a toModel(byte[] bArr) {
        return this.a.toModel((f) MessageNano.mergeFrom(new f(), bArr));
    }

    public final Object fromModel(Object obj) {
        return MessageNano.toByteArray(this.a.fromModel((a) obj));
    }
}
