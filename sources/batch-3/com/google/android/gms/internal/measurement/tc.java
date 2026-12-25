package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class tc implements sc {
    public static final a7 a;
    public static final a7 b;
    public static final a7 c;
    public static final a7 d;

    static {
        w6 w6VarA = new w6(o6.a("com.google.android.gms.measurement")).a();
        a = w6VarA.f("measurement.client.consent_state_v1", true);
        b = w6VarA.f("measurement.client.3p_consent_state_v1", true);
        c = w6VarA.f("measurement.service.consent_state_v1_W36", true);
        d = w6VarA.d("measurement.service.storage_consent_support_version", 203600L);
    }

    @Override // com.google.android.gms.internal.measurement.sc
    public final long b() {
        return ((Long) d.b()).longValue();
    }
}
