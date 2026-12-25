package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class hg implements Converter {
    public final Zi a;
    public final C0132ta b;
    public final C0132ta c;

    public hg() {
        this(new Zi(), new C0132ta(100), new C0132ta(2048));
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final Ei fromModel(C0255yg c0255yg) {
        Ei eiFromModel;
        C0068q8 c0068q8 = new C0068q8();
        Nn nnA = this.b.a(c0255yg.a);
        c0068q8.a = StringUtils.getUTF8Bytes((String) nnA.a);
        Nn nnA2 = this.c.a(c0255yg.b);
        c0068q8.b = StringUtils.getUTF8Bytes((String) nnA2.a);
        dj djVar = c0255yg.c;
        if (djVar != null) {
            eiFromModel = this.a.fromModel(djVar);
            c0068q8.c = (C0091r8) eiFromModel.a;
        } else {
            eiFromModel = null;
        }
        return new Ei(c0068q8, new b3(b3.b(nnA, nnA2, eiFromModel)));
    }

    public hg(Zi zi, C0132ta c0132ta, C0132ta c0132ta2) {
        this.a = zi;
        this.b = c0132ta;
        this.c = c0132ta2;
    }

    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final C0255yg a(Ei ei) {
        throw new UnsupportedOperationException();
    }
}
