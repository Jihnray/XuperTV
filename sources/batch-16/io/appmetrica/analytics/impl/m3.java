package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class m3 implements Converter {
    public final sa a;

    public m3() {
        this(new sa(20, 100));
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final Ei fromModel(List<String> list) {
        Nn nnA = this.a.a((List<Object>) list);
        g8 g8Var = new g8();
        g8Var.a = StringUtils.getUTF8Bytes((List) nnA.a);
        c3 c3Var = nnA.b;
        int i = ((C0020o4) c3Var).a;
        return new Ei(g8Var, c3Var);
    }

    public m3(sa saVar) {
        this.a = saVar;
    }

    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final List<String> a(Ei ei) {
        throw new UnsupportedOperationException();
    }
}
