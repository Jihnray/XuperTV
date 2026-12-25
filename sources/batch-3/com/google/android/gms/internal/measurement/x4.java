package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class x4 extends f9 implements ma {
    private static final x4 zza;
    private l9 zze = f9.n();

    public final List B() {
        return this.zze;
    }

    static {
        x4 x4Var = new x4();
        zza = x4Var;
        f9.s(x4.class, x4Var);
    }

    public static v4 y() {
        return (v4) zza.t();
    }

    public final z4 A(int i) {
        return (z4) this.zze.get(0);
    }

    @Override // com.google.android.gms.internal.measurement.f9
    protected final Object w(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return f9.q(zza, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zze", z4.class});
        }
        if (i2 == 3) {
            return new x4();
        }
        f4 f4Var = null;
        if (i2 == 4) {
            return new v4(f4Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    private x4() {
    }

    static /* synthetic */ void C(x4 x4Var, z4 z4Var) {
        z4Var.getClass();
        l9 l9Var = x4Var.zze;
        if (!l9Var.d()) {
            x4Var.zze = f9.o(l9Var);
        }
        x4Var.zze.add(z4Var);
    }
}
