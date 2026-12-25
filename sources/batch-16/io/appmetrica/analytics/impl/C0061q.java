package io.appmetrica.analytics.impl;

import android.app.Activity;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0061q {
    public final WeakHashMap a = new WeakHashMap();

    public final boolean a(Activity activity, EnumC0039p enumC0039p) {
        if (activity != null && this.a.get(activity) == enumC0039p) {
            return false;
        }
        if (activity == null) {
            return true;
        }
        this.a.put(activity, enumC0039p);
        return true;
    }
}
