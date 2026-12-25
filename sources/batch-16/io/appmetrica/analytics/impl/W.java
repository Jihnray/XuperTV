package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import java.util.Iterator;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class W implements ProtobufConverter {
    public final C0261yn a;

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final S5 fromModel(V v) {
        S5 s5 = new S5();
        C0239xn c0239xn = v.a;
        if (c0239xn != null) {
            s5.a = this.a.fromModel(c0239xn);
        }
        s5.b = new b6[v.b.size()];
        Iterator it = v.b.iterator();
        int i = 0;
        while (it.hasNext()) {
            s5.b[i] = this.a.fromModel((C0239xn) it.next());
            i++;
        }
        String str = v.c;
        if (str != null) {
            s5.c = str;
        }
        return s5;
    }

    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }

    public W(C0261yn c0261yn) {
        this.a = c0261yn;
    }

    public final V a(S5 s5) {
        throw new UnsupportedOperationException();
    }
}
