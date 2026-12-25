package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Dm {
    public final int a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Dm) && this.a == ((Dm) obj).a;
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        return "StartupUpdateConfig(intervalSeconds=" + this.a + ')';
    }

    public Dm(int i) {
        this.a = i;
    }
}
