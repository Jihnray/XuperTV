package io.appmetrica.analytics.idsync.internal.model;

import kotlin.jvm.internal.k;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Preconditions {
    private final NetworkType a;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!k.a(Preconditions.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        if (obj != null) {
            return this.a == ((Preconditions) obj).a;
        }
        throw new NullPointerException("null cannot be cast to non-null type io.appmetrica.analytics.idsync.internal.model.Preconditions");
    }

    public final NetworkType getNetworkType() {
        return this.a;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return "Preconditions(networkType=" + this.a + ')';
    }

    public Preconditions(NetworkType networkType) {
        this.a = networkType;
    }
}
