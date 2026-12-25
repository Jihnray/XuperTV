package com.google.android.gms.internal.measurement;

import com.bytedance.boost_multidex.BuildConfig;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class s3 extends f9 implements ma {
    private static final s3 zza;
    private int zze;
    private int zzf;
    private boolean zzh;
    private String zzg = BuildConfig.FLAVOR;
    private l9 zzi = f9.n();

    public static s3 A() {
        return zza;
    }

    public final String B() {
        return this.zzg;
    }

    public final List C() {
        return this.zzi;
    }

    public final boolean D() {
        return this.zzh;
    }

    public final boolean F() {
        return (this.zze & 4) != 0;
    }

    public final boolean G() {
        return (this.zze & 2) != 0;
    }

    public final boolean H() {
        return (this.zze & 1) != 0;
    }

    public final int I() {
        int iA = r3.a(this.zzf);
        if (iA == 0) {
            return 1;
        }
        return iA;
    }

    static {
        s3 s3Var = new s3();
        zza = s3Var;
        f9.s(s3.class, s3Var);
    }

    @Override // com.google.android.gms.internal.measurement.f9
    protected final Object w(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return f9.q(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001ဌ\u0000\u0002ဈ\u0001\u0003ဇ\u0002\u0004\u001a", new Object[]{"zze", "zzf", q3.a, "zzg", "zzh", "zzi"});
        }
        if (i2 == 3) {
            return new s3();
        }
        a3 a3Var = null;
        if (i2 == 4) {
            return new o3(a3Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final int y() {
        return this.zzi.size();
    }

    private s3() {
    }
}
