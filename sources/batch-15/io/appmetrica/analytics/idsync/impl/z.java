package io.appmetrica.analytics.idsync.impl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class z {
    public final String a;
    public final long b;
    public final int c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return kotlin.jvm.internal.k.a(this.a, zVar.a) && this.b == zVar.b && this.c == zVar.c;
    }

    public final int hashCode() {
        return v.a(this.c) + ((p0.a.a(this.b) + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "RequestState(type=" + this.a + ", lastAttempt=" + this.b + ", lastAttemptResult=" + u.b(this.c) + ')';
    }

    public z(String str, long j, int i) {
        this.a = str;
        this.b = j;
        this.c = i;
    }
}
