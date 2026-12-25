package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class kd extends SafeRunnable {
    public final /* synthetic */ C0028od a;
    public final /* synthetic */ int b;
    public final /* synthetic */ String c;

    public kd(C0028od c0028od, int i, String str) {
        this.a = c0028od;
        this.b = i;
        this.c = str;
    }

    public final void runSafety() {
        C0028od.a(this.a).a(new G9(this.b, this.c));
    }
}
