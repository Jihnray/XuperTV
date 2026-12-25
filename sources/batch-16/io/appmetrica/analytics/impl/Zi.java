package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Zi implements Converter {
    public final C0136te a;
    public final m3 b;
    public final C0132ta c;
    public final C0132ta d;

    public Zi() {
        this(new C0136te(), new m3(), new C0132ta(100), new C0132ta(1000));
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final Ei fromModel(dj djVar) {
        Ei eiFromModel;
        C0091r8 c0091r8 = new C0091r8();
        Nn nnA = this.c.a(djVar.a);
        c0091r8.a = StringUtils.getUTF8Bytes((String) nnA.a);
        List<String> list = djVar.b;
        Ei eiFromModel2 = null;
        if (list != null) {
            eiFromModel = this.b.fromModel(list);
            c0091r8.b = (g8) eiFromModel.a;
        } else {
            eiFromModel = null;
        }
        Nn nnA2 = this.d.a(djVar.c);
        c0091r8.c = StringUtils.getUTF8Bytes((String) nnA2.a);
        Map<String, String> map = djVar.d;
        if (map != null) {
            eiFromModel2 = this.a.fromModel(map);
            c0091r8.d = (m8) eiFromModel2.a;
        }
        return new Ei(c0091r8, new b3(b3.b(nnA, eiFromModel, nnA2, eiFromModel2)));
    }

    public Zi(C0136te c0136te, m3 m3Var, C0132ta c0132ta, C0132ta c0132ta2) {
        this.a = c0136te;
        this.b = m3Var;
        this.c = c0132ta;
        this.d = c0132ta2;
    }

    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final dj a(Ei ei) {
        throw new UnsupportedOperationException();
    }
}
