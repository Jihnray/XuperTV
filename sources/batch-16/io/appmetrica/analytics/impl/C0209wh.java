package io.appmetrica.analytics.impl;

import java.util.HashMap;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.wh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0209wh {
    public final Q5 a;
    public final boolean b;
    public final int c;
    public final HashMap d;
    public final Gh e;

    public final String toString() {
        return "ReportToSend(report=" + this.a + ", serviceDataReporterType=" + this.c + ", environment=" + this.e + ", isCrashReport=" + this.b + ", trimmedFields=" + this.d + ')';
    }

    public C0209wh(Q5 q5, boolean z, int i, HashMap map, Gh gh) {
        this.a = q5;
        this.b = z;
        this.c = i;
        this.d = map;
        this.e = gh;
    }
}
