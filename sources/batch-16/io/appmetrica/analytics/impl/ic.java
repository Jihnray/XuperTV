package io.appmetrica.analytics.impl;

import android.app.Activity;
import android.content.Context;
import android.location.Location;
import io.appmetrica.analytics.AnrListener;
import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.ExternalAttribution;
import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.coreutils.internal.io.FileUtils;
import io.appmetrica.analytics.internal.CounterConfigurationReporterType;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import io.appmetrica.analytics.ndkcrashesapi.internal.NativeCrashClientConfig;
import io.appmetrica.analytics.ndkcrashesapi.internal.NativeCrashClientModule;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ic extends J2 implements Ja {
    public static final Long s = Long.valueOf(TimeUnit.SECONDS.toMillis(1L));
    public final Fn p;
    public final C0134tc q;
    public final jc r;

    public final void a(AppMetricaConfig appMetricaConfig, l0 l0Var) {
        if (l0Var.b) {
            clearAppEnvironment();
        }
        List<String> list = l0Var.a;
        if (!CollectionUtils.isNullOrEmpty(list)) {
            ((I3) ((J2) this).b).b.addAutoCollectedDataSubscribers(list);
        }
        a(appMetricaConfig.appEnvironment);
        b(appMetricaConfig.errorEnvironment);
        boolean zBooleanValue = ((Boolean) WrapUtils.getOrDefault(appMetricaConfig.nativeCrashReporting, Boolean.TRUE)).booleanValue();
        ((J2) this).c.info("native crash reporting enabled: %b", Boolean.valueOf(zBooleanValue));
        if (zBooleanValue) {
            Cd cd = this.q.c;
            Context context = ((J2) this).a;
            cd.d = new H0(((I3) ((J2) this).b).b.getApiKey(), cd.a.a.getAsString("PROCESS_CFG_PACKAGE_NAME"), CounterConfigurationReporterType.MAIN, cd.a.a.getAsInteger("PROCESS_CFG_PROCESS_ID").intValue(), cd.a.a.getAsString("PROCESS_CFG_PROCESS_SESSION_ID"), ((J2) this).b.d());
            File nativeCrashDirectory = FileUtils.getNativeCrashDirectory(context);
            H0 h0 = null;
            String absolutePath = nativeCrashDirectory != null ? nativeCrashDirectory.getAbsolutePath() : null;
            if (absolutePath != null) {
                NativeCrashClientModule nativeCrashClientModule = cd.b;
                I0 i0 = cd.c;
                H0 h1 = cd.d;
                if (h1 == null) {
                    kotlin.jvm.internal.k.u("nativeCrashMetadata");
                } else {
                    h0 = h1;
                }
                i0.getClass();
                nativeCrashClientModule.initHandling(context, new NativeCrashClientConfig(absolutePath, I0.a(h0)));
            }
        }
        jc jcVar = this.r;
        synchronized (jcVar) {
            Integer num = appMetricaConfig.anrMonitoringTimeout;
            jcVar.a = num != null ? num.intValue() : 5;
            Boolean bool = appMetricaConfig.anrMonitoring;
            if (bool == null) {
                bool = Boolean.FALSE;
            }
            if (bool.booleanValue()) {
                jcVar.b.a(jcVar.a);
            } else {
                jcVar.b.b();
            }
        }
    }

    public final void c() {
        jc jcVar = this.r;
        synchronized (jcVar) {
            jcVar.b.a(jcVar.a);
        }
    }

    public final String j() {
        return "[MainReporter]";
    }

    public final void b(Activity activity) {
        if (this.q.i.a(activity, EnumC0039p.PAUSED)) {
            ((J2) this).c.info("Pause session", new Object[0]);
            d(activity != null ? activity.getClass().getSimpleName() : null);
            f2 f2Var = this.q.g;
            synchronized (f2Var) {
                for (e2 e2Var : f2Var.a) {
                    if (!e2Var.d) {
                        e2Var.d = true;
                        e2Var.b.executeDelayed(e2Var.e, e2Var.c);
                    }
                }
            }
        }
    }

    public final List<String> f() {
        return ((I3) ((J2) this).b).a.b();
    }

    public final void l() {
        C0234xi c0234xi = ((J2) this).h;
        c0234xi.c.a(((I3) ((J2) this).b).a);
        f2 f2Var = this.q.g;
        hc hcVar = new hc(this);
        long jLongValue = s.longValue();
        synchronized (f2Var) {
            f2Var.a(hcVar, jLongValue);
        }
    }

    public ic(C0134tc c0134tc) {
        super(c0134tc.b(), c0134tc.i(), c0134tc.h(), c0134tc.d(), c0134tc.f(), c0134tc.j(), c0134tc.g(), c0134tc.c(), c0134tc.a(), c0134tc.e());
        this.p = new Fn(new ae("Referral url"));
        this.q = c0134tc;
        this.r = new jc(this);
        l();
    }

    public final void k() {
        super.k();
        c4.l().m().c();
    }

    public final void c(String str) {
        this.p.a(str);
        C0234xi c0234xi = ((J2) this).h;
        PublicLogger publicLogger = ((J2) this).c;
        Set set = AbstractC0226x9.a;
        HashMap map = new HashMap();
        map.put("type", "referral");
        map.put("link", str);
        map.put("auto", Boolean.FALSE);
        String strB = hb.b(map);
        cb cbVar = cb.EVENT_TYPE_UNDEFINED;
        N3 n3 = new N3(strB, "", 8208, 0, publicLogger);
        Gh gh = ((J2) this).b;
        c0234xi.getClass();
        c0234xi.a(C0234xi.a(n3, gh), gh, 1, (Map) null);
        ((J2) this).c.info("Referral URL received: " + WrapUtils.wrapToTag(str), new Object[0]);
    }

    public final void a(String str, boolean z) {
        ((J2) this).c.info("App opened via deeplink: " + WrapUtils.wrapToTag(str), new Object[0]);
        C0234xi c0234xi = ((J2) this).h;
        PublicLogger publicLogger = ((J2) this).c;
        Set set = AbstractC0226x9.a;
        HashMap map = new HashMap();
        map.put("type", "open");
        map.put("link", str);
        map.put("auto", Boolean.valueOf(z));
        String strB = hb.b(map);
        cb cbVar = cb.EVENT_TYPE_UNDEFINED;
        N3 n3 = new N3(strB, "", 8208, 0, publicLogger);
        Gh gh = ((J2) this).b;
        c0234xi.getClass();
        c0234xi.a(C0234xi.a(n3, gh), gh, 1, (Map) null);
    }

    public final void a(EnumC0000n enumC0000n) {
        if (enumC0000n == EnumC0000n.b) {
            ((J2) this).c.info("Enable activity auto tracking", new Object[0]);
            return;
        }
        ((J2) this).c.warning("Could not enable activity auto tracking. " + enumC0000n.a, new Object[0]);
    }

    public final void a(Activity activity) {
        if (this.q.i.a(activity, EnumC0039p.RESUMED)) {
            ((J2) this).c.info("Resume session", new Object[0]);
            e(activity != null ? activity.getClass().getSimpleName() : null);
            f2 f2Var = this.q.g;
            synchronized (f2Var) {
                for (e2 e2Var : f2Var.a) {
                    if (e2Var.d) {
                        e2Var.d = false;
                        e2Var.b.remove(e2Var.e);
                        ic icVar = e2Var.a.a;
                        ((J2) icVar).h.c.b(((I3) ((J2) icVar).b).a);
                    }
                }
            }
        }
    }

    public final void a(Location location) {
        ((I3) ((J2) this).b).b.setManualLocation(location);
        ((J2) this).c.info("Set location: %s", location);
    }

    public final void a(boolean z) {
        ((I3) ((J2) this).b).b.setLocationTracking(z);
    }

    public final void a(boolean z, boolean z2) {
        ((J2) this).c.info("Set advIdentifiersTracking to %s", Boolean.valueOf(z));
        ((I3) ((J2) this).b).b.setAdvIdentifiersTracking(z, z2);
    }

    public final void a(Io io2) {
        PublicLogger publicLogger = ((J2) this).c;
        synchronized (io2) {
            io2.b = publicLogger;
        }
        Iterator it = io2.a.iterator();
        while (it.hasNext()) {
            ((Consumer) it.next()).consume(publicLogger);
        }
        io2.a.clear();
    }

    public final void a(AnrListener anrListener) {
        this.r.a(anrListener);
    }

    public final void a(ExternalAttribution externalAttribution) {
        ((J2) this).c.info("External attribution received: %s", externalAttribution);
        C0234xi c0234xi = ((J2) this).h;
        byte[] bytes = externalAttribution.toBytes();
        PublicLogger publicLogger = ((J2) this).c;
        Set set = AbstractC0226x9.a;
        cb cbVar = cb.EVENT_TYPE_UNDEFINED;
        N3 n3 = new N3(bytes, "", 42, publicLogger);
        Gh gh = ((J2) this).b;
        c0234xi.getClass();
        c0234xi.a(C0234xi.a(n3, gh), gh, 1, (Map) null);
    }

    public final void a(String str, String str2) {
        super.a(str, str2);
        Cd cd = this.q.c;
        String strD = ((J2) this).b.d();
        H0 h0 = cd.d;
        if (h0 != null) {
            H0 h1 = new H0(h0.a, h0.b, h0.c, h0.d, h0.e, strD);
            cd.d = h1;
            NativeCrashClientModule nativeCrashClientModule = cd.b;
            cd.c.getClass();
            nativeCrashClientModule.updateAppMetricaMetadata(I0.a(h1));
        }
    }

    public final void a(String str) {
        ((J2) this).c.info("Add auto collected data subscriber: %s", str);
        ((I3) ((J2) this).b).b.addAutoCollectedDataSubscriber(str);
    }
}
