package io.appmetrica.analytics.impl;

import android.content.Context;
import android.os.Handler;
import io.appmetrica.analytics.AppMetrica;
import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.logger.appmetrica.internal.ImportantLogger;
import io.appmetrica.analytics.logger.common.BaseReleaseLogger;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.q0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0062q0 implements Ca {
    public final Context a;
    public final IHandlerExecutor b;
    public final f4 c = new f4();
    public final Handler d = f().getHandler();
    public final T1 e = new T1();
    public final lb f = new lb();

    public final f4 a() {
        return this.c;
    }

    public static final void e() {
        ImportantLogger.INSTANCE.info("AppMetrica", "Initializing of AppMetrica, " + StringUtils.capitalize("release") + " type, Version 7.14.0, API Level " + AppMetrica.getLibraryApiLevel() + ", Dated 26.11.2025.", new Object[0]);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001c */
    /* JADX WARN: Code duplicated, block: B:16:0x0028 */
    /* JADX WARN: Code duplicated, block: B:26:0x0046 */
    public final synchronized void a(AppMetricaConfig appMetricaConfig, Ua ua) {
        if (!C0241y0.g) {
            if (appMetricaConfig == null) {
                this.f.c();
                this.f.b();
                if (appMetricaConfig != null) {
                    this.f.a(this.a, appMetricaConfig, ua);
                }
            } else {
                Boolean bool = appMetricaConfig.crashReporting;
                if (bool == null) {
                    bool = Boolean.TRUE;
                }
                if (bool == null || bool.booleanValue()) {
                    this.f.c();
                    this.f.b();
                    if (appMetricaConfig != null) {
                        this.f.a(this.a, appMetricaConfig, ua);
                    }
                } else {
                    this.f.a();
                }
            }
            if (appMetricaConfig == null) {
                this.e.b();
            } else {
                Boolean bool2 = appMetricaConfig.appOpenTrackingEnabled;
                if (bool2 == null) {
                    bool2 = Boolean.TRUE;
                }
                if (bool2 == null || bool2.booleanValue()) {
                    this.e.b();
                } else {
                    this.e.c();
                }
            }
            if (appMetricaConfig != null) {
                C0241y0.g = true;
            }
        }
    }

    public final Handler b() {
        return this.d;
    }

    public final T1 c() {
        return this.e;
    }

    public final lb d() {
        return this.f;
    }

    public final IHandlerExecutor f() {
        return this.b;
    }

    public final ICommonExecutor getDefaultExecutor() {
        return this.b;
    }

    public C0062q0(Context context, S3 s3) {
        this.a = context;
        this.b = s3.a();
        BaseReleaseLogger.init(context);
        f().execute(new Runnable() { // from class: io.appmetrica.analytics.impl.ar
            @Override // java.lang.Runnable
            public final void run() {
                C0062q0.e();
            }
        });
        a().a();
        G3.a().onCreate();
    }
}
