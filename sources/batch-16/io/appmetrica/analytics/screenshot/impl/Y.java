package io.appmetrica.analytics.screenshot.impl;

import io.appmetrica.analytics.coreapi.internal.data.Converter;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Y implements Converter {
    public final C0291g a;
    public final c0 b;
    public final r c;

    public Y() {
        this(null, null, null, 7, null);
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final Q fromModel(W w) {
        Q q = new Q();
        C0289e c0289e = w.a;
        q.a = c0289e != null ? this.a.fromModel(c0289e) : null;
        a0 a0Var = w.b;
        q.b = a0Var != null ? this.b.fromModel(a0Var) : null;
        C0300p c0300p = w.c;
        q.c = c0300p != null ? this.c.fromModel(c0300p) : null;
        return q;
    }

    public Y(C0291g c0291g, c0 c0Var, r rVar) {
        this.a = c0291g;
        this.b = c0Var;
        this.c = rVar;
    }

    public /* synthetic */ Y(C0291g c0291g, c0 c0Var, r rVar, int i, kotlin.jvm.internal.g gVar) {
        this((i & 1) != 0 ? new C0291g() : c0291g, (i & 2) != 0 ? new c0() : c0Var, (i & 4) != 0 ? new r() : rVar);
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final W toModel(Q q) {
        C0289e c0289e;
        a0 a0Var;
        N n = q.a;
        if (n != null) {
            this.a.getClass();
            c0289e = new C0289e(n.a);
        } else {
            c0289e = null;
        }
        P p = q.b;
        if (p != null) {
            this.b.getClass();
            a0Var = new a0(p.a, p.b);
        } else {
            a0Var = null;
        }
        O o = q.c;
        return new W(c0289e, a0Var, o != null ? this.c.toModel(o) : null);
    }
}
