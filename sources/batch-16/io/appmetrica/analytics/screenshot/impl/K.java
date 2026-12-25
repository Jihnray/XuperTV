package io.appmetrica.analytics.screenshot.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.protobuf.nano.MessageNano;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class K implements Converter {
    public final M a;

    public K() {
        this(null, 1, null);
    }

    public final byte[] a(J j) {
        return MessageNano.toByteArray(this.a.fromModel(j));
    }

    public K(M m) {
        this.a = m;
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final J toModel(byte[] bArr) {
        S s;
        try {
            s = (S) MessageNano.mergeFrom(new S(), bArr);
        } catch (Throwable unused) {
            s = new S();
        }
        return this.a.toModel(s);
    }

    public final Object fromModel(Object obj) {
        return MessageNano.toByteArray(this.a.fromModel((J) obj));
    }

    public /* synthetic */ K(M m, int i, kotlin.jvm.internal.g gVar) {
        this((i & 1) != 0 ? new M(null, 1, null) : m);
    }
}
