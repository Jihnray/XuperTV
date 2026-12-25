package com.google.android.gms.internal.measurement;

import com.bytedance.boost_multidex.BuildConfig;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e3 extends f9 implements ma {
    private static final e3 zza;
    private int zze;
    private int zzf;
    private String zzg = BuildConfig.FLAVOR;
    private l9 zzh = f9.n();
    private boolean zzi;
    private l3 zzj;
    private boolean zzk;
    private boolean zzl;
    private boolean zzm;

    static /* synthetic */ void H(e3 e3Var, String str) {
        e3Var.zze |= 2;
        e3Var.zzg = str;
    }

    public final String F() {
        return this.zzg;
    }

    public final List G() {
        return this.zzh;
    }

    public final boolean J() {
        return this.zzk;
    }

    public final boolean K() {
        return this.zzl;
    }

    public final boolean L() {
        return this.zzm;
    }

    public final boolean M() {
        return (this.zze & 8) != 0;
    }

    public final boolean N() {
        return (this.zze & 1) != 0;
    }

    public final boolean O() {
        return (this.zze & 64) != 0;
    }

    public final int z() {
        return this.zzf;
    }

    static {
        e3 e3Var = new e3();
        zza = e3Var;
        f9.s(e3.class, e3Var);
    }

    public static d3 A() {
        return (d3) zza.t();
    }

    public final g3 C(int i) {
        return (g3) this.zzh.get(i);
    }

    public final l3 D() {
        l3 l3Var = this.zzj;
        return l3Var == null ? l3.z() : l3Var;
    }

    @Override // com.google.android.gms.internal.measurement.f9
    protected final Object w(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return f9.q(zza, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0001\u0000\u0001င\u0000\u0002ဈ\u0001\u0003\u001b\u0004ဇ\u0002\u0005ဉ\u0003\u0006ဇ\u0004\u0007ဇ\u0005\bဇ\u0006", new Object[]{"zze", "zzf", "zzg", "zzh", g3.class, "zzi", "zzj", "zzk", "zzl", "zzm"});
        }
        if (i2 == 3) {
            return new e3();
        }
        a3 a3Var = null;
        if (i2 == 4) {
            return new d3(a3Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final int y() {
        return this.zzh.size();
    }

    private e3() {
    }

    static /* synthetic */ void I(e3 e3Var, int i, g3 g3Var) {
        g3Var.getClass();
        l9 l9Var = e3Var.zzh;
        if (!l9Var.d()) {
            e3Var.zzh = f9.o(l9Var);
        }
        e3Var.zzh.set(i, g3Var);
    }
}
