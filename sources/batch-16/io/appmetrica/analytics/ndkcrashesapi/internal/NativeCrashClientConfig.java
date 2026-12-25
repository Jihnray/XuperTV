package io.appmetrica.analytics.ndkcrashesapi.internal;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class NativeCrashClientConfig {
    private final String a;
    private final String b;

    public final String getNativeCrashFolder() {
        return this.a;
    }

    public final String getNativeCrashMetadata() {
        return this.b;
    }

    public NativeCrashClientConfig(String str, String str2) {
        this.a = str;
        this.b = str2;
    }
}
