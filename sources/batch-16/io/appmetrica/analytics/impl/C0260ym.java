package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.data.BaseProtobufStateSerializer;
import io.appmetrica.analytics.protobuf.nano.MessageNano;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ym, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0260ym extends BaseProtobufStateSerializer {
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final C0238xm m4defaultValue() {
        C0238xm c0238xm = new C0238xm();
        c0238xm.i = new sm();
        return c0238xm;
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final C0238xm toState(byte[] bArr) {
        return (C0238xm) MessageNano.mergeFrom(new C0238xm(), bArr);
    }
}
