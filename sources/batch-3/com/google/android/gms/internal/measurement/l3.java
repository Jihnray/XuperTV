package com.google.android.gms.internal.measurement;

import com.bytedance.boost_multidex.BuildConfig;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class l3 extends f9 implements ma {
    private static final l3 zza;
    private int zze;
    private int zzf;
    private boolean zzg;
    private String zzh = BuildConfig.FLAVOR;
    private String zzi = BuildConfig.FLAVOR;
    private String zzj = BuildConfig.FLAVOR;

    public static l3 z() {
        return zza;
    }

    public final String A() {
        return this.zzh;
    }

    public final String B() {
        return this.zzj;
    }

    public final String C() {
        return this.zzi;
    }

    public final boolean D() {
        return this.zzg;
    }

    public final boolean F() {
        return (this.zze & 1) != 0;
    }

    public final boolean G() {
        return (this.zze & 4) != 0;
    }

    public final boolean H() {
        return (this.zze & 2) != 0;
    }

    public final boolean I() {
        return (this.zze & 16) != 0;
    }

    public final boolean J() {
        return (this.zze & 8) != 0;
    }

    public final int K() {
        int iA = k3.a(this.zzf);
        if (iA == 0) {
            return 1;
        }
        return iA;
    }

    static {
        l3 l3Var = new l3();
        zza = l3Var;
        f9.s(l3.class, l3Var);
    }

    @Override // com.google.android.gms.internal.measurement.f9
    protected final Object w(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return f9.q(zza, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဇ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004", new Object[]{"zze", "zzf", j3.a, "zzg", "zzh", "zzi", "zzj"});
        }
        if (i2 == 3) {
            return new l3();
        }
        a3 a3Var = null;
        if (i2 == 4) {
            return new h3(a3Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    private l3() {
    }
}
