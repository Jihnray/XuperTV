package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class fe implements ee {
    public static final a7 a;
    public static final a7 b;

    @Override // com.google.android.gms.internal.measurement.ee
    public final boolean b() {
        return true;
    }

    static {
        w6 w6VarA = new w6(o6.a("com.google.android.gms.measurement")).b().a();
        a = w6VarA.f("measurement.collection.enable_session_stitching_token.client.dev", false);
        b = w6VarA.f("measurement.collection.enable_session_stitching_token.service", false);
    }

    @Override // com.google.android.gms.internal.measurement.ee
    public final boolean c() {
        return ((Boolean) a.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.ee
    public final boolean d() {
        return ((Boolean) b.b()).booleanValue();
    }
}
