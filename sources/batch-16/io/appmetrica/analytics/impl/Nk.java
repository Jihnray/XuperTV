package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.data.BaseProtobufStateSerializer;
import io.appmetrica.analytics.protobuf.nano.MessageNano;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Nk extends BaseProtobufStateSerializer {
    public final Lk a() {
        return new Lk();
    }

    public final MessageNano defaultValue() {
        return new Lk();
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final Lk toState(byte[] bArr) {
        return (Lk) MessageNano.mergeFrom(new Lk(), bArr);
    }

    /* JADX INFO: renamed from: defaultValue, reason: collision with other method in class */
    public final Object m0defaultValue() {
        return new Lk();
    }
}
