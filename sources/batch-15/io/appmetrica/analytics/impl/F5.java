package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.IReporter;
import io.appmetrica.analytics.coreapi.internal.lifecycle.ActivityEvent;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class F5 {
    public final o a;
    public final IReporter b;
    public Context c;
    public final E5 d;

    public F5(o oVar) {
        this(oVar, 0);
    }

    public final synchronized void a(Context context) {
        if (this.c == null) {
            Context applicationContext = context.getApplicationContext();
            this.a.a(applicationContext);
            this.a.registerListener(this.d, new ActivityEvent[]{ActivityEvent.RESUMED, ActivityEvent.PAUSED});
            this.c = applicationContext;
        }
    }

    public F5(o oVar, IReporter iReporter) {
        this.a = oVar;
        this.b = iReporter;
        this.d = new E5(this);
    }

    public /* synthetic */ F5(o oVar, int i) {
        this(oVar, y1.a());
    }

    public final synchronized Context a() {
        return this.c;
    }
}
