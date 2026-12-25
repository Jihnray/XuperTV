package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class u8 {
    private static final s8 a = new t8();
    private static final s8 b;

    static s8 b() {
        return a;
    }

    static {
        s8 s8Var;
        try {
            s8Var = (s8) Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            s8Var = null;
        }
        b = s8Var;
    }

    static s8 a() {
        s8 s8Var = b;
        if (s8Var != null) {
            return s8Var;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }
}
