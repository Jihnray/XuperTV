package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.r7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0090r7 implements Converter {
    public final q7 a;

    public C0090r7() {
        this(null, 1, null);
    }

    public final byte[] a(s7 s7Var) {
        return MessageNano.toByteArray(this.a.fromModel(s7Var));
    }

    public C0090r7(q7 q7Var) {
        this.a = q7Var;
    }

    public final Object fromModel(Object obj) {
        return MessageNano.toByteArray(this.a.fromModel((s7) obj));
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final s7 toModel(byte[] bArr) {
        p7 p7Var;
        try {
            if (bArr == null || (p7Var = (p7) MessageNano.mergeFrom(new p7(), bArr)) == null) {
                p7Var = new p7();
            }
        } catch (InvalidProtocolBufferNanoException unused) {
            p7Var = new p7();
        }
        return this.a.toModel(p7Var);
    }

    public /* synthetic */ C0090r7(q7 q7Var, int i, kotlin.jvm.internal.g gVar) {
        this((i & 1) != 0 ? new q7(null, 1, null) : q7Var);
    }
}
