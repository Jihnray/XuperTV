package io.appmetrica.analytics.coreapi.internal.identifiers;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public enum AppSetIdScope {
    UNKNOWN(""),
    APP("app"),
    DEVELOPER("developer");

    private final String a;

    public final String getValue() {
        return this.a;
    }

    AppSetIdScope(String str) {
        this.a = str;
    }
}
