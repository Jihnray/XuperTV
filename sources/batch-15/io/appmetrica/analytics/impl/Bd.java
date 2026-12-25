package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class Bd implements InterfaceC0025fo, InterfaceC0030j2 {
    public final String a;
    public final int b;
    public final to c;
    public final K2 d;
    public PublicLogger e = PublicLogger.getAnonymousInstance();

    public final go a() {
        go goVar = new go();
        goVar.b = this.b;
        goVar.a = this.a.getBytes();
        goVar.d = new io();
        goVar.c = new ho();
        return goVar;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0025fo
    public abstract /* synthetic */ void a(eo eoVar);

    public final K2 b() {
        return this.d;
    }

    public final String c() {
        return this.a;
    }

    public final to d() {
        return this.c;
    }

    public final int e() {
        return this.b;
    }

    public final boolean f() {
        ro roVarA = this.c.a(this.a);
        if (roVarA.a) {
            return true;
        }
        this.e.warning("Attribute " + this.a + " of type " + ((String) Pn.a.get(this.b)) + " is skipped because " + roVarA.b, new Object[0]);
        return false;
    }

    public Bd(int i, String str, to toVar, K2 k2) {
        this.b = i;
        this.a = str;
        this.c = toVar;
        this.d = k2;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0025fo
    public final void a(PublicLogger publicLogger) {
        this.e = publicLogger;
    }
}
