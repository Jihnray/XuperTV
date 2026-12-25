package io.appmetrica.analytics.impl;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.text.TextUtils;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
import io.appmetrica.analytics.networktasks.internal.BaseRequestConfig;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class N5 extends BaseRequestConfig.ComponentLoader {
    public final SafePackageManager a;

    public N5(Context context, String str) {
        this(context, str, new SafePackageManager());
    }

    public N5(Context context, String str, SafePackageManager safePackageManager) {
        super(context, str);
        this.a = safePackageManager;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.BaseRequestConfig.ComponentLoader, io.appmetrica.analytics.networktasks.internal.BaseRequestConfig.RequestConfigLoader
    /* JADX INFO: renamed from: a, reason: from bridge method before code generation */
    public O5 load(M5 m5) {
        String str;
        String str2;
        O5 o5 = (O5) super.load(m5);
        String packageName = getContext().getPackageName();
        ApplicationInfo applicationInfo = this.a.getApplicationInfo(getContext(), getPackageName(), 0);
        String str3 = "1";
        if (applicationInfo != null) {
            int i = applicationInfo.flags;
            if ((i & 2) != 0) {
                str2 = "1";
            } else {
                str2 = "0";
            }
            o5.a = str2;
            if ((i & 1) == 0) {
                str3 = "0";
            }
            o5.b = str3;
        } else if (TextUtils.equals(packageName, getPackageName())) {
            if ((getContext().getApplicationInfo().flags & 2) != 0) {
                str = "1";
            } else {
                str = "0";
            }
            o5.a = str;
            if ((getContext().getApplicationInfo().flags & 1) == 0) {
                str3 = "0";
            }
            o5.b = str3;
        } else {
            o5.a = "0";
            o5.b = "0";
        }
        gm gmVar = m5.a;
        o5.c = gmVar;
        O5.a(o5, gmVar.t);
        return o5;
    }
}
