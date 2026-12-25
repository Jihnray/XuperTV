package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class sd implements rd {
    public static final a7 a;
    public static final a7 b;
    public static final a7 c;
    public static final a7 d;

    static {
        w6 w6VarA = new w6(o6.a("com.google.android.gms.measurement")).a();
        a = w6VarA.d("measurement.id.lifecycle.app_in_background_parameter", 0L);
        b = w6VarA.f("measurement.lifecycle.app_backgrounded_tracking", true);
        c = w6VarA.f("measurement.lifecycle.app_in_background_parameter", false);
        d = w6VarA.d("measurement.id.lifecycle.app_backgrounded_tracking", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.rd
    public final boolean b() {
        return ((Boolean) c.b()).booleanValue();
    }
}
