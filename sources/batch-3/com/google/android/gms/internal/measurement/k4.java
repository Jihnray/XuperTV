package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class k4 extends f9 implements ma {
    private static final k4 zza;
    private int zze;
    private int zzf;
    private e5 zzg;
    private e5 zzh;
    private boolean zzi;

    static /* synthetic */ void D(k4 k4Var, int i) {
        k4Var.zze |= 1;
        k4Var.zzf = i;
    }

    static /* synthetic */ void G(k4 k4Var, e5 e5Var) {
        k4Var.zzh = e5Var;
        k4Var.zze |= 4;
    }

    static /* synthetic */ void H(k4 k4Var, boolean z) {
        k4Var.zze |= 8;
        k4Var.zzi = z;
    }

    public final boolean I() {
        return this.zzi;
    }

    public final boolean J() {
        return (this.zze & 1) != 0;
    }

    public final boolean K() {
        return (this.zze & 8) != 0;
    }

    public final boolean L() {
        return (this.zze & 4) != 0;
    }

    public final int y() {
        return this.zzf;
    }

    static {
        k4 k4Var = new k4();
        zza = k4Var;
        f9.s(k4.class, k4Var);
    }

    public static j4 z() {
        return (j4) zza.t();
    }

    public final e5 B() {
        e5 e5Var = this.zzg;
        return e5Var == null ? e5.G() : e5Var;
    }

    public final e5 C() {
        e5 e5Var = this.zzh;
        return e5Var == null ? e5.G() : e5Var;
    }

    @Override // com.google.android.gms.internal.measurement.f9
    protected final Object w(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return f9.q(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဇ\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new k4();
        }
        f4 f4Var = null;
        if (i2 == 4) {
            return new j4(f4Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    private k4() {
    }

    static /* synthetic */ void F(k4 k4Var, e5 e5Var) {
        e5Var.getClass();
        k4Var.zzg = e5Var;
        k4Var.zze |= 2;
    }
}
