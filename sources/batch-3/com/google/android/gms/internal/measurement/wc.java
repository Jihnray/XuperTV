package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class wc implements vc {
    public static final a7 a;
    public static final a7 b;
    public static final a7 c;

    @Override // com.google.android.gms.internal.measurement.vc
    public final boolean b() {
        return true;
    }

    static {
        w6 w6VarA = new w6(o6.a("com.google.android.gms.measurement")).b().a();
        a = w6VarA.f("measurement.collection.event_safelist", true);
        b = w6VarA.f("measurement.service.store_null_safelist", true);
        c = w6VarA.f("measurement.service.store_safelist", true);
    }

    @Override // com.google.android.gms.internal.measurement.vc
    public final boolean c() {
        return ((Boolean) b.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.vc
    public final boolean d() {
        return ((Boolean) c.b()).booleanValue();
    }
}
