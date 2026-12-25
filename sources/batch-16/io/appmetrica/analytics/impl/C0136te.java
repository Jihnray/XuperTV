package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.Map;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.te, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0136te implements Converter {
    public final C0202wa a;

    public C0136te() {
        this(new C0202wa(20480, 100, 1000));
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final Ei fromModel(Map<String, String> map) {
        Nn nnA = this.a.a(map);
        m8 m8Var = new m8();
        m8Var.b = ((C0020o4) nnA.b).b;
        Map map2 = (Map) nnA.a;
        if (map2 != null) {
            m8Var.a = new l8[map2.size()];
            int i = 0;
            for (Map.Entry entry : map2.entrySet()) {
                m8Var.a[i] = new l8();
                m8Var.a[i].a = StringUtils.getUTF8Bytes((String) entry.getKey());
                m8Var.a[i].b = StringUtils.getUTF8Bytes((String) entry.getValue());
                i++;
            }
        }
        c3 c3Var = nnA.b;
        int i2 = ((C0020o4) c3Var).a;
        return new Ei(m8Var, c3Var);
    }

    public C0136te(C0202wa c0202wa) {
        this.a = c0202wa;
    }

    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final Map<String, String> a(Ei ei) {
        throw new UnsupportedOperationException();
    }
}
