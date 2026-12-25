package io.appmetrica.analytics.impl;

import android.content.Context;
import android.location.Location;
import io.appmetrica.analytics.AdvIdentifiersResult;
import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.AppMetricaLibraryAdapterConfig;
import io.appmetrica.analytics.DeferredDeeplinkListener;
import io.appmetrica.analytics.DeferredDeeplinkParametersListener;
import io.appmetrica.analytics.ReporterConfig;
import io.appmetrica.analytics.StartupParamsCallback;
import io.appmetrica.analytics.coreapi.internal.executors.InterruptionSafeThread;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.y0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0241y0 implements Ua {
    public static volatile C0241y0 e;
    public static volatile boolean f;
    public static volatile boolean g;
    public final Context a;
    public final C0083r0 b;
    public final FutureTask c;
    public final Ca d;

    public static C0241y0 a(Context context) {
        C0241y0 c0241y0 = e;
        if (c0241y0 == null) {
            synchronized (C0241y0.class) {
                c0241y0 = e;
                if (c0241y0 == null) {
                    c0241y0 = new C0241y0(context);
                    c0241y0.j();
                    c4.l().c.a().execute(new RunnableC0217x0(c0241y0));
                    e = c0241y0;
                }
            }
        }
        return c0241y0;
    }

    public static void b(boolean z) {
        c().a(z, true);
    }

    public static void r() {
        g = true;
    }

    public final void c(AppMetricaConfig appMetricaConfig) {
        this.d.a(appMetricaConfig, this);
    }

    public final void d(AppMetricaConfig appMetricaConfig) {
        f().b(appMetricaConfig);
        c4.l().c.a().execute(new RunnableC0218x1(this.a));
    }

    public static synchronized boolean k() {
        return f;
    }

    public static boolean l() {
        return g;
    }

    public static synchronized boolean m() {
        C0241y0 c0241y0;
        c0241y0 = e;
        return (c0241y0 == null || !c0241y0.c.isDone() || c0241y0.f().i() == null) ? false : true;
    }

    public static synchronized void n() {
        e = null;
        f = false;
        g = false;
    }

    public static synchronized void q() {
        f = true;
    }

    public static C0241y0 s() {
        return e;
    }

    public final void b(AppMetricaLibraryAdapterConfig appMetricaLibraryAdapterConfig) {
        f().a(appMetricaLibraryAdapterConfig);
        c4.l().c.a().execute(new RunnableC0218x1(this.a));
    }

    public final Sa c(ReporterConfig reporterConfig) {
        return f().c(reporterConfig);
    }

    public final Da f() {
        try {
            return (Da) this.c.get();
        } catch (Exception e2) {
            throw new RuntimeException(e2);
        }
    }

    public final Da p() {
        Da da;
        C0083r0 c0083r0 = this.b;
        Context context = this.a;
        Ca ca = this.d;
        synchronized (c0083r0) {
            if (c0083r0.d == null) {
                if (c0083r0.a(context)) {
                    c0083r0.d = new E0();
                } else {
                    c0083r0.d = new C0(context, ca);
                }
            }
            da = c0083r0.d;
        }
        return da;
    }

    public C0241y0(Context context) {
        this.a = context;
        C0083r0 c0083r0C = c4.l().c();
        this.b = c0083r0C;
        this.d = c0083r0C.a(context, c4.l().g());
        this.c = new FutureTask(new Callable() { // from class: io.appmetrica.analytics.impl.nr
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.p();
            }
        });
    }

    public static Ic c() {
        if (m()) {
            return e.f();
        }
        return c4.l().b;
    }

    public static void clearAppEnvironment() {
        c().clearAppEnvironment();
    }

    public static void putAppEnvironmentValue(String str, String str2) {
        c().putAppEnvironmentValue(str, str2);
    }

    public static void setDataSendingEnabled(boolean z) {
        c().setDataSendingEnabled(z);
    }

    public static void setUserProfileID(String str) {
        c().setUserProfileID(str);
    }

    public final String e() {
        return f().e();
    }

    public final Map<String, String> g() {
        return f().g();
    }

    public final AdvIdentifiersResult h() {
        return f().h();
    }

    public final kc i() {
        return f().i();
    }

    public final void j() {
        S3 s3 = c4.l().c;
        Runnable runnable = new Runnable() { // from class: io.appmetrica.analytics.impl.or
            @Override // java.lang.Runnable
            public final void run() {
                this.a.o();
            }
        };
        s3.a.getClass();
        new InterruptionSafeThread(runnable, "IAA-INIT_CORE-" + Ad.a.incrementAndGet()).start();
    }

    public final void o() {
        c4.l().r.a(this.a);
        new W3(this.a).a(this.a);
        c4.l().a(this.a).a();
        this.c.run();
    }

    public final Y9 d() {
        return f().d();
    }

    public final f4 b() {
        return this.d.a();
    }

    public static void a(Location location) {
        c().a(location);
    }

    public static void a(boolean z) {
        c().a(z);
    }

    public static void a(String str, String str2) {
        c().a(str, str2);
    }

    public static void a(String str) {
        c().a(str);
    }

    public final void a(DeferredDeeplinkParametersListener deferredDeeplinkParametersListener) {
        f().a(deferredDeeplinkParametersListener);
    }

    public final void a(DeferredDeeplinkListener deferredDeeplinkListener) {
        f().a(deferredDeeplinkListener);
    }

    public final void a(ReporterConfig reporterConfig) {
        f().a(reporterConfig);
    }

    public final void a(StartupParamsCallback startupParamsCallback, List<String> list) {
        f().a(startupParamsCallback, list);
    }

    public static synchronized void a(C0241y0 c0241y0) {
        e = c0241y0;
    }

    public final Ta a() {
        return f().a();
    }
}
