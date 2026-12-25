package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class dd implements bd {
    public static final a7 a;
    public static final a7 b;
    public static final a7 c;
    public static final a7 d;

    @Override // com.google.android.gms.internal.measurement.bd
    public final boolean b() {
        return true;
    }

    static {
        w6 w6VarA = new w6(o6.a("com.google.android.gms.measurement")).a();
        a = w6VarA.f("measurement.service.audience.fix_skip_audience_with_failed_filters", true);
        b = w6VarA.f("measurement.audience.refresh_event_count_filters_timestamp", false);
        c = w6VarA.f("measurement.audience.use_bundle_end_timestamp_for_non_sequence_property_filters", false);
        d = w6VarA.f("measurement.audience.use_bundle_timestamp_for_event_count_filters", false);
    }

    @Override // com.google.android.gms.internal.measurement.bd
    public final boolean c() {
        return ((Boolean) b.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.bd
    public final boolean d() {
        return ((Boolean) c.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.bd
    public final boolean e() {
        return ((Boolean) d.b()).booleanValue();
    }
}
