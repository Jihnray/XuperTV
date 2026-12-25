package io.appmetrica.analytics.impl;

import android.os.Bundle;
import android.os.Looper;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import io.appmetrica.analytics.coreutils.internal.time.TimeProvider;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.zi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0279zi implements ek {
    public static final C0256yi e = new C0256yi();
    public static final long f;
    public static final long g;
    public final C0040p0 a;
    public final Zj b;
    public final TimeProvider c;
    public final ICommonExecutor d;

    public C0279zi(C0040p0 c0040p0, Zj zj, TimeProvider timeProvider) {
        this.a = c0040p0;
        this.b = zj;
        this.c = timeProvider;
        this.d = c4.l().g().b();
    }

    public final void a(C0209wh c0209wh) {
        Callable qg;
        ICommonExecutor iCommonExecutor = this.d;
        if (c0209wh.b) {
            Zj zj = this.b;
            qg = new d6(zj.a, zj.b, zj.c, c0209wh);
        } else {
            Zj zj2 = this.b;
            qg = new Qg(zj2.b, zj2.c, c0209wh);
        }
        iCommonExecutor.submit(qg);
    }

    public final void b(C0209wh c0209wh) {
        long jUptimeMillis = this.c.uptimeMillis();
        Zj zj = this.b;
        d6 d6Var = new d6(zj.a, zj.b, zj.c, c0209wh);
        long j = kotlin.jvm.internal.k.a(Looper.myLooper(), Looper.getMainLooper()) ? f : g;
        if (this.a.a()) {
            try {
                this.d.submit(d6Var).get(j, TimeUnit.MILLISECONDS);
            } catch (Throwable unused) {
            }
        }
        if (((yh) d6Var).c) {
            return;
        }
        try {
            d6Var.a();
            Thread.sleep(Math.max(0L, j - (this.c.uptimeMillis() - jUptimeMillis)));
        } catch (Throwable unused2) {
        }
    }

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        f = timeUnit.toMillis(1L);
        g = timeUnit.toMillis(4L);
    }

    public final void reportData(int i, Bundle bundle) {
        ICommonExecutor iCommonExecutor = this.d;
        Zj zj = this.b;
        iCommonExecutor.submit(new On(zj.b, zj.c, i, bundle));
    }

    public C0279zi(C0040p0 c0040p0, Zj zj) {
        this(c0040p0, zj, new SystemTimeProvider());
    }

    public final void a(Cf cf) {
        ICommonExecutor iCommonExecutor = this.d;
        Zj zj = this.b;
        iCommonExecutor.submit(new C0115se(zj.b, zj.c, cf));
    }

    public final void b(Cf cf) {
        ICommonExecutor iCommonExecutor = this.d;
        Zj zj = this.b;
        iCommonExecutor.submit(new Fi(zj.b, zj.c, cf));
    }
}
