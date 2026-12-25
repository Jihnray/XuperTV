package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.protobuf.nano.MessageNano;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class mb implements Converter {
    public final Nc a;

    public mb() {
        this(new Nc(new Sn()));
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final byte[] fromModel(Rn rn) {
        return MessageNano.toByteArray((MessageNano) this.a.a.fromModel(rn));
    }

    public mb(Nc nc) {
        this.a = nc;
    }

    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final Rn a(byte[] bArr) {
        throw new UnsupportedOperationException();
    }
}
