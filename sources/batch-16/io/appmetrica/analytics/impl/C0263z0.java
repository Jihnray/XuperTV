package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.z0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class C0263z0 {
    public static boolean a() {
        boolean z;
        synchronized (C0241y0.class) {
            z = C0241y0.f;
        }
        return z;
    }

    public static void b() {
        synchronized (C0241y0.class) {
            C0241y0.f = true;
        }
    }
}
