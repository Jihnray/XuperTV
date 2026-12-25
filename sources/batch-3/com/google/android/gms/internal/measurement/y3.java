package com.google.android.gms.internal.measurement;

import com.bytedance.boost_multidex.BuildConfig;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class y3 extends f9 implements ma {
    private static final y3 zza;
    private int zze;
    private String zzf = BuildConfig.FLAVOR;
    private boolean zzg;
    private boolean zzh;
    private int zzi;

    public final String A() {
        return this.zzf;
    }

    public final boolean C() {
        return this.zzg;
    }

    public final boolean D() {
        return this.zzh;
    }

    public final boolean F() {
        return (this.zze & 2) != 0;
    }

    public final boolean G() {
        return (this.zze & 4) != 0;
    }

    public final boolean H() {
        return (this.zze & 8) != 0;
    }

    public final int y() {
        return this.zzi;
    }

    static {
        y3 y3Var = new y3();
        zza = y3Var;
        f9.s(y3.class, y3Var);
    }

    @Override // com.google.android.gms.internal.measurement.f9
    protected final Object w(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return f9.q(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004င\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new y3();
        }
        t3 t3Var = null;
        if (i2 == 4) {
            return new x3(t3Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    private y3() {
    }

    static /* synthetic */ void B(y3 y3Var, String str) {
        str.getClass();
        y3Var.zze |= 1;
        y3Var.zzf = str;
    }
}
