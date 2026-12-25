package com.google.android.gms.internal.measurement;

import com.bytedance.boost_multidex.BuildConfig;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class u5 extends f9 implements ma {
    private static final u5 zza;
    private int zze;
    private int zzf;
    private l9 zzg = f9.n();
    private String zzh = BuildConfig.FLAVOR;
    private String zzi = BuildConfig.FLAVOR;
    private boolean zzj;
    private double zzk;

    public final String A() {
        return this.zzh;
    }

    public final String B() {
        return this.zzi;
    }

    public final List C() {
        return this.zzg;
    }

    public final boolean D() {
        return this.zzj;
    }

    public final boolean F() {
        return (this.zze & 8) != 0;
    }

    public final boolean G() {
        return (this.zze & 16) != 0;
    }

    public final boolean H() {
        return (this.zze & 4) != 0;
    }

    public final int I() {
        int iA = t5.a(this.zzf);
        if (iA == 0) {
            return 1;
        }
        return iA;
    }

    public final double y() {
        return this.zzk;
    }

    static {
        u5 u5Var = new u5();
        zza = u5Var;
        f9.s(u5.class, u5Var);
    }

    @Override // com.google.android.gms.internal.measurement.f9
    protected final Object w(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return f9.q(zza, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001ဌ\u0000\u0002\u001b\u0003ဈ\u0001\u0004ဈ\u0002\u0005ဇ\u0003\u0006က\u0004", new Object[]{"zze", "zzf", s5.a, "zzg", u5.class, "zzh", "zzi", "zzj", "zzk"});
        }
        if (i2 == 3) {
            return new u5();
        }
        j5 j5Var = null;
        if (i2 == 4) {
            return new q5(j5Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    private u5() {
    }
}
