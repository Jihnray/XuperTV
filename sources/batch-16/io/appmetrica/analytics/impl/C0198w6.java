package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.w6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0198w6 implements ProtobufConverter {
    public final Fg a;

    public C0198w6() {
        this(new Fg());
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final Y5 fromModel(C0176v6 c0176v6) {
        Y5 y5A = this.a.a(c0176v6.a);
        y5A.g = 1;
        X5 x5 = new X5();
        y5A.h = x5;
        x5.a = StringUtils.correctIllFormedString(c0176v6.b);
        return y5A;
    }

    public C0198w6(Fg fg) {
        this.a = fg;
    }

    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final C0176v6 a(Y5 y5) {
        throw new UnsupportedOperationException();
    }
}
