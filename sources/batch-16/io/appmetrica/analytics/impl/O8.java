package io.appmetrica.analytics.impl;

import android.content.ContentValues;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class O8 {
    public final String a;
    public String b;
    public final Long c;
    public final Long d;
    public final Long e;
    public final Long f;
    public final j7 g;
    public final cb h;
    public final Integer i;
    public final String j;
    public final Integer k;
    public final Integer l;
    public final String m;
    public final String n;
    public final J8 o;
    public final ea p;
    public final n9 q;
    public final Boolean r;
    public final Integer s;
    public final byte[] t;

    public O8(ContentValues contentValues) {
        f7 model = new g7(null, 1, null).toModel(contentValues);
        this.a = model.a().j();
        this.b = model.a().p();
        this.c = model.c();
        this.d = model.b();
        this.e = model.a().k();
        this.f = model.d();
        this.g = model.a().i();
        this.h = model.e();
        this.i = model.a().d();
        this.j = model.a().f();
        this.k = model.a().o();
        this.l = model.a().c();
        this.m = model.a().b();
        this.n = model.a().m();
        J8 j8E = model.a().e();
        this.o = j8E == null ? J8.a(null) : j8E;
        ea eaVarH = model.a().h();
        this.p = eaVarH == null ? ea.a(null) : eaVarH;
        this.q = model.a().n();
        this.r = model.a().a();
        this.s = model.a().l();
        this.t = model.a().g();
    }
}
