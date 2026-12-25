package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class ce implements to {
    public final String a;

    public final ro a(Object obj) {
        if (obj != null) {
            return new ro(this, true, "");
        }
        return new ro(this, false, this.a + " is null.");
    }

    public ce(String str) {
        this.a = str;
    }

    public final String a() {
        return this.a;
    }
}
