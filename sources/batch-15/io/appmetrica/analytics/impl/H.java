package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract /* synthetic */ class H {
    public static /* synthetic */ String a(int i) {
        if (i == 1) {
            return "ALLOWED";
        }
        if (i == 2) {
            return "FORBIDDEN_BY_CLIENT_CONFIG";
        }
        if (i != 3) {
            return i != 4 ? "null" : "UNKNOWN";
        }
        return "FORBIDDEN_BY_REMOTE_CONFIG";
    }
}
