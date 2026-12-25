package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.executors.SafeRunnable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class md extends SafeRunnable {
    public final /* synthetic */ C0028od a;
    public final /* synthetic */ String b;
    public final /* synthetic */ byte[] c;

    public md(C0028od c0028od, String str, byte[] bArr) {
        this.a = c0028od;
        this.b = str;
        this.c = bArr;
    }

    public final void runSafety() {
        C0028od.a(this.a).setSessionExtra(this.b, this.c);
    }
}
