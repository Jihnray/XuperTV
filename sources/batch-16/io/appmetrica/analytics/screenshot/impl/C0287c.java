package io.appmetrica.analytics.screenshot.impl;

import android.annotation.SuppressLint;
import android.app.Activity;
import io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityEvent;
import io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityLifecycleListener;

/* JADX INFO: renamed from: io.appmetrica.analytics.screenshot.impl.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0287c implements ActivityLifecycleListener {
    public final /* synthetic */ C0288d a;

    public C0287c(C0288d c0288d) {
        this.a = c0288d;
    }

    @SuppressLint({"MissingPermission", "NewApi"})
    public final void onEvent(Activity activity, ActivityEvent activityEvent) {
        int i = AbstractC0286b.a[activityEvent.ordinal()];
        try {
            if (i == 1) {
                C0294j c0294j = this.a.c;
                if (c0294j == null || !c0294j.a) {
                } else {
                    activity.registerScreenCaptureCallback(sd.b.a(this.a.a.getContext()), C0288d.d(this.a));
                }
            } else if (i != 2) {
            } else {
                activity.unregisterScreenCaptureCallback(C0288d.d(this.a));
            }
        } catch (Throwable unused) {
        }
    }
}
