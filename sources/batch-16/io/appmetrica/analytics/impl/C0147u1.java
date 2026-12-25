package io.appmetrica.analytics.impl;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.location.Location;
import android.webkit.WebView;
import io.appmetrica.analytics.AdRevenue;
import io.appmetrica.analytics.AnrListener;
import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.DeferredDeeplinkListener;
import io.appmetrica.analytics.DeferredDeeplinkParametersListener;
import io.appmetrica.analytics.ExternalAttribution;
import io.appmetrica.analytics.ReporterConfig;
import io.appmetrica.analytics.Revenue;
import io.appmetrica.analytics.StartupParamsCallback;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.coreutils.internal.logger.LoggerStorage;
import io.appmetrica.analytics.ecommerce.ECommerceEvent;
import io.appmetrica.analytics.internal.IdentifiersResult;
import io.appmetrica.analytics.internal.js.AppMetricaInitializerJsInterface;
import io.appmetrica.analytics.internal.js.AppMetricaJsInterface;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import io.appmetrica.analytics.modulesapi.internal.client.adrevenue.ModuleAdRevenueProcessor;
import io.appmetrica.analytics.profile.UserProfile;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.u1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0147u1 {
    public final C0263z0 a;
    public final Io b;
    public final C0055pi c;
    public final E7 d;
    public final il e;
    public final B2 f;
    public final hn g;
    public final Xk h;

    public C0147u1(C0263z0 c0263z0, B2 b2, il ilVar, Io io2, hn hnVar, C0055pi c0055pi, E7 e7, Xk xk) {
        this.a = c0263z0;
        this.b = io2;
        this.c = c0055pi;
        this.d = e7;
        this.f = b2;
        this.g = hnVar;
        this.e = ilVar;
        this.h = xk;
    }

    public static IHandlerExecutor c() {
        return c4.l().c.a();
    }

    public final void a(final Context context, final AppMetricaConfig appMetricaConfig) {
        B2 b2 = this.f;
        b2.f.a(context);
        b2.b.a(appMetricaConfig);
        hn hnVar = this.g;
        Context applicationContext = context.getApplicationContext();
        hnVar.e.a(applicationContext);
        PublicLogger orCreatePublicLogger = LoggerStorage.getOrCreatePublicLogger(appMetricaConfig.apiKey);
        if (((Boolean) WrapUtils.getOrDefault(appMetricaConfig.sessionsAutoTrackingEnabled, Boolean.TRUE)).booleanValue()) {
            orCreatePublicLogger.info("Session auto tracking enabled", new Object[0]);
            hnVar.d.a();
        } else {
            orCreatePublicLogger.info("Session auto tracking disabled", new Object[0]);
        }
        hnVar.a.getClass();
        C0241y0 c0241y0A = C0241y0.a(applicationContext);
        c0241y0A.d.a(appMetricaConfig, c0241y0A);
        IHandlerExecutor iHandlerExecutorC = c();
        ((A9) iHandlerExecutorC).b.post(new Runnable() { // from class: io.appmetrica.analytics.impl.fr
            @Override // java.lang.Runnable
            public final void run() {
                this.a.b(context, appMetricaConfig);
            }
        });
        this.a.getClass();
        C0263z0.b();
    }

    public final String b() {
        this.a.getClass();
        C0241y0 c0241y0 = C0241y0.e;
        if (c0241y0 == null) {
            return null;
        }
        return c0241y0.f().e();
    }

    public final kc d() {
        this.a.getClass();
        return C0241y0.e.f().i();
    }

    public final void e() {
        d().a.a(this.h.a());
    }

    public final void f() {
        this.f.a.a(null);
        this.g.getClass();
        IHandlerExecutor iHandlerExecutorC = c();
        ((A9) iHandlerExecutorC).b.post(new W0(this));
    }

    public final void c(Activity activity) {
        this.f.a.a(null);
        this.g.getClass();
        IHandlerExecutor iHandlerExecutorC = c();
        ((A9) iHandlerExecutorC).b.post(new h1(this, activity));
    }

    public final void b(Context context, AppMetricaConfig appMetricaConfig) {
        C0263z0 c0263z0 = this.a;
        Context applicationContext = context.getApplicationContext();
        c0263z0.getClass();
        C0241y0 c0241y0A = C0241y0.a(applicationContext);
        c0241y0A.f().b(this.d.a(appMetricaConfig));
        Context context2 = c0241y0A.a;
        ((A9) c4.l().c.a()).execute(new RunnableC0218x1(context2));
    }

    public final void e(String str) {
        this.f.getClass();
        this.g.getClass();
        IHandlerExecutor iHandlerExecutorC = c();
        ((A9) iHandlerExecutorC).b.post(new U0(this, str));
    }

    public final void d(String str) {
        B2 b2 = this.f;
        b2.a.a(null);
        b2.j.a(str);
        this.g.getClass();
        IHandlerExecutor iHandlerExecutorC = c();
        ((A9) iHandlerExecutorC).b.post(new P0(this, str));
    }

    public C0147u1() {
        this(c4.l().d(), new Io());
    }

    public final void c(String str, String str2) {
        B2 b2 = this.f;
        b2.a.a(null);
        b2.s.a(str);
        this.g.getClass();
        IHandlerExecutor iHandlerExecutorC = c();
        ((A9) iHandlerExecutorC).b.post(new RunnableC0041p1(this, str, str2));
    }

    public C0147u1(C0263z0 c0263z0, Io io2) {
        this(c0263z0, new B2(c0263z0), new il(c0263z0), io2, new hn(c0263z0, io2), C0055pi.a(), c4.l().j(), c4.l().o());
    }

    public final void d(String str, String str2) {
        B2 b2 = this.f;
        b2.a.a(null);
        if (b2.o.a(str).a) {
            this.g.getClass();
            IHandlerExecutor iHandlerExecutorC = c();
            ((A9) iHandlerExecutorC).b.post(new e1(this, str, str2));
        }
    }

    public final void b(String str) {
        B2 b2 = this.f;
        b2.a.a(null);
        b2.s.a(str);
        this.g.getClass();
        IHandlerExecutor iHandlerExecutorC = c();
        ((A9) iHandlerExecutorC).b.post(new RunnableC0017o1(this, str));
    }

    public final void c(boolean z) {
        this.f.getClass();
        this.g.getClass();
        IHandlerExecutor iHandlerExecutorC = c();
        ((A9) iHandlerExecutorC).b.post(new R0(this, z));
    }

    public final void a(Activity activity) {
        this.f.a.a(null);
        this.g.getClass();
        IHandlerExecutor iHandlerExecutorC = c();
        ((A9) iHandlerExecutorC).b.post(new n1(this, activity));
    }

    public final void b(Activity activity) {
        B2 b2 = this.f;
        b2.a.a(null);
        b2.c.a(activity);
        this.g.getClass();
        Intent intentA = hn.a(activity);
        IHandlerExecutor iHandlerExecutorC = c();
        ((A9) iHandlerExecutorC).b.post(new M0(this, intentA));
    }

    public final void c(String str) {
        if (this.e.a((Void) null).a && this.f.n.a(str).a) {
            this.g.getClass();
            IHandlerExecutor iHandlerExecutorC = c();
            ((A9) iHandlerExecutorC).b.post(new f1(this, str));
        }
    }

    public final void a(Application application) {
        this.f.e.a(application);
        this.g.c.a(application);
        IHandlerExecutor iHandlerExecutorC = c();
        ((A9) iHandlerExecutorC).b.post(new Runnable() { // from class: io.appmetrica.analytics.impl.er
            @Override // java.lang.Runnable
            public final void run() {
                this.a.e();
            }
        });
    }

    public final void b(boolean z) {
        this.f.getClass();
        this.g.getClass();
        IHandlerExecutor iHandlerExecutorC = c();
        ((A9) iHandlerExecutorC).b.post(new T0(this, z));
    }

    public final void b(String str, String str2) {
        this.f.l.a(str);
        this.g.getClass();
        IHandlerExecutor iHandlerExecutorC = c();
        ((A9) iHandlerExecutorC).b.post(new c1(this, str, str2));
    }

    public final void a(String str, Map<String, Object> map) {
        B2 b2 = this.f;
        b2.a.a(null);
        b2.s.a(str);
        this.g.getClass();
        List listFromMap = CollectionUtils.getListFromMap(map);
        IHandlerExecutor iHandlerExecutorC = c();
        ((A9) iHandlerExecutorC).b.post(new RunnableC0063q1(this, str, listFromMap));
    }

    public final void b(final Object... objArr) {
        this.f.a.a(null);
        this.g.getClass();
        IHandlerExecutor iHandlerExecutorC = c();
        ((A9) iHandlerExecutorC).b.post(new Runnable() { // from class: io.appmetrica.analytics.impl.gr
            @Override // java.lang.Runnable
            public final void run() {
                C0147u1.a(objArr);
            }
        });
    }

    public final void a(String str, Throwable th) {
        B2 b2 = this.f;
        b2.a.a(null);
        b2.t.a(str);
        this.g.getClass();
        if (th == null) {
            th = new O1();
            th.fillInStackTrace();
        }
        IHandlerExecutor iHandlerExecutorC = c();
        ((A9) iHandlerExecutorC).b.post(new RunnableC0084r1(this, str, th));
    }

    public final void b(Context context) {
        this.f.f.a(context);
        this.g.e.a(context);
        this.a.getClass();
        C0241y0.a(context);
    }

    public final void a(String str, String str2, Throwable th) {
        B2 b2 = this.f;
        b2.a.a(null);
        b2.u.a(str);
        this.g.getClass();
        IHandlerExecutor iHandlerExecutorC = c();
        ((A9) iHandlerExecutorC).b.post(new RunnableC0104s1(this, str, str2, th));
    }

    public final void a(Throwable th) {
        B2 b2 = this.f;
        b2.a.a(null);
        b2.v.a(th);
        this.g.getClass();
        IHandlerExecutor iHandlerExecutorC = c();
        ((A9) iHandlerExecutorC).b.post(new RunnableC0123t1(this, th));
    }

    public final void a(String str) {
        B2 b2 = this.f;
        b2.a.a(null);
        b2.i.a(str);
        this.g.getClass();
        IHandlerExecutor iHandlerExecutorC = c();
        ((A9) iHandlerExecutorC).b.post(new N0(this, str));
    }

    public final void a(Intent intent) {
        B2 b2 = this.f;
        b2.a.a(null);
        b2.d.a(intent);
        this.g.getClass();
        IHandlerExecutor iHandlerExecutorC = c();
        ((A9) iHandlerExecutorC).b.post(new O0(this, intent));
    }

    public final void a(Location location) {
        this.f.getClass();
        this.g.getClass();
        IHandlerExecutor iHandlerExecutorC = c();
        ((A9) iHandlerExecutorC).b.post(new Q0(this, location));
    }

    public final void a(boolean z) {
        this.f.getClass();
        this.g.getClass();
        IHandlerExecutor iHandlerExecutorC = c();
        ((A9) iHandlerExecutorC).b.post(new S0(this, z));
    }

    public final void a(UserProfile userProfile) {
        B2 b2 = this.f;
        b2.a.a(null);
        b2.w.a(userProfile);
        this.g.getClass();
        IHandlerExecutor iHandlerExecutorC = c();
        ((A9) iHandlerExecutorC).b.post(new V0(this, userProfile));
    }

    public final void a(Revenue revenue) {
        B2 b2 = this.f;
        b2.a.a(null);
        b2.x.a(revenue);
        this.g.getClass();
        IHandlerExecutor iHandlerExecutorC = c();
        ((A9) iHandlerExecutorC).b.post(new X0(this, revenue));
    }

    public final void a(AdRevenue adRevenue) {
        B2 b2 = this.f;
        b2.a.a(null);
        b2.y.a(adRevenue);
        this.g.getClass();
        IHandlerExecutor iHandlerExecutorC = c();
        ((A9) iHandlerExecutorC).b.post(new Y0(this, adRevenue));
    }

    public final void a(ECommerceEvent eCommerceEvent) {
        B2 b2 = this.f;
        b2.a.a(null);
        b2.z.a(eCommerceEvent);
        this.g.getClass();
        IHandlerExecutor iHandlerExecutorC = c();
        ((A9) iHandlerExecutorC).b.post(new Z0(this, eCommerceEvent));
    }

    public final void a(DeferredDeeplinkParametersListener deferredDeeplinkParametersListener) {
        B2 b2 = this.f;
        b2.a.a(null);
        b2.g.a(deferredDeeplinkParametersListener);
        this.g.getClass();
        IHandlerExecutor iHandlerExecutorC = c();
        ((A9) iHandlerExecutorC).b.post(new a1(this, deferredDeeplinkParametersListener));
    }

    public final void a(DeferredDeeplinkListener deferredDeeplinkListener) {
        B2 b2 = this.f;
        b2.a.a(null);
        b2.g.a(deferredDeeplinkListener);
        this.g.getClass();
        IHandlerExecutor iHandlerExecutorC = c();
        ((A9) iHandlerExecutorC).b.post(new b1(this, deferredDeeplinkListener));
    }

    public final Sa a(Context context, String str) {
        B2 b2 = this.f;
        b2.f.a(context);
        b2.k.a(str);
        hn hnVar = this.g;
        hnVar.e.a(context.getApplicationContext());
        return this.c.a(context.getApplicationContext(), str);
    }

    public final void a(Context context, ReporterConfig reporterConfig) {
        B2 b2 = this.f;
        b2.f.a(context);
        b2.h.a(reporterConfig);
        hn hnVar = this.g;
        hnVar.e.a(context.getApplicationContext());
        C0055pi c0055pi = this.c;
        Context applicationContext = context.getApplicationContext();
        if (((hi) c0055pi.a.get(reporterConfig.apiKey)) == null) {
            synchronized (c0055pi.a) {
                if (((hi) c0055pi.a.get(reporterConfig.apiKey)) == null) {
                    String str = reporterConfig.apiKey;
                    IHandlerExecutor iHandlerExecutorA = c4.l().c.a();
                    c0055pi.b.getClass();
                    if (C0241y0.e == null) {
                        ((A9) iHandlerExecutorA).b.post(new RunnableC0009ni(c0055pi, applicationContext));
                    }
                    hi hiVar = new hi(applicationContext.getApplicationContext(), str, new C0263z0());
                    c0055pi.a.put(str, hiVar);
                    hiVar.a(reporterConfig);
                }
            }
        }
    }

    public final void a(WebView webView) {
        B2 b2 = this.f;
        b2.a.a(null);
        b2.m.a(webView);
        Io io2 = this.g.b;
        io2.getClass();
        try {
            if (webView.getSettings().getJavaScriptEnabled()) {
                webView.addJavascriptInterface(new AppMetricaJsInterface(this), "AppMetrica");
                webView.addJavascriptInterface(new AppMetricaInitializerJsInterface(this), "AppMetricaInitializer");
                Fo fo = new Fo();
                synchronized (io2) {
                    PublicLogger publicLogger = io2.b;
                    if (publicLogger == null) {
                        io2.a.add(fo);
                    } else {
                        fo.consume(publicLogger);
                    }
                }
            } else {
                io2.a(new Go());
            }
        } catch (Throwable th) {
            io2.a(new Ho(th));
        }
        IHandlerExecutor iHandlerExecutorC = c();
        ((A9) iHandlerExecutorC).b.post(new d1(this));
    }

    public final IdentifiersResult a(Context context) {
        this.f.f.a(context);
        hn hnVar = this.g;
        Context applicationContext = context.getApplicationContext();
        hnVar.e.a(applicationContext);
        hnVar.f.a(applicationContext);
        return c4.l().a(context.getApplicationContext()).a();
    }

    public final void a(String str, String str2) {
        this.f.getClass();
        this.g.getClass();
        IHandlerExecutor iHandlerExecutorC = c();
        ((A9) iHandlerExecutorC).b.post(new g1(this, str, str2));
    }

    public final void a() {
        this.f.getClass();
        this.g.getClass();
        IHandlerExecutor iHandlerExecutorC = c();
        ((A9) iHandlerExecutorC).b.post(new i1(this));
    }

    public final void a(Context context, StartupParamsCallback startupParamsCallback, List<String> list) {
        B2 b2 = this.f;
        b2.f.a(context);
        b2.p.a(startupParamsCallback);
        hn hnVar = this.g;
        hnVar.e.a(context.getApplicationContext());
        IHandlerExecutor iHandlerExecutorC = c();
        ((A9) iHandlerExecutorC).b.post(new j1(this, context, startupParamsCallback, list));
    }

    public final void a(AnrListener anrListener) {
        B2 b2 = this.f;
        b2.a.a(null);
        b2.q.a(anrListener);
        this.g.getClass();
        IHandlerExecutor iHandlerExecutorC = c();
        ((A9) iHandlerExecutorC).b.post(new k1(this, anrListener));
    }

    public final void a(ExternalAttribution externalAttribution) {
        B2 b2 = this.f;
        b2.a.a(null);
        b2.r.a(externalAttribution);
        this.g.getClass();
        IHandlerExecutor iHandlerExecutorC = c();
        ((A9) iHandlerExecutorC).b.post(new l1(this, externalAttribution));
    }

    public static /* synthetic */ void a(Object[] objArr) {
        ModuleAdRevenueProcessor moduleAdRevenueProcessorB = c4.l().m().b();
        if (moduleAdRevenueProcessorB != null) {
            moduleAdRevenueProcessorB.process(objArr);
        }
    }

    public final void a(Map<Thread, StackTraceElement[]> map) {
        this.f.A.a(map);
        this.g.getClass();
        List listFromMap = CollectionUtils.getListFromMap(map);
        IHandlerExecutor iHandlerExecutorC = c();
        ((A9) iHandlerExecutorC).b.post(new m1(this, listFromMap));
    }

    public static Ja a(C0147u1 c0147u1) {
        return c0147u1.d().a;
    }
}
