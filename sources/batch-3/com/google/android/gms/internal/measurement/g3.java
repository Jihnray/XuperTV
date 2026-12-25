package com.google.android.gms.internal.measurement;

import com.bytedance.boost_multidex.BuildConfig;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class g3 extends f9 implements ma {
    private static final g3 zza;
    private int zze;
    private s3 zzf;
    private l3 zzg;
    private boolean zzh;
    private String zzi = BuildConfig.FLAVOR;

    static /* synthetic */ void D(g3 g3Var, String str) {
        g3Var.zze |= 8;
        g3Var.zzi = str;
    }

    public static g3 z() {
        return zza;
    }

    public final String C() {
        return this.zzi;
    }

    public final boolean F() {
        return this.zzh;
    }

    public final boolean G() {
        return (this.zze & 4) != 0;
    }

    public final boolean H() {
        return (this.zze & 2) != 0;
    }

    public final boolean I() {
        return (this.zze & 8) != 0;
    }

    public final boolean J() {
        return (this.zze & 1) != 0;
    }

    static {
        g3 g3Var = new g3();
        zza = g3Var;
        f9.s(g3.class, g3Var);
    }

    public final l3 A() {
        l3 l3Var = this.zzg;
        return l3Var == null ? l3.z() : l3Var;
    }

    public final s3 B() {
        s3 s3Var = this.zzf;
        return s3Var == null ? s3.A() : s3Var;
    }

    @Override // com.google.android.gms.internal.measurement.f9
    protected final Object w(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return f9.q(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဇ\u0002\u0004ဈ\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new g3();
        }
        a3 a3Var = null;
        if (i2 == 4) {
            return new f3(a3Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    private g3() {
    }
}
