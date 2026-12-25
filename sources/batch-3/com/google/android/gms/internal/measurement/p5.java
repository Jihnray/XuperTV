package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class p5 extends f9 implements ma {
    private static final p5 zza;
    private int zze;
    private l9 zzf = f9.n();
    private l5 zzg;

    public final List A() {
        return this.zzf;
    }

    static {
        p5 p5Var = new p5();
        zza = p5Var;
        f9.s(p5.class, p5Var);
    }

    @Override // com.google.android.gms.internal.measurement.f9
    protected final Object w(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return f9.q(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000", new Object[]{"zze", "zzf", u5.class, "zzg"});
        }
        if (i2 == 3) {
            return new p5();
        }
        j5 j5Var = null;
        if (i2 == 4) {
            return new o5(j5Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final l5 y() {
        l5 l5Var = this.zzg;
        return l5Var == null ? l5.A() : l5Var;
    }

    private p5() {
    }
}
