package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.data.BaseProtobufStateSerializer;
import io.appmetrica.analytics.protobuf.nano.MessageNano;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Z1 extends BaseProtobufStateSerializer {
    public final Y1 a() {
        return new Y1();
    }

    public final MessageNano defaultValue() {
        return new Y1();
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final Y1 toState(byte[] bArr) {
        return (Y1) MessageNano.mergeFrom(new Y1(), bArr);
    }

    /* JADX INFO: renamed from: defaultValue, reason: collision with other method in class */
    public final Object m2defaultValue() {
        return new Y1();
    }
}
