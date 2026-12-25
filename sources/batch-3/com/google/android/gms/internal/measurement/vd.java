package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class vd implements ud {
    public static final a7 a;
    public static final a7 b;
    public static final a7 c;
    public static final a7 d;
    public static final a7 e;

    static {
        w6 w6VarA = new w6(o6.a("com.google.android.gms.measurement")).a();
        a = w6VarA.f("measurement.test.boolean_flag", false);
        b = w6VarA.c("measurement.test.double_flag", -3.0d);
        c = w6VarA.d("measurement.test.int_flag", -2L);
        d = w6VarA.d("measurement.test.long_flag", -1L);
        e = w6VarA.e("measurement.test.string_flag", "---");
    }

    @Override // com.google.android.gms.internal.measurement.ud
    public final double b() {
        return ((Double) b.b()).doubleValue();
    }

    @Override // com.google.android.gms.internal.measurement.ud
    public final long c() {
        return ((Long) c.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.ud
    public final long d() {
        return ((Long) d.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.ud
    public final String e() {
        return (String) e.b();
    }

    @Override // com.google.android.gms.internal.measurement.ud
    public final boolean g() {
        return ((Boolean) a.b()).booleanValue();
    }
}
