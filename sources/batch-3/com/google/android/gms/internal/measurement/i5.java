package com.google.android.gms.internal.measurement;

import com.bytedance.boost_multidex.BuildConfig;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class i5 extends f9 implements ma {
    private static final i5 zza;
    private int zze;
    private long zzf;
    private String zzg = BuildConfig.FLAVOR;
    private String zzh = BuildConfig.FLAVOR;
    private long zzi;
    private float zzj;
    private double zzk;

    static /* synthetic */ void G(i5 i5Var, long j) {
        i5Var.zze |= 1;
        i5Var.zzf = j;
    }

    static /* synthetic */ void J(i5 i5Var) {
        i5Var.zze &= -5;
        i5Var.zzh = zza.zzh;
    }

    static /* synthetic */ void K(i5 i5Var, long j) {
        i5Var.zze |= 8;
        i5Var.zzi = j;
    }

    static /* synthetic */ void L(i5 i5Var) {
        i5Var.zze &= -9;
        i5Var.zzi = 0L;
    }

    static /* synthetic */ void M(i5 i5Var, double d) {
        i5Var.zze |= 32;
        i5Var.zzk = d;
    }

    static /* synthetic */ void N(i5 i5Var) {
        i5Var.zze &= -33;
        i5Var.zzk = 0.0d;
    }

    public final long A() {
        return this.zzf;
    }

    public final String D() {
        return this.zzg;
    }

    public final String F() {
        return this.zzh;
    }

    public final boolean O() {
        return (this.zze & 32) != 0;
    }

    public final boolean Q() {
        return (this.zze & 8) != 0;
    }

    public final boolean R() {
        return (this.zze & 1) != 0;
    }

    public final boolean S() {
        return (this.zze & 4) != 0;
    }

    public final double y() {
        return this.zzk;
    }

    public final long z() {
        return this.zzi;
    }

    static {
        i5 i5Var = new i5();
        zza = i5Var;
        f9.s(i5.class, i5Var);
    }

    public static h5 B() {
        return (h5) zza.t();
    }

    @Override // com.google.android.gms.internal.measurement.f9
    protected final Object w(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return f9.q(zza, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005ခ\u0004\u0006က\u0005", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i2 == 3) {
            return new i5();
        }
        f4 f4Var = null;
        if (i2 == 4) {
            return new h5(f4Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    private i5() {
    }

    static /* synthetic */ void H(i5 i5Var, String str) {
        str.getClass();
        i5Var.zze |= 2;
        i5Var.zzg = str;
    }

    static /* synthetic */ void I(i5 i5Var, String str) {
        str.getClass();
        i5Var.zze |= 4;
        i5Var.zzh = str;
    }
}
