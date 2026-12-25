package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.data.BaseProtobufStateSerializer;
import io.appmetrica.analytics.protobuf.nano.MessageNano;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class jf extends BaseProtobufStateSerializer {
    public final C0030of a() {
        return new C0030of();
    }

    public final MessageNano defaultValue() {
        return new C0030of();
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final C0030of toState(byte[] bArr) {
        return (C0030of) MessageNano.mergeFrom(new C0030of(), bArr);
    }

    /* JADX INFO: renamed from: defaultValue, reason: collision with other method in class */
    public final Object m3defaultValue() {
        return new C0030of();
    }
}
