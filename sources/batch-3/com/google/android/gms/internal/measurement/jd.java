package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class jd implements id {
    public static final a7 a;
    public static final a7 b;
    public static final a7 c;

    @Override // com.google.android.gms.internal.measurement.id
    public final boolean b() {
        return true;
    }

    static {
        w6 w6VarA = new w6(o6.a("com.google.android.gms.measurement")).a();
        a = w6VarA.f("measurement.client.sessions.check_on_reset_and_enable2", true);
        b = w6VarA.f("measurement.client.sessions.check_on_startup", true);
        c = w6VarA.f("measurement.client.sessions.start_session_before_view_screen", true);
    }

    @Override // com.google.android.gms.internal.measurement.id
    public final boolean c() {
        return ((Boolean) a.b()).booleanValue();
    }
}
