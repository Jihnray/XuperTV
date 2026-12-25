package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.AdRevenue;
import io.appmetrica.analytics.ModuleEvent;
import io.appmetrica.analytics.ReporterConfig;
import io.appmetrica.analytics.Revenue;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.ecommerce.ECommerceEvent;
import io.appmetrica.analytics.plugins.IPluginReporter;
import io.appmetrica.analytics.profile.UserProfile;
import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class hi implements Sa {
    public final C0263z0 a;
    public final Bh b;
    public final IHandlerExecutor c;
    public final Context d;
    public final ReporterConfig e;
    public final C0100ri f;
    public final Pe g;

    public hi(ICommonExecutor iCommonExecutor, Context context, String str) {
        this(context.getApplicationContext(), str, new C0263z0());
    }

    public static Sa a(C0263z0 c0263z0, Context context, ReporterConfig reporterConfig) {
        c0263z0.getClass();
        return C0241y0.a(context).f().c(reporterConfig);
    }

    public final void reportAdRevenue(AdRevenue adRevenue) {
        this.b.h.a(adRevenue);
        this.f.getClass();
        this.c.execute(new Qh(this, adRevenue));
    }

    public final void reportError(String str, Throwable th) {
        this.b.b.a(str);
        this.f.getClass();
        if (th == null) {
            th = new O1();
            th.fillInStackTrace();
        }
        this.c.execute(new Ih(this, str, th));
    }

    public final void reportEvent(String str) {
        this.b.a.a(str);
        this.f.getClass();
        this.c.execute(new fi(this, str));
    }

    public final void clearAppEnvironment() {
        this.b.getClass();
        this.f.getClass();
        this.c.execute(new ei(this));
    }

    public final IPluginReporter getPluginExtension() {
        return this.g;
    }

    public final void pauseSession() {
        this.b.getClass();
        this.f.getClass();
        this.c.execute(new Mh(this));
    }

    public final void putAppEnvironmentValue(String str, String str2) {
        this.b.getClass();
        this.f.getClass();
        this.c.execute(new di(this, str, str2));
    }

    public final void reportAnr(Map<Thread, StackTraceElement[]> map) {
        this.b.j.a(map);
        this.f.getClass();
        this.c.execute(new ai(this, CollectionUtils.getListFromMap(map)));
    }

    public final void reportECommerce(ECommerceEvent eCommerceEvent) {
        this.b.i.a(eCommerceEvent);
        this.f.getClass();
        this.c.execute(new Sh(this, eCommerceEvent));
    }

    public final void reportRevenue(Revenue revenue) {
        this.b.g.a(revenue);
        this.f.getClass();
        this.c.execute(new Ph(this, revenue));
    }

    public final void reportUnhandledException(Throwable th) {
        this.b.e.a(th);
        this.f.getClass();
        this.c.execute(new Kh(this, th));
    }

    public final void reportUserProfile(UserProfile userProfile) {
        this.b.f.a(userProfile);
        this.f.getClass();
        this.c.execute(new Oh(this, userProfile));
    }

    public final void resumeSession() {
        this.b.getClass();
        this.f.getClass();
        this.c.execute(new Lh(this));
    }

    public final void sendEventsBuffer() {
        this.b.getClass();
        this.f.getClass();
        this.c.execute(new ci(this));
    }

    public final void setDataSendingEnabled(boolean z) {
        this.b.getClass();
        this.f.getClass();
        this.c.execute(new Th(this, z));
    }

    public final void setSessionExtra(String str, byte[] bArr) {
        this.b.getClass();
        this.f.getClass();
        this.c.execute(new Xh(this, str, bArr));
    }

    public final void setUserProfileID(String str) {
        this.b.getClass();
        this.f.getClass();
        this.c.execute(new Nh(this, str));
    }

    public hi(Context context, String str, C0263z0 c0263z0) {
        this(context, new Bh(), c0263z0, new C0100ri(), ReporterConfig.newConfigBuilder(str).build());
    }

    public final void d(String str) {
        ReporterConfig reporterConfigBuild = ReporterConfig.newConfigBuilder(str).build();
        this.b.getClass();
        this.f.getClass();
        this.c.execute(new Uh(this, reporterConfigBuild));
    }

    public final void a(Rn rn) {
        this.b.d.a(rn);
        this.f.getClass();
        this.c.execute(new Zh(this, rn));
    }

    public hi(Context context, Bh bh, C0263z0 c0263z0, C0100ri c0100ri, ReporterConfig reporterConfig) {
        this(context, bh, c0263z0, c0100ri, reporterConfig, new Pe(new Rh(c0263z0, context, reporterConfig)));
    }

    public final void reportAdRevenue(AdRevenue adRevenue, boolean z) {
        this.b.h.a(adRevenue);
        this.f.getClass();
        this.c.execute(new Yh(this, adRevenue, z));
    }

    public final void reportEvent(String str, String str2) {
        this.b.a.a(str);
        this.f.getClass();
        this.c.execute(new gi(this, str, str2));
    }

    public hi(Context context, Bh bh, C0263z0 c0263z0, C0100ri c0100ri, ReporterConfig reporterConfig, Pe pe) {
        this.c = c4.l().g().a();
        this.d = context;
        this.b = bh;
        this.a = c0263z0;
        this.f = c0100ri;
        this.e = reporterConfig;
        this.g = pe;
    }

    public final void reportError(String str, String str2) {
        reportError(str, str2, null);
    }

    public final void reportError(String str, String str2, Throwable th) {
        this.b.c.a(str);
        this.f.getClass();
        this.c.execute(new Jh(this, str, str2, th));
    }

    public final void a(V v) {
        this.b.getClass();
        this.f.getClass();
        this.c.execute(new bi(this, v));
    }

    public final void reportEvent(String str, Map<String, Object> map) {
        this.b.a.a(str);
        this.f.getClass();
        this.c.execute(new Hh(this, str, CollectionUtils.getListFromMap(map)));
    }

    public final void a(ReporterConfig reporterConfig) {
        this.b.getClass();
        this.f.getClass();
        this.c.execute(new Vh(this, reporterConfig));
    }

    public final void reportEvent(ModuleEvent moduleEvent) {
        this.b.getClass();
        this.f.getClass();
        this.c.execute(new Wh(this, moduleEvent));
    }
}
