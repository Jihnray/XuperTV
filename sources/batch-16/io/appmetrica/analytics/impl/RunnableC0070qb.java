package io.appmetrica.analytics.impl;

import android.os.Handler;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.qb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class RunnableC0070qb implements Runnable {
    public final WeakReference a;
    public final WeakReference b;

    @Override // java.lang.Runnable
    public final void run() {
        Handler handler = (Handler) this.a.get();
        J2 j2 = (J2) this.b.get();
        if (handler == null || j2 == null) {
            return;
        }
        boolean z = !j2.b.f();
        if (z) {
            PublicLogger publicLogger = j2.c;
            Set set = AbstractC0226x9.a;
            cb cbVar = cb.EVENT_TYPE_UNDEFINED;
            N3 n3 = new N3("", "", 3, 0, publicLogger);
            C0234xi c0234xi = j2.h;
            Gh gh = j2.b;
            c0234xi.getClass();
            c0234xi.a(C0234xi.a(n3, gh), gh, 1, (Map) null);
        }
        if (z) {
            C0048pb.a(handler, j2, this);
        }
    }

    public RunnableC0070qb(Handler handler, J2 j2) {
        this.a = new WeakReference(handler);
        this.b = new WeakReference(j2);
    }
}
