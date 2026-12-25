package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.data.BaseProtobufStateSerializer;
import io.appmetrica.analytics.protobuf.nano.MessageNano;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class R8 extends BaseProtobufStateSerializer {
    public final C0179v9 a() {
        return new C0179v9();
    }

    public final MessageNano defaultValue() {
        return new C0179v9();
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final C0179v9 toState(byte[] bArr) {
        return (C0179v9) MessageNano.mergeFrom(new C0179v9(), bArr);
    }

    /* JADX INFO: renamed from: defaultValue, reason: collision with other method in class */
    public final Object m1defaultValue() {
        return new C0179v9();
    }
}
