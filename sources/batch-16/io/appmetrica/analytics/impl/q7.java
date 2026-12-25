package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class q7 implements ProtobufConverter {
    public final me a;

    public q7() {
        this(null, 1, null);
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final p7 fromModel(s7 s7Var) {
        p7 p7Var = new p7();
        Long l = s7Var.a;
        if (l != null) {
            p7Var.a = l.longValue();
        }
        Long l2 = s7Var.b;
        if (l2 != null) {
            p7Var.b = l2.longValue();
        }
        Boolean bool = s7Var.c;
        if (bool != null) {
            p7Var.c = this.a.fromModel(Boolean.valueOf(bool.booleanValue())).intValue();
        }
        return p7Var;
    }

    public q7(me meVar) {
        this.a = meVar;
    }

    public /* synthetic */ q7(me meVar, int i, kotlin.jvm.internal.g gVar) {
        this((i & 1) != 0 ? new me() : meVar);
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final s7 toModel(p7 p7Var) {
        p7 p7Var2 = new p7();
        Long lValueOf = Long.valueOf(p7Var.a);
        if (lValueOf.longValue() == p7Var2.a) {
            lValueOf = null;
        }
        Long lValueOf2 = Long.valueOf(p7Var.b);
        return new s7(lValueOf, lValueOf2.longValue() != p7Var2.b ? lValueOf2 : null, this.a.a(p7Var.c));
    }
}
