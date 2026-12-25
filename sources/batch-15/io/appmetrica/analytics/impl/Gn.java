package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Gn implements ProtobufConverter {
    public final Cl a;

    public Gn() {
        this(new Cl());
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final c6 fromModel(Hn hn) {
        c6 c6Var = new c6();
        c6Var.a = (String) WrapUtils.getOrDefault(hn.a, "");
        c6Var.b = StringUtils.correctIllFormedString((String) WrapUtils.getOrDefault(hn.b, ""));
        List<El> list = hn.c;
        if (list != null) {
            c6Var.c = this.a.fromModel(list);
        }
        Hn hn2 = hn.d;
        if (hn2 != null) {
            c6Var.d = fromModel(hn2);
        }
        List list2 = hn.e;
        int i = 0;
        if (list2 == null) {
            c6Var.e = new c6[0];
        } else {
            c6Var.e = new c6[list2.size()];
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                c6Var.e[i] = fromModel((Hn) it.next());
                i++;
            }
        }
        return c6Var;
    }

    public Gn(Cl cl) {
        this.a = cl;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final Hn a(c6 c6Var) {
        throw new UnsupportedOperationException();
    }
}
