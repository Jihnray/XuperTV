package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.StartupParamsCallback;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class j1 implements Runnable {
    public final /* synthetic */ Context a;
    public final /* synthetic */ StartupParamsCallback b;
    public final /* synthetic */ List c;
    public final /* synthetic */ C0147u1 d;

    public j1(C0147u1 c0147u1, Context context, StartupParamsCallback startupParamsCallback, List list) {
        this.d = c0147u1;
        this.a = context;
        this.b = startupParamsCallback;
        this.c = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0263z0 c0263z0 = this.d.a;
        Context applicationContext = this.a.getApplicationContext();
        c0263z0.getClass();
        C0241y0 c0241y0A = C0241y0.a(applicationContext);
        c0241y0A.f().a(this.b, this.c);
    }
}
