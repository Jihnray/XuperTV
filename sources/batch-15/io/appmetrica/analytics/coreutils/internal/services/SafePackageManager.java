package io.appmetrica.analytics.coreutils.internal.services;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import io.appmetrica.analytics.coreutils.impl.g;
import io.appmetrica.analytics.coreutils.impl.h;
import io.appmetrica.analytics.coreutils.impl.i;
import io.appmetrica.analytics.coreutils.impl.j;
import io.appmetrica.analytics.coreutils.impl.k;
import td.t;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class SafePackageManager {
    public final PackageInfo getPackageInfo(Context context, String str) {
        return getPackageInfo(context, str, 0);
    }

    public final ActivityInfo getActivityInfo(Context context, ComponentName componentName, int i) {
        return (ActivityInfo) a(null, new io.appmetrica.analytics.coreutils.impl.a(context, componentName, i));
    }

    public final ApplicationInfo getApplicationInfo(Context context, String str, int i) {
        return (ApplicationInfo) a(null, new io.appmetrica.analytics.coreutils.impl.b(context, str, i));
    }

    public final Bundle getApplicationMetaData(Context context) {
        return (Bundle) a(null, new io.appmetrica.analytics.coreutils.impl.c(this, context));
    }

    public final String getInstallerPackageName(Context context, String str) {
        return (String) a(null, new io.appmetrica.analytics.coreutils.impl.d(context, str));
    }

    public final PackageInfo getPackageInfo(Context context, String str, int i) {
        return (PackageInfo) a(null, new io.appmetrica.analytics.coreutils.impl.e(context, str, i));
    }

    public final ServiceInfo getServiceInfo(Context context, ComponentName componentName, int i) {
        return (ServiceInfo) a(null, new io.appmetrica.analytics.coreutils.impl.f(context, componentName, i));
    }

    public final boolean hasSystemFeature(Context context, String str) {
        return ((Boolean) a(Boolean.FALSE, new g(context, str))).booleanValue();
    }

    public final ResolveInfo resolveActivity(Context context, Intent intent, int i) {
        return (ResolveInfo) a(null, new h(context, intent, i));
    }

    public final ProviderInfo resolveContentProvider(Context context, String str) {
        return (ProviderInfo) a(null, new i(context, str));
    }

    public final ResolveInfo resolveService(Context context, Intent intent, int i) {
        return (ResolveInfo) a(null, new j(context, intent, i));
    }

    public final t setComponentEnabledSetting(Context context, ComponentName componentName, int i, int i2) {
        return (t) a(null, new k(context, componentName, i, i2));
    }

    private static Object a(Boolean bool, ee.a aVar) {
        try {
            Object objInvoke = aVar.invoke();
            if (objInvoke != null) {
                return objInvoke;
            }
            return bool;
        } catch (Throwable unused) {
            return bool;
        }
    }
}
