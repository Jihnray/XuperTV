package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.networktasks.internal.BaseRequestConfig;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class jh extends N5 {
    public final Y4 b;
    public final ih c;
    public final D3 d;

    public jh(Y4 y4, ih ihVar) {
        this(y4, ihVar, new D3());
    }

    public jh(Y4 y4, ih ihVar, D3 d3) {
        super(y4.getContext(), y4.b().c());
        this.b = y4;
        this.c = ihVar;
        this.d = d3;
    }

    public final lh a() {
        return new lh(this.b);
    }

    public final BaseRequestConfig createBlankConfig() {
        return new lh(this.b);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final lh load(M5 m5) {
        lh lhVar = (lh) super.a(m5);
        lhVar.m = ((gh) ((BaseRequestConfig.DataSource) m5).componentArguments).a;
        lhVar.r = this.b.t.a();
        lhVar.w = this.b.q.a();
        gh ghVar = (gh) ((BaseRequestConfig.DataSource) m5).componentArguments;
        lhVar.d = ghVar.b;
        lhVar.e = ghVar.c;
        lhVar.f = ghVar.d;
        lhVar.i = ghVar.e;
        lhVar.g = ghVar.f;
        lhVar.h = ghVar.g;
        Boolean boolValueOf = Boolean.valueOf(ghVar.h);
        ih ihVar = this.c;
        lhVar.j = boolValueOf;
        lhVar.k = ihVar;
        gh ghVar2 = (gh) ((BaseRequestConfig.DataSource) m5).componentArguments;
        lhVar.v = ghVar2.j;
        gm gmVar = m5.a;
        m4 m4Var = gmVar.n;
        lhVar.n = m4Var.a;
        C0253ye c0253ye = gmVar.s;
        if (c0253ye != null) {
            lhVar.s = c0253ye.a;
            lhVar.t = c0253ye.b;
        }
        lhVar.o = m4Var.b;
        lhVar.q = gmVar.e;
        lhVar.p = gmVar.k;
        D3 d3 = this.d;
        Map<String, String> map = ghVar2.i;
        A3 a3F = C0026oa.I.f();
        d3.getClass();
        lhVar.u = D3.a(map, gmVar, a3F);
        lhVar.x = this.b.v.e.keySet();
        return lhVar;
    }
}
