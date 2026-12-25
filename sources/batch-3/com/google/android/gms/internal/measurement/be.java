package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class be implements ae {
    public static final a7 a;
    public static final a7 b;
    public static final a7 c;
    public static final a7 d;
    public static final a7 e;
    public static final a7 f;
    public static final a7 g;
    public static final a7 h;
    public static final a7 i;
    public static final a7 j;
    public static final a7 k;
    public static final a7 l;
    public static final a7 m;
    public static final a7 n;

    @Override // com.google.android.gms.internal.measurement.ae
    public final boolean b() {
        return true;
    }

    static {
        w6 w6VarA = new w6(o6.a("com.google.android.gms.measurement")).b().a();
        a = w6VarA.f("measurement.redaction.app_instance_id", true);
        b = w6VarA.f("measurement.redaction.client_ephemeral_aiid_generation", true);
        c = w6VarA.f("measurement.redaction.config_redacted_fields", true);
        d = w6VarA.f("measurement.redaction.device_info", true);
        e = w6VarA.f("measurement.redaction.e_tag", true);
        f = w6VarA.f("measurement.redaction.enhanced_uid", true);
        g = w6VarA.f("measurement.redaction.populate_ephemeral_app_instance_id", true);
        h = w6VarA.f("measurement.redaction.google_signals", true);
        i = w6VarA.f("measurement.redaction.no_aiid_in_config_request", true);
        j = w6VarA.f("measurement.redaction.retain_major_os_version", true);
        k = w6VarA.f("measurement.redaction.scion_payload_generator", true);
        l = w6VarA.f("measurement.redaction.upload_redacted_fields", true);
        m = w6VarA.f("measurement.redaction.upload_subdomain_override", true);
        n = w6VarA.f("measurement.redaction.user_id", true);
    }

    @Override // com.google.android.gms.internal.measurement.ae
    public final boolean a() {
        return ((Boolean) g.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.ae
    public final boolean c() {
        return ((Boolean) a.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.ae
    public final boolean d() {
        return ((Boolean) b.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.ae
    public final boolean e() {
        return ((Boolean) c.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.ae
    public final boolean f() {
        return ((Boolean) h.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.ae
    public final boolean g() {
        return ((Boolean) d.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.ae
    public final boolean h() {
        return ((Boolean) f.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.ae
    public final boolean i() {
        return ((Boolean) k.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.ae
    public final boolean j() {
        return ((Boolean) i.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.ae
    public final boolean k() {
        return ((Boolean) j.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.ae
    public final boolean l() {
        return ((Boolean) m.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.ae
    public final boolean m() {
        return ((Boolean) e.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.ae
    public final boolean n() {
        return ((Boolean) n.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.ae
    public final boolean o() {
        return ((Boolean) l.b()).booleanValue();
    }
}
