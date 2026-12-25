package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;
import java.util.Collection;
import java.util.List;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.yf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0254yf implements Converter {
    public final Y a;
    public final C0276zf b;

    public C0254yf() {
        this(new Y(), new C0276zf(30));
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final Ei fromModel(Af af) {
        int bytesTruncated;
        n8 n8Var = new n8();
        Ei eiFromModel = this.a.fromModel(af.a);
        n8Var.a = (d8) eiFromModel.a;
        Nn nnA = this.b.a(af.b);
        if (mo.a((Collection) nnA.a)) {
            bytesTruncated = 0;
        } else {
            n8Var.b = new d8[((List) nnA.a).size()];
            bytesTruncated = 0;
            for (int i = 0; i < ((List) nnA.a).size(); i++) {
                Ei eiFromModel2 = this.a.fromModel((Z) ((List) nnA.a).get(i));
                n8Var.b[i] = (d8) eiFromModel2.a;
                bytesTruncated += eiFromModel2.b.getBytesTruncated();
            }
        }
        return new Ei(n8Var, new b3(b3.b(eiFromModel, nnA, new b3(bytesTruncated))));
    }

    public C0254yf(Y y, C0276zf c0276zf) {
        this.a = y;
        this.b = c0276zf;
    }

    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final Af a(Ei ei) {
        throw new UnsupportedOperationException();
    }
}
