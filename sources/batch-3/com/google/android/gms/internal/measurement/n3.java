package com.google.android.gms.internal.measurement;

import com.bytedance.boost_multidex.BuildConfig;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class n3 extends f9 implements ma {
    private static final n3 zza;
    private int zze;
    private int zzf;
    private String zzg = BuildConfig.FLAVOR;
    private g3 zzh;
    private boolean zzi;
    private boolean zzj;
    private boolean zzk;

    static /* synthetic */ void D(n3 n3Var, String str) {
        n3Var.zze |= 2;
        n3Var.zzg = str;
    }

    public final String C() {
        return this.zzg;
    }

    public final boolean F() {
        return this.zzi;
    }

    public final boolean G() {
        return this.zzj;
    }

    public final boolean H() {
        return this.zzk;
    }

    public final boolean I() {
        return (this.zze & 1) != 0;
    }

    public final boolean J() {
        return (this.zze & 32) != 0;
    }

    public final int y() {
        return this.zzf;
    }

    static {
        n3 n3Var = new n3();
        zza = n3Var;
        f9.s(n3.class, n3Var);
    }

    public static m3 A() {
        return (m3) zza.t();
    }

    @Override // com.google.android.gms.internal.measurement.f9
    protected final Object w(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return f9.q(zza, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001င\u0000\u0002ဈ\u0001\u0003ဉ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i2 == 3) {
            return new n3();
        }
        a3 a3Var = null;
        if (i2 == 4) {
            return new m3(a3Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final g3 z() {
        g3 g3Var = this.zzh;
        return g3Var == null ? g3.z() : g3Var;
    }

    private n3() {
    }
}
