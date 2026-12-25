package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class ra {
    private static final qa a;
    private static final qa b;

    static qa a() {
        return a;
    }

    static qa b() {
        return b;
    }

    static {
        qa qaVar;
        try {
            qaVar = (qa) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            qaVar = null;
        }
        a = qaVar;
        b = new qa();
    }
}
