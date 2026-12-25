package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c5 extends f9 implements ma {
    private static final c5 zza;
    private int zze;
    private int zzf = 1;
    private l9 zzg = f9.n();

    static {
        c5 c5Var = new c5();
        zza = c5Var;
        f9.s(c5.class, c5Var);
    }

    public static a5 y() {
        return (a5) zza.t();
    }

    @Override // com.google.android.gms.internal.measurement.f9
    protected final Object w(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return f9.q(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဌ\u0000\u0002\u001b", new Object[]{"zze", "zzf", b5.a, "zzg", q4.class});
        }
        if (i2 == 3) {
            return new c5();
        }
        f4 f4Var = null;
        if (i2 == 4) {
            return new a5(f4Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    private c5() {
    }

    static /* synthetic */ void A(c5 c5Var, q4 q4Var) {
        q4Var.getClass();
        l9 l9Var = c5Var.zzg;
        if (!l9Var.d()) {
            c5Var.zzg = f9.o(l9Var);
        }
        c5Var.zzg.add(q4Var);
    }
}
