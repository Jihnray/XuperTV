package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Jf implements Converter {
    public final sa a;

    public Jf() {
        this(new sa(20, 100));
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final Ei fromModel(List<String> list) {
        Nn nnA = this.a.a((List) list);
        List list2 = (List) nnA.a;
        p8[] p8VarArr = new p8[0];
        if (list2 != null) {
            p8VarArr = new p8[list2.size()];
            for (int i = 0; i < list2.size(); i++) {
                p8 p8Var = new p8();
                p8VarArr[i] = p8Var;
                p8Var.a = StringUtils.getUTF8Bytes((String) list2.get(i));
            }
        }
        nnA.b.getBytesTruncated();
        return new Ei(p8VarArr, nnA.b);
    }

    public Jf(sa saVar) {
        this.a = saVar;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final List<String> a(Ei ei) {
        throw new UnsupportedOperationException();
    }
}
