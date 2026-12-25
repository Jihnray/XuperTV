package io.appmetrica.analytics.locationapi.internal;

import kotlin.jvm.internal.g;
import kotlin.jvm.internal.k;
import p0.a;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class LocationFilter {
    private final long a;
    private final float b;

    public LocationFilter() {
        this(0L, 0.0f, 3, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!k.a(LocationFilter.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type io.appmetrica.analytics.locationapi.internal.LocationFilter");
        }
        LocationFilter locationFilter = (LocationFilter) obj;
        return this.a == locationFilter.a && this.b == locationFilter.b;
    }

    public LocationFilter(long j, float f) {
        this.a = j;
        this.b = f;
    }

    public final float getUpdateDistanceInterval() {
        return this.b;
    }

    public final long getUpdateTimeInterval() {
        return this.a;
    }

    public int hashCode() {
        return Float.floatToIntBits(this.b) + (a.a(this.a) * 31);
    }

    public String toString() {
        return "LocationFilter(updateTimeInterval=" + this.a + ", updateDistanceInterval=" + this.b + ')';
    }

    public /* synthetic */ LocationFilter(long j, float f, int i, g gVar) {
        this((i & 1) != 0 ? 5000L : j, (i & 2) != 0 ? 10.0f : f);
    }
}
