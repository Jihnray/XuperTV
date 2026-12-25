package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class AbstractC0026g {
    public final Y4 a;
    public final Rk b;
    public final Vk c;
    public final Qk d;
    public final Sa e;
    public final SystemTimeProvider f;

    public final /* bridge */ Ek a(Object obj) {
        return a((Fk) obj);
    }

    public final Ek a(Fk fk) {
        if (this.c.h()) {
            this.e.reportEvent("create session with non-empty storage");
        }
        Y4 y4 = this.a;
        Vk vk = this.c;
        long jA = this.b.a();
        Vk vk2 = this.c;
        vk2.a("SESSION_ID", Long.valueOf(jA));
        vk2.a("SESSION_SLEEP_START", Long.valueOf(fk.a));
        vk2.a("SESSION_INIT_TIME", Long.valueOf(fk.a));
        vk2.a("SESSION_COUNTER_ID", 0L);
        vk2.a("SESSION_IS_ALIVE_REPORT_NEEDED", Boolean.TRUE);
        vk2.b();
        this.a.e.a(jA, this.d.a, TimeUnit.MILLISECONDS.toSeconds(fk.b));
        return new Ek(y4, vk, a(), new SystemTimeProvider());
    }

    public final Ek b() {
        if (this.c.h()) {
            return new Ek(this.a, this.c, a(), this.f);
        }
        return null;
    }

    public AbstractC0026g(Y4 y4, Rk rk, Vk vk, Qk qk, Sa sa, SystemTimeProvider systemTimeProvider) {
        this.a = y4;
        this.b = rk;
        this.c = vk;
        this.d = qk;
        this.e = sa;
        this.f = systemTimeProvider;
    }

    public final Hk a() {
        Gk gk = new Gk(this.d);
        gk.g = this.c.i();
        gk.f = this.c.c.a("SESSION_COUNTER_ID");
        gk.d = this.c.c.a("SESSION_INIT_TIME");
        gk.c = this.c.c.a("SESSION_ID");
        gk.h = this.c.c.a("SESSION_SLEEP_START");
        gk.a = this.c.c.a("SESSION_LAST_EVENT_OFFSET");
        return new Hk(gk);
    }
}
