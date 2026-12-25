package io.appmetrica.analytics.impl;

import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class af extends AbstractC0274zd implements Co {
    public static final Ze d = new Ze("LOCATION_TRACKING_ENABLED", null);
    public static final Ze e = new Ze("PREF_KEY_OFFSET", null);
    public static final Ze f = new Ze("UNCHECKED_TIME", null);
    public static final Ze g = new Ze("STATISTICS_RESTRICTED_IN_MAIN", null);
    public static final Ze h = new Ze("LAST_IDENTITY_LIGHT_SEND_TIME", null);
    public static final Ze i = new Ze("NEXT_REPORT_SEND_ATTEMPT_NUMBER", null);
    public static final Ze j = new Ze("NEXT_LOCATION_SEND_ATTEMPT_NUMBER", null);
    public static final Ze k = new Ze("NEXT_STARTUP_SEND_ATTEMPT_NUMBER", null);
    public static final Ze l = new Ze("LAST_REPORT_SEND_ATTEMPT_TIME", null);
    public static final Ze m = new Ze("LAST_LOCATION_SEND_ATTEMPT_TIME", null);
    public static final Ze n = new Ze("LAST_STARTUP_SEND_ATTEMPT_TIME", null);
    public static final Ze o = new Ze("SATELLITE_PRELOAD_INFO_CHECKED", null);
    public static final Ze p = new Ze("SATELLITE_CLIDS_CHECKED", null);
    public static final Ze q = new Ze("VITAL_DATA", null);
    public static final Ze r = new Ze("LAST_KOTLIN_VERSION_SEND_TIME", null);
    public static final Ze s = new Ze("ADV_IDENTIFIERS_TRACKING_ENABLED", null);

    public final long a(int i2) {
        return this.a.getLong(e.b, i2);
    }

    public final boolean b(boolean z) {
        return this.a.getBoolean(f.b, z);
    }

    public final af c(boolean z) {
        return (af) b(g.b, z);
    }

    public final af d(long j2) {
        return (af) b(e.b, j2);
    }

    public final boolean e() {
        return this.a.getBoolean(d.b, false);
    }

    public final void f(boolean z) {
        b(d.b, z).b();
    }

    public final af g() {
        return (af) b(p.b, true);
    }

    public final af h() {
        return (af) b(o.b, true);
    }

    public final boolean i() {
        return this.a.getBoolean(o.b, false);
    }

    public final boolean j() {
        return this.a.getBoolean(p.b, false);
    }

    public af(Ia ia) {
        super(ia);
    }

    public final long a(long j2) {
        return this.a.getLong(h.b, j2);
    }

    public final af b(long j2) {
        return (af) b(h.b, j2);
    }

    public final af c(long j2) {
        return (af) b(r.b, j2);
    }

    public final af d(boolean z) {
        return (af) b(f.b, z);
    }

    public final void e(boolean z) {
        b(s.b, z).b();
    }

    public final long f() {
        return this.a.getLong(r.b, 0L);
    }

    public final String a() {
        return this.a.getString(q.b, null);
    }

    public final af b(Ud ud, int i2) {
        Ze ze;
        int iOrdinal = ud.ordinal();
        if (iOrdinal == 0) {
            ze = i;
        } else if (iOrdinal != 1) {
            ze = iOrdinal != 2 ? null : k;
        } else {
            ze = j;
        }
        return ze != null ? (af) b(ze.b, i2) : this;
    }

    @Override // io.appmetrica.analytics.impl.Ye
    public final Set<String> c() {
        return this.a.a();
    }

    public final Boolean d() {
        Ze ze = g;
        if (!this.a.a(ze.b)) {
            return null;
        }
        return Boolean.valueOf(this.a.getBoolean(ze.b, true));
    }

    @Override // io.appmetrica.analytics.impl.AbstractC0274zd
    public final String f(String str) {
        return new Ze(str, null).b;
    }

    public final void a(String str) {
        b(q.b, str).b();
    }

    public final boolean a(boolean z) {
        return this.a.getBoolean(s.b, z);
    }

    public final af b(Ud ud, long j2) {
        Ze ze;
        int iOrdinal = ud.ordinal();
        if (iOrdinal == 0) {
            ze = l;
        } else if (iOrdinal != 1) {
            ze = iOrdinal != 2 ? null : n;
        } else {
            ze = m;
        }
        return ze != null ? (af) b(ze.b, j2) : this;
    }

    public final int a(Ud ud, int i2) {
        Ze ze;
        int iOrdinal = ud.ordinal();
        if (iOrdinal == 0) {
            ze = i;
        } else if (iOrdinal != 1) {
            ze = iOrdinal != 2 ? null : k;
        } else {
            ze = j;
        }
        if (ze == null) {
            return i2;
        }
        return this.a.getInt(ze.b, i2);
    }

    public final long a(Ud ud, long j2) {
        Ze ze;
        int iOrdinal = ud.ordinal();
        if (iOrdinal == 0) {
            ze = l;
        } else if (iOrdinal != 1) {
            ze = iOrdinal != 2 ? null : n;
        } else {
            ze = m;
        }
        if (ze == null) {
            return j2;
        }
        return this.a.getLong(ze.b, j2);
    }
}
