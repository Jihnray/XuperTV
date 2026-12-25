package io.appmetrica.analytics.screenshot.impl;

import android.app.Activity;
import io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityEvent;
import io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityLifecycleListener;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class f0 implements ActivityLifecycleListener {
    public final /* synthetic */ g0 a;

    public f0(g0 g0Var) {
        this.a = g0Var;
    }

    public final void onEvent(Activity activity, ActivityEvent activityEvent) {
        int i = e0.a[activityEvent.ordinal()];
        try {
            if (i == 1) {
                C0298n c0298n = this.a.e;
                if (c0298n == null || !c0298n.a) {
                    return;
                }
                this.a.d = false;
                g0 g0Var = this.a;
                g0Var.c.postDelayed(g0Var.f, 0L);
            } else if (i != 2) {
            } else {
                this.a.d = true;
            }
        } catch (Throwable unused) {
        }
    }
}
