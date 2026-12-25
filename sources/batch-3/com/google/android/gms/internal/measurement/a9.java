package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class a9 implements ja {
    private static final a9 a = new a9();

    private a9() {
    }

    public static a9 c() {
        return a;
    }

    @Override // com.google.android.gms.internal.measurement.ja
    public final ia a(Class cls) {
        if (!f9.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
        try {
            return (ia) f9.v(cls.asSubclass(f9.class)).w(3, null, null);
        } catch (Exception e) {
            throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e);
        }
    }

    @Override // com.google.android.gms.internal.measurement.ja
    public final boolean b(Class cls) {
        return f9.class.isAssignableFrom(cls);
    }
}
