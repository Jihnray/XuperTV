package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class B3 extends S7 {
    @Override // io.appmetrica.analytics.impl.S7
    public final boolean a(s3 s3Var, s3 s3Var2) {
        if (!mo.a(s3Var2.a)) {
            if (mo.a(s3Var.a)) {
                return false;
            }
            T7 t7 = s3Var.b;
            if (t7 == T7.c) {
                if (((Number) this.a.a(t7)).intValue() < ((Number) this.a.a(s3Var2.b)).intValue()) {
                    return false;
                }
            } else if (((Number) this.a.a(t7)).intValue() <= ((Number) this.a.a(s3Var2.b)).intValue()) {
                return false;
            }
        }
        return true;
    }
}
