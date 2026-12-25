package io.appmetrica.analytics.impl;

import android.app.Activity;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class h1 implements Runnable {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ C0147u1 b;

    public h1(C0147u1 c0147u1, Activity activity) {
        this.b = c0147u1;
        this.a = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0147u1 c0147u1 = this.b;
        Xk xk = c0147u1.h;
        Activity activity = this.a;
        Ja ja = c0147u1.d().a;
        if (activity != null) {
            xk.f.a(activity);
        }
        if (xk.e.a(activity, EnumC0039p.RESUMED)) {
            ja.a(activity);
        }
    }
}
