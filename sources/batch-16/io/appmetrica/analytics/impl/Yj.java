package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import io.appmetrica.analytics.coreutils.internal.time.TimeProvider;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Yj {
    public volatile long a;
    public af b;
    public TimeProvider c;

    public final synchronized long a() {
        return (System.currentTimeMillis() / 1000) + this.a;
    }

    public final synchronized void b() {
        this.b.d(false);
        this.b.b();
    }

    public final synchronized long d() {
        return this.a;
    }

    public final synchronized void e() {
        a(C0026oa.I.y(), new SystemTimeProvider());
    }

    public final synchronized boolean f() {
        return this.b.b(true);
    }

    public static Yj c() {
        return Xj.a;
    }

    public final synchronized void a(long j, Long l) {
        this.a = (j - this.c.currentTimeMillis()) / 1000;
        boolean z = true;
        if (this.b.b(true)) {
            if (l != null) {
                long jAbs = Math.abs(j - this.c.currentTimeMillis());
                af afVar = this.b;
                if (jAbs <= TimeUnit.SECONDS.toMillis(l.longValue())) {
                    z = false;
                }
                afVar.d(z);
            } else {
                this.b.d(false);
            }
        }
        this.b.d(this.a);
        this.b.b();
    }

    public final void a(af afVar, TimeProvider timeProvider) {
        this.b = afVar;
        this.a = afVar.a(0);
        this.c = timeProvider;
    }
}
