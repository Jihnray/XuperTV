package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.data.BaseProtobufStateSerializer;
import io.appmetrica.analytics.protobuf.nano.MessageNano;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.z3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0266z3 extends BaseProtobufStateSerializer {
    public final C0244y3 a() {
        return new C0244y3();
    }

    public final MessageNano defaultValue() {
        return new C0244y3();
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final C0244y3 toState(byte[] bArr) {
        return (C0244y3) MessageNano.mergeFrom(new C0244y3(), bArr);
    }

    /* JADX INFO: renamed from: defaultValue, reason: collision with other method in class */
    public final Object m5defaultValue() {
        return new C0244y3();
    }
}
