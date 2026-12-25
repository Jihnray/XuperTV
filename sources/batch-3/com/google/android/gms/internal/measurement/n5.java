package com.google.android.gms.internal.measurement;

import com.bytedance.boost_multidex.BuildConfig;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class n5 extends f9 implements ma {
    private static final n5 zza;
    private int zze;
    private String zzf = BuildConfig.FLAVOR;
    private l9 zzg = f9.n();

    public final List A() {
        return this.zzg;
    }

    public final String z() {
        return this.zzf;
    }

    static {
        n5 n5Var = new n5();
        zza = n5Var;
        f9.s(n5.class, n5Var);
    }

    @Override // com.google.android.gms.internal.measurement.f9
    protected final Object w(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return f9.q(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b", new Object[]{"zze", "zzf", "zzg", u5.class});
        }
        if (i2 == 3) {
            return new n5();
        }
        j5 j5Var = null;
        if (i2 == 4) {
            return new m5(j5Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    private n5() {
    }
}
