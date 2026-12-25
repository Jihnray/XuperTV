package com.google.android.gms.internal.measurement;

import com.bytedance.boost_multidex.BuildConfig;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class q4 extends f9 implements ma {
    private static final q4 zza;
    private int zze;
    private String zzf = BuildConfig.FLAVOR;
    private long zzg;

    static /* synthetic */ void B(q4 q4Var, long j) {
        q4Var.zze |= 2;
        q4Var.zzg = j;
    }

    static {
        q4 q4Var = new q4();
        zza = q4Var;
        f9.s(q4.class, q4Var);
    }

    public static p4 y() {
        return (p4) zza.t();
    }

    @Override // com.google.android.gms.internal.measurement.f9
    protected final Object w(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return f9.q(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new q4();
        }
        f4 f4Var = null;
        if (i2 == 4) {
            return new p4(f4Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    private q4() {
    }

    static /* synthetic */ void A(q4 q4Var, String str) {
        str.getClass();
        q4Var.zze |= 1;
        q4Var.zzf = str;
    }
}
