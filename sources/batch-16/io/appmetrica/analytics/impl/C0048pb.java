package io.appmetrica.analytics.impl;

import android.os.Handler;
import android.os.SystemClock;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.pb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0048pb {
    public final Handler a;
    public final J2 b;
    public final RunnableC0070qb c;

    public static void a(Handler handler, J2 j2, Runnable runnable) {
        handler.removeCallbacks(runnable, ((I3) j2.b).b.getApiKey());
        handler.postAtTime(runnable, ((I3) j2.b).b.getApiKey(), SystemClock.uptimeMillis() + ((long) (((Integer) WrapUtils.getOrDefault(((I3) j2.b).b.getSessionTimeout(), 10)).intValue() * 500)));
    }

    public C0048pb(Handler handler, J2 j2) {
        this.a = handler;
        this.b = j2;
        this.c = new RunnableC0070qb(handler, j2);
    }
}
