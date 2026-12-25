package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d4 {
    final q4 a;

    d4(g9 g9Var) {
        this.a = g9Var.c0();
    }

    final boolean a() {
        try {
            g4.d dVarA = g4.e.a(this.a.f());
            if (dVarA != null) {
                return dVarA.e("com.android.vending", 128).versionCode >= 80837300;
            }
            this.a.b().v().a("Failed to get PackageManager for Install Referrer Play Store compatibility check");
            return false;
        } catch (Exception e8) {
            this.a.b().v().b("Failed to retrieve Play Store version for Install Referrer", e8);
            return false;
        }
    }
}
