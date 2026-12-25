package io.appmetrica.analytics.impl;

import android.content.Context;
import android.os.Handler;
import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.ReporterConfig;
import io.appmetrica.analytics.coreutils.internal.ApiKeyUtils;
import io.appmetrica.analytics.coreutils.internal.logger.LoggerStorage;
import io.appmetrica.analytics.logger.appmetrica.internal.ImportantLogger;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ki implements Ta {
    public final Context a;
    public final Cf b;
    public final C0234xi c;
    public final Handler d;
    public final Pl e;
    public final C0134tc f;
    public final LinkedHashMap g;
    public final Fn h;
    public final List i;
    public ic j;
    public m6 k;

    @Override // io.appmetrica.analytics.impl.Ta
    public final Ta a() {
        return this;
    }

    public final ki b() {
        return this;
    }

    @Override // io.appmetrica.analytics.impl.Ta
    /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
    public final synchronized ic b(AppMetricaConfig appMetricaConfig, PublicLogger publicLogger, l0 l0Var) {
        ic icVar;
        icVar = this.j;
        if (icVar != null) {
            C0134tc c0134tc = this.f;
            c0134tc.getClass();
            publicLogger.info("Update anonymous config with value " + appMetricaConfig.toJson(), new Object[0]);
            ((I3) c0134tc.f).b.applyFromAnonymousConfig(appMetricaConfig);
        } else {
            this.h.a(appMetricaConfig.apiKey);
            C0134tc c0134tc2 = this.f;
            c0134tc2.getClass();
            publicLogger.info("Update anonymous config with value " + appMetricaConfig.toJson(), new Object[0]);
            ((I3) c0134tc2.f).b.applyFromAnonymousConfig(appMetricaConfig);
            icVar = new ic(this.f);
            ((J2) icVar).i = new C0048pb(this.d, icVar);
            Pl pl = this.e;
            Gh gh = ((J2) icVar).b;
            if (pl != null) {
                ((I3) gh).b.setUuid(pl.g());
            } else {
                gh.getClass();
            }
            icVar.a(appMetricaConfig, l0Var);
            icVar.k();
            this.c.f.c = new ji(icVar);
            this.g.put(appMetricaConfig.apiKey, icVar);
            this.j = icVar;
        }
        return icVar;
    }

    @Override // io.appmetrica.analytics.impl.Ta
    /* JADX INFO: renamed from: d, reason: from bridge method before code generation */
    public final synchronized ic a(AppMetricaConfig appMetricaConfig, PublicLogger publicLogger, l0 l0Var) {
        ic icVar;
        icVar = this.j;
        if (icVar != null) {
            this.f.a(appMetricaConfig, publicLogger);
            icVar.a(appMetricaConfig, l0Var);
            c4.l().getClass();
            this.g.put(appMetricaConfig.apiKey, icVar);
        } else {
            this.h.a(appMetricaConfig.apiKey);
            this.f.a(appMetricaConfig, publicLogger);
            icVar = new ic(this.f);
            ((J2) icVar).i = new C0048pb(this.d, icVar);
            Pl pl = this.e;
            Gh gh = ((J2) icVar).b;
            if (pl != null) {
                ((I3) gh).b.setUuid(pl.g());
            } else {
                gh.getClass();
            }
            icVar.a(appMetricaConfig, l0Var);
            icVar.k();
            this.c.f.c = new ji(icVar);
            this.g.put(appMetricaConfig.apiKey, icVar);
            c4.l().getClass();
            this.j = icVar;
        }
        return icVar;
    }

    public ki(Context context, Cf cf, C0234xi c0234xi, Handler handler, Pl pl) {
        this.a = context;
        this.b = cf;
        this.c = c0234xi;
        this.d = handler;
        this.e = pl;
        this.f = new C0134tc(context, cf, c0234xi, pl);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.g = linkedHashMap;
        this.h = new Fn(new mi(linkedHashMap));
        this.i = ud.j.h(new String[]{"20799a27-fa80-4b36-b2db-0f8141f24180", "0e5e9c33-f8c3-4568-86c5-2e4f57523f72"});
    }

    @Override // io.appmetrica.analytics.impl.Ta
    public final synchronized void a(ReporterConfig reporterConfig) {
        if (this.g.containsKey(reporterConfig.apiKey)) {
            LoggerStorage.getOrCreatePublicLogger(reporterConfig.apiKey).warning("Reporter with apiKey=%s already exists.", ApiKeyUtils.createPartialApiKey(reporterConfig.apiKey));
        } else {
            b(reporterConfig);
            ImportantLogger.INSTANCE.info("AppMetrica", "Activate reporter with APIKey " + ApiKeyUtils.createPartialApiKey(reporterConfig.apiKey), new Object[0]);
        }
    }

    @Override // io.appmetrica.analytics.impl.Ta
    public final synchronized Sa b(ReporterConfig reporterConfig) {
        Sa sa;
        sa = (Sa) this.g.get(reporterConfig.apiKey);
        if (sa == null) {
            if (!this.i.contains(reporterConfig.apiKey)) {
                this.e.i();
            }
            Context context = this.a;
            C0273zc c0273zc = new C0273zc(context, this.b, reporterConfig, this.c, new N9(context));
            ((J2) c0273zc).i = new C0048pb(this.d, c0273zc);
            Pl pl = this.e;
            Gh gh = ((J2) c0273zc).b;
            if (pl != null) {
                ((I3) gh).b.setUuid(pl.g());
            } else {
                gh.getClass();
            }
            c0273zc.k();
            this.g.put(reporterConfig.apiKey, c0273zc);
            sa = c0273zc;
        }
        return sa;
    }

    @Override // io.appmetrica.analytics.impl.Ta
    public final synchronized Va a(AppMetricaConfig appMetricaConfig) {
        m6 m6Var;
        m6Var = this.k;
        if (m6Var != null) {
            m6Var.a(appMetricaConfig);
        } else {
            m6 m6Var2 = new m6(new n6(this.b, this.f.e, this.c, appMetricaConfig));
            this.k = m6Var2;
            m6Var = m6Var2;
        }
        return m6Var;
    }
}
