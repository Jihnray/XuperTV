package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class md implements ld {
    public static final a7 a;
    public static final a7 b;
    public static final a7 c;
    public static final a7 d;
    public static final a7 e;

    @Override // com.google.android.gms.internal.measurement.ld
    public final boolean b() {
        return true;
    }

    static {
        w6 w6VarA = new w6(o6.a("com.google.android.gms.measurement")).b().a();
        a = w6VarA.f("measurement.client.global_params", true);
        b = w6VarA.f("measurement.service.global_params_in_payload", true);
        c = w6VarA.f("measurement.service.clear_global_params_on_uninstall", true);
        d = w6VarA.f("measurement.service.global_params", true);
        e = w6VarA.d("measurement.id.service.global_params", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.ld
    public final boolean c() {
        return ((Boolean) c.b()).booleanValue();
    }
}
