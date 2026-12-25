package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Y implements Converter {
    public final C0199w7 a;
    public final C0132ta b;

    public Y() {
        this(new C0199w7(), new C0132ta(20));
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final Ei fromModel(Z z) {
        d8 d8Var = new d8();
        d8Var.b = this.a.fromModel(z.a);
        Nn nnA = this.b.a(z.b);
        d8Var.a = StringUtils.getUTF8Bytes((String) nnA.a);
        return new Ei(d8Var, new b3(b3.b(nnA)));
    }

    public Y(C0199w7 c0199w7, C0132ta c0132ta) {
        this.a = c0199w7;
        this.b = c0132ta;
    }

    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final Z a(Ei ei) {
        throw new UnsupportedOperationException();
    }
}
