package io.appmetrica.analytics.impl;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.app.usage.UsageStatsManager;
import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.annotations.DoNotInline;
import io.appmetrica.analytics.coreapi.internal.backport.FunctionWithThrowable;
import io.appmetrica.analytics.coreutils.internal.AndroidUtils;
import io.appmetrica.analytics.coreutils.internal.system.SystemServiceUtils;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.v2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
@DoNotInline
@TargetApi(28)
public final class C0172v2 {
    public static final C0172v2 a = new C0172v2();

    public static final C0243y2 a(Context context, final d2 d2Var) {
        return new C0243y2((EnumC0219x2) SystemServiceUtils.accessSystemServiceByNameSafely(context, "usagestats", "getting app standby bucket", "usageStatsManager", new FunctionWithThrowable() { // from class: io.appmetrica.analytics.impl.jr
            public final Object apply(Object obj) {
                return C0172v2.a(d2Var, (UsageStatsManager) obj);
            }
        }), (Boolean) SystemServiceUtils.accessSystemServiceByNameSafely(context, "activity", "getting is background restricted", "activityManager", new FunctionWithThrowable() { // from class: io.appmetrica.analytics.impl.kr
            public final Object apply(Object obj) {
                return C0172v2.a((ActivityManager) obj);
            }
        }));
    }

    private C0172v2() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EnumC0219x2 a(d2 d2Var, UsageStatsManager usageStatsManager) {
        int appStandbyBucket = usageStatsManager.getAppStandbyBucket();
        d2Var.getClass();
        if (AndroidUtils.isApiAchieved(28)) {
            if (AndroidUtils.isApiAchieved(30) && appStandbyBucket == 45) {
                return EnumC0219x2.RESTRICTED;
            }
            if (appStandbyBucket == 5) {
                return EnumC0219x2.EXEMPTED;
            }
            if (appStandbyBucket == 10) {
                return EnumC0219x2.ACTIVE;
            }
            if (appStandbyBucket == 30) {
                return EnumC0219x2.FREQUENT;
            }
            if (appStandbyBucket == 20) {
                return EnumC0219x2.WORKING_SET;
            }
            if (appStandbyBucket == 40) {
                return EnumC0219x2.RARE;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean a(ActivityManager activityManager) {
        return Boolean.valueOf(activityManager.isBackgroundRestricted());
    }
}
