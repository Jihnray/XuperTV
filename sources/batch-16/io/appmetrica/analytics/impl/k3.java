package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class k3 implements Converter {
    public final Hf a;
    public final C0199w7 b;
    public final C0254yf c;
    public final hg d;

    public k3() {
        this(new Hf(), new C0199w7(), new C0254yf(), new hg());
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final Ei fromModel(l3 l3Var) {
        Ei eiFromModel;
        f8 f8Var = new f8();
        Ei eiA = this.a.a(l3Var.a);
        f8Var.a = (C0024o8) eiA.a;
        f8Var.c = this.b.fromModel(l3Var.b);
        Ei eiFromModel2 = this.c.fromModel(l3Var.c);
        f8Var.d = (n8) eiFromModel2.a;
        C0255yg c0255yg = l3Var.d;
        if (c0255yg != null) {
            eiFromModel = this.d.fromModel(c0255yg);
            f8Var.b = (C0068q8) eiFromModel.a;
        } else {
            eiFromModel = null;
        }
        return new Ei(f8Var, new b3(b3.b(eiA, eiFromModel2, eiFromModel)));
    }

    public k3(Hf hf, C0199w7 c0199w7, C0254yf c0254yf, hg hgVar) {
        this.a = hf;
        this.b = c0199w7;
        this.c = c0254yf;
        this.d = hgVar;
    }

    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final l3 a(Ei ei) {
        throw new UnsupportedOperationException();
    }
}
