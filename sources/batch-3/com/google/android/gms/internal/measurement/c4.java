package com.google.android.gms.internal.measurement;

import com.bytedance.boost_multidex.BuildConfig;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c4 extends f9 implements ma {
    private static final c4 zza;
    private int zze;
    private String zzf = BuildConfig.FLAVOR;
    private String zzg = BuildConfig.FLAVOR;

    static {
        c4 c4Var = new c4();
        zza = c4Var;
        f9.s(c4.class, c4Var);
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
            return new c4();
        }
        t3 t3Var = null;
        if (i2 == 4) {
            return new b4(t3Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    private c4() {
    }
}
