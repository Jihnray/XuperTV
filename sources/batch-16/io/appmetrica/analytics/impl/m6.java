package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.coreutils.internal.logger.LoggerStorage;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class m6 implements Va {
    public final n6 a;
    public final Gh b;

    public final void a(Rn rn) {
        C0234xi c0234xi = this.a.a;
        C0209wh c0209whA = c0234xi.a(rn, this.b);
        Gh gh = c0209whA.e;
        Ql ql = c0234xi.e;
        if (ql != null) {
            ((I3) gh).b.setUuid(((Pl) ql).g());
        } else {
            gh.getClass();
        }
        c0234xi.c.b(c0209whA);
        LoggerStorage.getMainPublicOrAnonymousLogger().info("Unhandled exception received: " + rn, new Object[0]);
    }

    public m6(n6 n6Var) {
        this.a = n6Var;
        this.b = n6Var.a();
        c4.l().getClass();
    }

    public final void a(AppMetricaConfig appMetricaConfig) {
        Map map = appMetricaConfig.errorEnvironment;
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                Gh gh = this.b;
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                synchronized (gh) {
                    E8 e8 = gh.c;
                    e8.b.b(e8.a, str, str2);
                }
            }
        }
    }
}
