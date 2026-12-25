package com.google.android.gms.internal.measurement;

import com.bytedance.boost_multidex.BuildConfig;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class w3 extends f9 implements ma {
    private static final w3 zza;
    private int zze;
    private String zzf = BuildConfig.FLAVOR;
    private l9 zzg = f9.n();
    private boolean zzh;

    public final String z() {
        return this.zzf;
    }

    static {
        w3 w3Var = new w3();
        zza = w3Var;
        f9.s(w3.class, w3Var);
    }

    @Override // com.google.android.gms.internal.measurement.f9
    protected final Object w(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return f9.q(zza, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b\u0003ဇ\u0001", new Object[]{"zze", "zzf", "zzg", c4.class, "zzh"});
        }
        if (i2 == 3) {
            return new w3();
        }
        t3 t3Var = null;
        if (i2 == 4) {
            return new u3(t3Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    private w3() {
    }
}
