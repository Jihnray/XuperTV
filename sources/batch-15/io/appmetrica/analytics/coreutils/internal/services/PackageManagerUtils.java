package io.appmetrica.analytics.coreutils.internal.services;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.ProviderInfo;
import android.content.pm.ServiceInfo;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class PackageManagerUtils {
    public static final PackageManagerUtils INSTANCE = new PackageManagerUtils();
    private static final SafePackageManager a = new SafePackageManager();

    public static final PackageInfo getPackageInfo(Context context) {
        return a.getPackageInfo(context, context.getPackageName());
    }

    public static final ServiceInfo getServiceInfo(Context context, Class<?> cls) {
        return a.getServiceInfo(context, new ComponentName(context, cls), 4);
    }

    public static final ProviderInfo resolveContentProvider(Context context, String str) {
        return a.resolveContentProvider(context, str);
    }

    private PackageManagerUtils() {
    }

    public static final int getAppVersionCodeInt(Context context) {
        PackageInfo packageInfo = getPackageInfo(context);
        if (packageInfo != null) {
            return packageInfo.versionCode;
        }
        return 0;
    }

    public static final String getAppVersionCodeString(Context context) {
        return String.valueOf(getAppVersionCodeInt(context));
    }

    public static final String getAppVersionName(Context context) {
        String str;
        PackageInfo packageInfo = getPackageInfo(context);
        if (packageInfo == null || (str = packageInfo.versionName) == null) {
            return "0.0";
        }
        return str;
    }

    public static final boolean hasContentProvider(Context context, String str) {
        if (resolveContentProvider(context, str) != null) {
            return true;
        }
        return false;
    }
}
