package io.appmetrica.analytics;

import android.content.Context;
import io.appmetrica.analytics.impl.gd;
import io.appmetrica.analytics.impl.id;
import io.appmetrica.analytics.impl.jd;
import io.appmetrica.analytics.impl.kd;
import io.appmetrica.analytics.impl.ld;
import io.appmetrica.analytics.impl.md;
import io.appmetrica.analytics.impl.nd;
import io.appmetrica.analytics.impl.od;
import io.appmetrica.analytics.impl.oi;
import io.appmetrica.analytics.impl.z0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ModulesFacade {
    public static final int EXTERNAL_ATTRIBUTION_ADJUST = 2;
    public static final int EXTERNAL_ATTRIBUTION_AIRBRIDGE = 5;
    public static final int EXTERNAL_ATTRIBUTION_APPSFLYER = 1;
    public static final int EXTERNAL_ATTRIBUTION_KOCHAVA = 3;
    public static final int EXTERNAL_ATTRIBUTION_SINGULAR = 6;
    public static final int EXTERNAL_ATTRIBUTION_TENJIN = 4;
    private static od a = new od();

    public static void reportAdRevenue(AdRevenue adRevenue) {
        reportAdRevenue(adRevenue, Boolean.TRUE);
    }

    public static IModuleReporter getModuleReporter(Context context, String str) {
        od odVar = a;
        gd gdVar = odVar.b;
        gdVar.b.a(context);
        gdVar.d.a(str);
        odVar.c.a.a(context.getApplicationContext().getApplicationContext());
        return oi.a.a(context.getApplicationContext(), str);
    }

    public static boolean isActivatedForApp() {
        od odVar = a;
        odVar.b.getClass();
        odVar.c.getClass();
        odVar.a.getClass();
        return z0.a();
    }

    public static void reportAdRevenue(AdRevenue adRevenue, Boolean bool) {
        od odVar = a;
        boolean zBooleanValue = bool.booleanValue();
        odVar.b.getClass();
        odVar.c.getClass();
        odVar.d.execute(new id(odVar, adRevenue, zBooleanValue));
    }

    public static void reportEvent(ModuleEvent moduleEvent) {
        od odVar = a;
        odVar.b.a.a(null);
        odVar.c.getClass();
        odVar.d.execute(new jd(odVar, moduleEvent));
    }

    public static void reportExternalAttribution(int i, String str) {
        od odVar = a;
        odVar.b.getClass();
        odVar.c.getClass();
        odVar.d.execute(new kd(odVar, i, str));
    }

    public static void sendEventsBuffer() {
        od odVar = a;
        odVar.b.getClass();
        odVar.c.getClass();
        AppMetrica.sendEventsBuffer();
    }

    public static void setAdvIdentifiersTracking(boolean z) {
        od odVar = a;
        odVar.b.getClass();
        odVar.c.getClass();
        odVar.d.execute(new ld(odVar, z));
    }

    public static void setProxy(od odVar) {
        a = odVar;
    }

    public static void setSessionExtra(String str, byte[] bArr) {
        od odVar = a;
        odVar.b.c.a(str);
        odVar.c.getClass();
        odVar.d.execute(new md(odVar, str, bArr));
    }

    public static void subscribeForAutoCollectedData(Context context, String str) {
        od odVar = a;
        gd gdVar = odVar.b;
        gdVar.b.a(context);
        gdVar.d.a(str);
        odVar.c.a.a(context.getApplicationContext());
        odVar.d.execute(new nd(str));
    }
}
