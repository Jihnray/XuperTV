package com.google.android.gms.internal.measurement;

import com.bytedance.boost_multidex.BuildConfig;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e4 extends f9 implements ma {
    private static final e4 zza;
    private int zze;
    private String zzf = BuildConfig.FLAVOR;
    private String zzg = BuildConfig.FLAVOR;

    public final String A() {
        return this.zzg;
    }

    public final String z() {
        return this.zzf;
    }

    static {
        e4 e4Var = new e4();
        zza = e4Var;
        f9.s(e4.class, e4Var);
    }

    @Override // com.google.android.gms.internal.measurement.f9
    protected final Object w(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return f9.q(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new e4();
        }
        t3 t3Var = null;
        if (i2 == 4) {
            return new d4(t3Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    private e4() {
    }
}
