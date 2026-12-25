package io.appmetrica.analytics;

import android.content.Context;
import io.appmetrica.analytics.coreutils.internal.ApiKeyUtils;
import io.appmetrica.analytics.impl.Cb;
import io.appmetrica.analytics.impl.Db;
import io.appmetrica.analytics.impl.F0;
import io.appmetrica.analytics.impl.a0;
import io.appmetrica.analytics.impl.b0;
import io.appmetrica.analytics.impl.c4;
import io.appmetrica.analytics.logger.appmetrica.internal.ImportantLogger;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public class AppMetricaLibraryAdapter {
    private static F0 a = new F0();

    public static void activate(Context context) {
        F0 f0 = a;
        if (!f0.a.a.a(context).a) {
            ImportantLogger.INSTANCE.info("[AppMetricaLibraryAdapterProxy]", "Activation failed due to context is null", new Object[0]);
            return;
        }
        Db db2 = f0.b;
        Context applicationContext = context.getApplicationContext();
        db2.getClass();
        c4.l().g.a(applicationContext);
        c4.l().b().a(applicationContext, AppMetricaLibraryAdapterConfig.newConfigBuilder().build());
    }

    public static void reportEvent(String str, String str2, String str3) {
        a.a(str, str2, str3);
    }

    public static void setAdvIdentifiersTracking(boolean z) {
        F0 f0 = a;
        if (f0.a.c.a((Void) null).a) {
            f0.b.getClass();
            ModulesFacade.setAdvIdentifiersTracking(z);
        }
    }

    public static void setProxy(F0 f0) {
        a = f0;
    }

    public static void subscribeForAutoCollectedData(Context context, String str) {
        F0 f0 = a;
        f0.getClass();
        ImportantLogger.INSTANCE.info("[AppMetricaLibraryAdapterProxy]", "Subscribe for auto-collected data with api key: " + ApiKeyUtils.createPartialApiKey(str), new Object[0]);
        Cb cb = f0.a;
        if (cb.g.a(str).a && cb.a.a(context).a) {
            f0.b.getClass();
            c4.l().g.a(context);
            b0 b0VarB = c4.l().b();
            b0VarB.c.a().executeDelayed(new a0(b0VarB, context), b0VarB.d);
            ModulesFacade.subscribeForAutoCollectedData(context, str);
        }
    }

    public static void activate(Context context, AppMetricaLibraryAdapterConfig appMetricaLibraryAdapterConfig) {
        F0 f0 = a;
        Cb cb = f0.a;
        if (cb.a.a(context).a && cb.b.a(appMetricaLibraryAdapterConfig).a) {
            Db db2 = f0.b;
            Context applicationContext = context.getApplicationContext();
            db2.getClass();
            c4.l().g.a(applicationContext);
            c4.l().b().a(applicationContext, appMetricaLibraryAdapterConfig);
            return;
        }
        ImportantLogger.INSTANCE.info("[AppMetricaLibraryAdapterProxy]", "Activation failed due to context is null or invalid config", new Object[0]);
    }
}
