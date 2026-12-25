package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class ca implements ja {
    private final ja[] a;

    ca(ja... jaVarArr) {
        this.a = jaVarArr;
    }

    @Override // com.google.android.gms.internal.measurement.ja
    public final ia a(Class cls) {
        ja[] jaVarArr = this.a;
        for (int i = 0; i < 2; i++) {
            ja jaVar = jaVarArr[i];
            if (jaVar.b(cls)) {
                return jaVar.a(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // com.google.android.gms.internal.measurement.ja
    public final boolean b(Class cls) {
        ja[] jaVarArr = this.a;
        for (int i = 0; i < 2; i++) {
            if (jaVarArr[i].b(cls)) {
                return true;
            }
        }
        return false;
    }
}
