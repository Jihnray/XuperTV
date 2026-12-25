package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreutils.internal.services.PackageManagerUtils;
import io.appmetrica.analytics.coreutils.internal.time.TimePassedChecker;
import io.appmetrica.analytics.internal.CounterConfigurationReporterType;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.qc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0071qc extends Y4 implements Na, Ma {
    public final mg w;
    public final C0075qg x;
    public final F6 y;

    public C0071qc(Context context, gm gmVar, R4 r4, C0044p4 c0044p4, mg mgVar, F6 f6, W4 w4) {
        this(context, r4, c0044p4, new k0(), new TimePassedChecker(), new C0113sc(context, r4, c0044p4, w4, gmVar, new lc(f6), C0026oa.k().w().c(), PackageManagerUtils.getAppVersionCodeInt(context), C0026oa.k().w(), C0026oa.k().l(), new fc()), mgVar, f6);
    }

    public final synchronized void a(C0044p4 c0044p4) {
        super.a(c0044p4);
        this.y.a(c0044p4.i);
    }

    public final void C() {
        this.w.a(this.x);
    }

    public final boolean D() {
        boolean zOptBoolean;
        yo yoVar = ((Y4) this).t;
        synchronized (yoVar) {
            zOptBoolean = yoVar.a.a().optBoolean("referrer_handled", false);
        }
        return zOptBoolean;
    }

    public final CounterConfigurationReporterType c() {
        return CounterConfigurationReporterType.MAIN;
    }

    public final void a() {
        yo yoVar = ((Y4) this).t;
        synchronized (yoVar) {
            zo zoVar = yoVar.a;
            zoVar.a(zoVar.a().put("referrer_handled", true));
        }
    }

    public C0071qc(Context context, R4 r4, C0044p4 c0044p4, k0 k0Var, TimePassedChecker timePassedChecker, C0113sc c0113sc, mg mgVar, F6 f6) {
        super(context, r4, k0Var, timePassedChecker, c0113sc, c0044p4);
        this.w = mgVar;
        Y8 y8K = k();
        y8K.a(cb.EVENT_TYPE_REGULAR, new Ig(y8K.b()));
        this.x = c0113sc.a(this);
        this.y = f6;
        C0026oa.k().x().onMainReporterCreated(new C0212wk(this, c0044p4));
    }
}
