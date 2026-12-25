package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class Ek {
    public final Y4 a;
    public final Vk b;
    public final Hk c;
    public long d;
    public long e;
    public AtomicLong f;
    public boolean g;
    public volatile Tk h;
    public long i;
    public long j;
    public final SystemTimeProvider k;

    public final void a() {
        Hk hk = this.c;
        long jElapsedRealtime = this.k.elapsedRealtime();
        Long l = hk.c;
        if (l != null) {
            jElapsedRealtime = l.longValue();
        }
        this.e = jElapsedRealtime;
        Long l2 = this.c.b;
        this.d = l2 == null ? -1L : l2.longValue();
        Long l3 = this.c.e;
        this.f = new AtomicLong(l3 == null ? 0L : l3.longValue());
        Boolean bool = this.c.f;
        this.g = bool == null ? true : bool.booleanValue();
        Long l4 = this.c.g;
        long jLongValue = l4 != null ? l4.longValue() : 0L;
        this.i = jLongValue;
        Hk hk2 = this.c;
        long jLongValue2 = jLongValue - this.e;
        Long l5 = hk2.h;
        if (l5 != null) {
            jLongValue2 = l5.longValue();
        }
        this.j = jLongValue2;
    }

    public final String toString() {
        return "Session{id=" + this.d + ", creationTime=" + this.e + ", currentReportId=" + this.f + ", sessionRequestParams=" + this.h + ", sleepStart=" + this.i + '}';
    }

    public Ek(Y4 y4, Vk vk, Hk hk, SystemTimeProvider systemTimeProvider) {
        this.a = y4;
        this.b = vk;
        this.c = hk;
        this.k = systemTimeProvider;
        a();
    }
}
