package io.appmetrica.analytics.impl;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Point;
import io.appmetrica.analytics.coreapi.internal.model.AppVersionInfo;
import io.appmetrica.analytics.coreapi.internal.model.ScreenInfo;
import io.appmetrica.analytics.coreapi.internal.model.SdkEnvironment;
import io.appmetrica.analytics.coreapi.internal.model.SdkInfo;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.SdkEnvironmentProvider;
import io.appmetrica.analytics.coreutils.internal.services.FrameworkDetector;
import io.appmetrica.analytics.coreutils.internal.services.PackageManagerUtils;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
import io.appmetrica.analytics.networktasks.BuildConfig;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class fj implements SdkEnvironmentProvider {
    public final Context a;
    public final Jb b = new Jb();
    public final CopyOnWriteArrayList c = new CopyOnWriteArrayList();
    public SdkEnvironment d;
    public String e;

    public final synchronized void a(ScreenInfo screenInfo) {
        float f;
        if (screenInfo != null) {
            if (!kotlin.jvm.internal.k.a(screenInfo, getSdkEnvironment().getScreenInfo())) {
                String str = this.e;
                if (str == null) {
                    Context context = this.a;
                    Point point = new Point(screenInfo.getWidth(), screenInfo.getHeight());
                    SafePackageManager safePackageManager = O7.a;
                    try {
                        f = context.getResources().getDisplayMetrics().density;
                    } catch (Throwable unused) {
                        f = 0.0f;
                    }
                    if (Float.isNaN(f) || f == 0.0f) {
                        str = "phone";
                    } else {
                        int i = point.x;
                        int i2 = point.y;
                        if (O7.a(context)) {
                            str = "tv";
                        } else {
                            float f2 = 160 * f;
                            float f3 = i;
                            float f4 = f3 / f2;
                            float f5 = i2;
                            float f6 = f5 / f2;
                            str = (Math.sqrt((double) ((f6 * f6) + (f4 * f4))) >= ((double) 7) || je.d.c(f3 / f, f5 / f) >= ((float) 600)) ? "tablet" : "phone";
                        }
                    }
                }
                this.d = SdkEnvironment.copy$default(getSdkEnvironment(), null, null, screenInfo, null, str, null, 43, null);
                Iterator it = this.c.iterator();
                while (it.hasNext()) {
                    ((p5) ((ej) it.next())).d();
                }
            }
        }
    }

    public final void b(ej ejVar) {
        this.c.remove(ejVar);
    }

    public final SdkEnvironment getSdkEnvironment() {
        SdkEnvironment sdkEnvironment = this.d;
        if (sdkEnvironment != null) {
            return sdkEnvironment;
        }
        kotlin.jvm.internal.k.u("sdkEnvironment");
        return null;
    }

    public fj(Context context) {
        this.a = context;
        this.d = new SdkEnvironment(new AppVersionInfo(PackageManagerUtils.getAppVersionName(context), PackageManagerUtils.getAppVersionCodeString(context)), FrameworkDetector.framework(), new ScreenInfo(0, 0, 0, 0.0f), new SdkInfo(BuildConfig.VERSION_NAME, BuildConfig.BUILD_NUMBER, gj.a()), "phone", Jb.a(context.getResources().getConfiguration()));
    }

    public final synchronized void a(String str) {
        if (str != null) {
            if (!kotlin.jvm.internal.k.a(str, this.e)) {
                this.e = str;
                if (!kotlin.jvm.internal.k.a(str, getSdkEnvironment().getDeviceType())) {
                    this.d = SdkEnvironment.copy$default(getSdkEnvironment(), null, null, null, null, str, null, 47, null);
                    Iterator it = this.c.iterator();
                    while (it.hasNext()) {
                        ((p5) ((ej) it.next())).d();
                    }
                }
            }
        }
    }

    public final synchronized void a(String str, String str2) {
        try {
            if (str == null) {
                str = getSdkEnvironment().getAppVersionInfo().getAppVersionName();
            }
            if (str2 == null) {
                str2 = getSdkEnvironment().getAppVersionInfo().getAppBuildNumber();
            }
            AppVersionInfo appVersionInfo = getSdkEnvironment().getAppVersionInfo();
            if (!kotlin.jvm.internal.k.a(appVersionInfo.getAppVersionName(), str) || !kotlin.jvm.internal.k.a(appVersionInfo.getAppBuildNumber(), str2)) {
                this.d = SdkEnvironment.copy$default(getSdkEnvironment(), new AppVersionInfo(str, str2), null, null, null, null, null, 62, null);
                Iterator it = this.c.iterator();
                while (it.hasNext()) {
                    ((p5) ((ej) it.next())).d();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void a(Configuration configuration) {
        this.b.getClass();
        List listA = Jb.a(configuration);
        if (!kotlin.jvm.internal.k.a(getSdkEnvironment().getLocales(), listA)) {
            this.d = SdkEnvironment.copy$default(getSdkEnvironment(), null, null, null, null, null, listA, 31, null);
            Iterator it = this.c.iterator();
            while (it.hasNext()) {
                ((p5) ((ej) it.next())).d();
            }
        }
    }

    public final void a(ej ejVar) {
        this.c.add(ejVar);
    }
}
