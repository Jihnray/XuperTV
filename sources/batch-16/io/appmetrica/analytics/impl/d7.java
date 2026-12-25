package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.protobuf.nano.InvalidProtocolBufferNanoException;
import io.appmetrica.analytics.protobuf.nano.MessageNano;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class d7 implements Converter {
    public final c7 a;

    public d7() {
        this(null, 1, null);
    }

    public final byte[] a(e7 e7Var) {
        return MessageNano.toByteArray(this.a.fromModel(e7Var));
    }

    public d7(c7 c7Var) {
        this.a = c7Var;
    }

    public final Object fromModel(Object obj) {
        return MessageNano.toByteArray(this.a.fromModel((e7) obj));
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final e7 toModel(byte[] bArr) {
        n7 n7Var;
        try {
            if (bArr == null || (n7Var = (n7) MessageNano.mergeFrom(new n7(), bArr)) == null) {
                n7Var = new n7();
            }
        } catch (InvalidProtocolBufferNanoException unused) {
            n7Var = new n7();
        }
        return this.a.toModel(n7Var);
    }

    public /* synthetic */ d7(c7 c7Var, int i, kotlin.jvm.internal.g gVar) {
        if ((i & 1) != 0) {
            c7Var = new c7(null, null, 3, null);
        }
        this(c7Var);
    }
}
