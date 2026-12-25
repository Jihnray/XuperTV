package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Rk {
    public final yo a;

    public final long a() {
        long jOptLong;
        yo yoVar = this.a;
        synchronized (yoVar) {
            jOptLong = yoVar.a.a().optLong("session_id", -1L);
        }
        long j = jOptLong >= 10000000000L ? 1 + jOptLong : 10000000000L;
        this.a.b(j);
        return j;
    }

    public Rk(yo yoVar) {
        this.a = yoVar;
    }
}
