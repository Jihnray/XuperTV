package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import io.appmetrica.analytics.coreutils.internal.logger.LoggerStorage;
import io.appmetrica.analytics.internal.CounterConfiguration;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.xi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0234xi {
    public final G4 a;
    public final Tn b;
    public final C0279zi c;
    public final C0040p0 d;
    public Ql e;
    public final Zj f;

    public C0234xi(C0040p0 c0040p0, Tn tn, G4 g4, Zj zj) {
        this(c0040p0, tn, g4, zj, new C0279zi(c0040p0, zj));
    }

    public final void a(C0209wh c0209wh) {
        Gh gh = c0209wh.e;
        Ql ql = this.e;
        if (ql != null) {
            ((I3) gh).b.setUuid(((Pl) ql).g());
        } else {
            gh.getClass();
        }
        this.c.a(c0209wh);
    }

    public C0234xi(C0040p0 c0040p0, Tn tn, G4 g4, Zj zj, C0279zi c0279zi) {
        this.d = c0040p0;
        this.a = g4;
        this.b = tn;
        this.f = zj;
        this.c = c0279zi;
    }

    public final void b(String str) {
        Cf cf = ((I3) this.a).a;
        synchronized (cf) {
            cf.a.put("PROCESS_CFG_INSTALL_REFERRER_SOURCE", str);
        }
    }

    public final void a(Pl pl) {
        this.e = pl;
        ((I3) this.a).b.setUuid(pl.g());
    }

    public final void a(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4) {
        if (mo.a(bool)) {
            ((I3) this.a).b.setLocationTracking(bool.booleanValue());
        }
        if (mo.a(bool2)) {
            ((I3) this.a).b.setDataSendingEnabled(bool2.booleanValue());
        }
        if (mo.a(bool3)) {
            ((I3) this.a).b.setAdvIdentifiersTracking(bool3.booleanValue(), bool4.booleanValue());
        }
        Q5 q5A = Q5.a();
        G4 g4 = this.a;
        a(a(q5A, g4), g4, 1, (Map) null);
    }

    public final void a(Q5 q5, Gh gh, int i, Map map) {
        String str;
        cb cbVar = cb.EVENT_TYPE_UNDEFINED;
        this.d.b();
        if (!mo.a(map)) {
            q5.setValue(hb.b(map));
            a(q5, gh);
        }
        Cf cf = new Cf(((I3) gh).a);
        CounterConfiguration counterConfiguration = new CounterConfiguration(((I3) gh).b);
        E8 e8 = gh.c;
        synchronized (gh) {
            str = gh.f;
        }
        a(new C0209wh(q5, false, i, null, new Gh(cf, counterConfiguration, e8, str)));
    }

    public static Q5 a(Q5 q5, Gh gh) {
        if (AbstractC0226x9.a.contains(Integer.valueOf(q5.d))) {
            q5.c = gh.d();
        }
        return q5;
    }

    public final void a(List list) {
        Cf cf = ((I3) this.a).a;
        synchronized (cf) {
            cf.a.put("PROCESS_CFG_CUSTOM_HOSTS", mo.a((Collection) list) ? null : new JSONArray((Collection) list).toString());
        }
    }

    public final void a(HashMap map) {
        Cf cf = ((I3) this.a).a;
        synchronized (cf) {
            cf.a.put("PROCESS_CFG_CLIDS", hb.b(map));
        }
    }

    public final void a(String str) {
        Cf cf = ((I3) this.a).a;
        synchronized (cf) {
            cf.a.put("PROCESS_CFG_DISTRIBUTION_REFERRER", str);
        }
    }

    public final C0209wh a(Rn rn, Gh gh) {
        String str;
        this.d.b();
        Tn tn = this.b;
        tn.getClass();
        Hn hn = rn.a;
        String str2 = hn == null ? "" : (String) WrapUtils.getOrDefault(hn.a, "");
        byte[] bArrFromModel = tn.a.fromModel(rn);
        PublicLogger orCreatePublicLogger = LoggerStorage.getOrCreatePublicLogger(((I3) gh).b.getApiKey());
        Set set = AbstractC0226x9.a;
        cb cbVar = cb.EVENT_TYPE_UNDEFINED;
        N3 n3 = new N3(bArrFromModel, str2, 5891, orCreatePublicLogger);
        ((Q5) n3).c = gh.d();
        HashMap map = n3.q;
        Cf cf = new Cf(((I3) gh).a);
        CounterConfiguration counterConfiguration = new CounterConfiguration(((I3) gh).b);
        E8 e8 = gh.c;
        synchronized (gh) {
            str = gh.f;
        }
        return new C0209wh(n3, true, 1, map, new Gh(cf, counterConfiguration, e8, str));
    }
}
