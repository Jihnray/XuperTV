package com.interactive.brasiliptv.app;

import d9.b;
import io.appmetrica.analytics.AppMetrica;
import io.appmetrica.analytics.AppMetricaConfig;
import kotlin.jvm.internal.k;
import n2.a;
import n2.e;
import n2.i;
import re.c;
import te.d;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class AppWrapper extends b {
    @Override // ua.c
    public void f() {
        i iVar = (i) ob.i.e(i.class, new Object[0]);
        d dVarA = iVar != null ? iVar.a() : null;
        e eVar = (e) ob.i.e(e.class, new Object[0]);
        d dVarA2 = eVar != null ? eVar.a() : null;
        a aVar = (a) ob.i.e(a.class, new Object[0]);
        d dVarA3 = aVar != null ? aVar.a() : null;
        re.d dVarB = c.b();
        dVarB.a(new v6.a());
        dVarB.a(new v6.b());
        if (dVarA != null) {
            dVarB.a(dVarA);
        }
        if (dVarA2 != null) {
            dVarB.a(dVarA2);
        }
        if (dVarA3 != null) {
            dVarB.a(dVarA3);
        }
        dVarB.f();
    }

    @Override // d9.b, ua.c
    protected void k() {
        System.setProperty("rx2.io-priority", "1");
        q2.b.b(this);
        o("mgs", "00");
        super.k();
    }

    @Override // ua.c, android.app.Application
    public void onCreate() {
        b9.a aVar = b9.a.a;
        b9.a.e(aVar, null, 1, null);
        k2.a aVar2 = k2.a.a;
        aVar2.d(new o6.b());
        aVar2.c(new s6.a());
        o2.b.b(new u6.a());
        q2.b.d(this);
        super.onCreate();
        b9.a.c(aVar, null, 1, null);
        AppMetricaConfig appMetricaConfigBuild = AppMetricaConfig.newConfigBuilder(aVar2.a().d()).build();
        k.e(appMetricaConfigBuild, "newConfigBuilder(AppProd…tAppMetricaKey()).build()");
        AppMetrica.activate(this, appMetricaConfigBuild);
    }
}
