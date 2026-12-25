package io.appmetrica.analytics.screenshot.impl;

import android.app.Activity;
import android.provider.MediaStore;
import io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityEvent;
import io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityLifecycleListener;

/* JADX INFO: renamed from: io.appmetrica.analytics.screenshot.impl.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0304u implements ActivityLifecycleListener {
    public final /* synthetic */ C0305v a;

    public C0304u(C0305v c0305v) {
        this.a = c0305v;
    }

    public final void onEvent(Activity activity, ActivityEvent activityEvent) {
        int i = AbstractC0303t.a[activityEvent.ordinal()];
        try {
            if (i == 1) {
                C0295k c0295k = this.a.c;
                if (c0295k == null || !c0295k.a) {
                } else {
                    this.a.a.getContext().getContentResolver().registerContentObserver(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, true, this.a.d);
                }
            } else if (i != 2) {
            } else {
                this.a.a.getContext().getContentResolver().unregisterContentObserver(this.a.d);
            }
        } catch (Throwable unused) {
        }
    }
}
