package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class ha {
    private static final ga a;
    private static final ga b;

    static ga a() {
        return a;
    }

    static ga b() {
        return b;
    }

    static {
        ga gaVar;
        try {
            gaVar = (ga) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            gaVar = null;
        }
        a = gaVar;
        b = new ga();
    }
}
