package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AppMetricaDefaultValues;
import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Hf implements Converter {
    public final te a;
    public final yf b;
    public final m3 c;
    public final Jf d;
    public final ta e;
    public final ta f;

    public Hf() {
        this(new te(), new yf(), new m3(), new Jf(), new ta(100), new ta(AppMetricaDefaultValues.DEFAULT_MAX_REPORTS_IN_DATABASE_COUNT));
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final Ei fromModel(If r10) {
        Ei eiA;
        Ei eiA2;
        Ei eiA3;
        Ei eiA4;
        o8 o8Var = new o8();
        Nn nnA = this.e.a(r10.a);
        o8Var.a = StringUtils.getUTF8Bytes((String) nnA.a);
        Nn nnA2 = this.f.a(r10.b);
        o8Var.b = StringUtils.getUTF8Bytes((String) nnA2.a);
        List list = r10.c;
        Ei eiFromModel = null;
        if (list != null) {
            eiA = this.c.a(list);
            o8Var.c = (g8) eiA.a;
        } else {
            eiA = null;
        }
        Map map = r10.d;
        if (map != null) {
            eiA2 = this.a.a(map);
            o8Var.d = (m8) eiA2.a;
        } else {
            eiA2 = null;
        }
        Af af = r10.e;
        if (af != null) {
            eiA3 = this.b.a(af);
            o8Var.e = (n8) eiA3.a;
        } else {
            eiA3 = null;
        }
        Af af2 = r10.f;
        if (af2 != null) {
            eiA4 = this.b.a(af2);
            o8Var.f = (n8) eiA4.a;
        } else {
            eiA4 = null;
        }
        List<String> list2 = r10.g;
        if (list2 != null) {
            eiFromModel = this.d.fromModel(list2);
            o8Var.g = (p8[]) eiFromModel.a;
        }
        return new Ei(o8Var, new b3(b3.b(new InterfaceC0021c3[]{nnA, nnA2, eiA, eiA2, eiA3, eiA4, eiFromModel})));
    }

    public Hf(te teVar, yf yfVar, m3 m3Var, Jf jf, ta taVar, ta taVar2) {
        this.a = teVar;
        this.b = yfVar;
        this.c = m3Var;
        this.d = jf;
        this.e = taVar;
        this.f = taVar2;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    public final Object toModel(Object obj) {
        throw new UnsupportedOperationException();
    }

    public final If a(Ei ei) {
        throw new UnsupportedOperationException();
    }
}
