package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ga implements ProtobufConverter {
    public final AbstractC0005ne a;

    public ga() {
        this(new Tl());
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final sm fromModel(m4 m4Var) {
        sm smVar = new sm();
        smVar.b = m4Var.b;
        smVar.a = m4Var.a;
        smVar.c = m4Var.c;
        smVar.d = m4Var.d;
        smVar.e = m4Var.e;
        smVar.f = this.a.a(m4Var.f);
        return smVar;
    }

    public ga(Tl tl) {
        this.a = tl;
    }

    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public final m4 toModel(sm smVar) {
        k4 k4Var = new k4();
        k4Var.d = smVar.d;
        k4Var.c = smVar.c;
        k4Var.b = smVar.b;
        k4Var.a = smVar.a;
        k4Var.e = smVar.e;
        k4Var.f = this.a.a(smVar.f);
        return new m4(k4Var);
    }
}
