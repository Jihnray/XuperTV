package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import io.appmetrica.analytics.coreutils.internal.time.TimeProvider;
import org.json.JSONObject;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.nh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0008nh extends Sg {
    public final C0160uf b;
    public final yo c;
    public final SafePackageManager d;
    public final TimeProvider e;

    public C0008nh(Y4 y4) {
        this(y4, y4.u(), C0026oa.k().t(), new SafePackageManager(), new SystemTimeProvider());
    }

    public final boolean a(Q5 q5) {
        Y4 y4 = ((Sg) this).a;
        if (this.c.d()) {
            return false;
        }
        Q5 q5A = ((lh) y4.k.a()).e ? Q5.a(q5, cb.EVENT_TYPE_APP_UPDATE) : Q5.a(q5, cb.EVENT_TYPE_INIT);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("appInstaller", (String) WrapUtils.getOrDefault(this.d.getInstallerPackageName(y4.a, y4.b.a), ""));
            C0160uf c0160uf = this.b;
            ((Q7) c0160uf).h.a(((Q7) c0160uf).a);
            jSONObject.put("preloadInfo", ((C0097rf) c0160uf.c()).b());
        } catch (Throwable unused) {
        }
        q5A.setValue(jSONObject.toString());
        l9 l9Var = y4.n;
        l9Var.a(q5A, Sk.a(l9Var.c.b(q5A), q5A.i));
        yo yoVar = this.c;
        synchronized (yoVar) {
            zo zoVar = yoVar.a;
            zoVar.a(zoVar.a().put("init_event_done", true));
        }
        this.c.a(this.e.currentTimeMillis());
        return false;
    }

    public C0008nh(Y4 y4, yo yoVar, C0160uf c0160uf, SafePackageManager safePackageManager, SystemTimeProvider systemTimeProvider) {
        super(y4);
        this.c = yoVar;
        this.b = c0160uf;
        this.d = safePackageManager;
        this.e = systemTimeProvider;
    }
}
