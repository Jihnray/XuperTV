package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class pd implements od {
    public static final a7 a;
    public static final a7 b;
    public static final a7 c;
    public static final a7 d;

    static {
        w6 w6VarA = new w6(o6.a("com.google.android.gms.measurement")).a();
        a = w6VarA.f("measurement.sdk.collection.enable_extend_user_property_size", true);
        b = w6VarA.f("measurement.sdk.collection.last_deep_link_referrer2", true);
        c = w6VarA.f("measurement.sdk.collection.last_deep_link_referrer_campaign2", false);
        d = w6VarA.d("measurement.id.sdk.collection.last_deep_link_referrer2", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.od
    public final boolean b() {
        return ((Boolean) c.b()).booleanValue();
    }
}
