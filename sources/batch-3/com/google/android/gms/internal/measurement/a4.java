package com.google.android.gms.internal.measurement;

import com.bytedance.boost_multidex.BuildConfig;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a4 extends f9 implements ma {
    private static final a4 zza;
    private int zze;
    private long zzf;
    private int zzh;
    private boolean zzm;
    private String zzg = BuildConfig.FLAVOR;
    private l9 zzi = f9.n();
    private l9 zzj = f9.n();
    private l9 zzk = f9.n();
    private String zzl = BuildConfig.FLAVOR;
    private l9 zzn = f9.n();
    private l9 zzo = f9.n();
    private String zzp = BuildConfig.FLAVOR;

    public static a4 F() {
        return zza;
    }

    public final long A() {
        return this.zzf;
    }

    public final String G() {
        return this.zzg;
    }

    public final String H() {
        return this.zzp;
    }

    public final List I() {
        return this.zzk;
    }

    public final List J() {
        return this.zzo;
    }

    public final List K() {
        return this.zzn;
    }

    public final List L() {
        return this.zzi;
    }

    public final boolean O() {
        return this.zzm;
    }

    public final boolean Q() {
        return (this.zze & 2) != 0;
    }

    public final boolean R() {
        return (this.zze & 1) != 0;
    }

    static {
        a4 a4Var = new a4();
        zza = a4Var;
        f9.s(a4.class, a4Var);
    }

    public static z3 C() {
        return (z3) zza.t();
    }

    public final y3 B(int i) {
        return (y3) this.zzj.get(i);
    }

    @Override // com.google.android.gms.internal.measurement.f9
    protected final Object w(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return f9.q(zza, "\u0001\u000b\u0000\u0001\u0001\u000b\u000b\u0000\u0005\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003င\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007ဈ\u0003\bဇ\u0004\t\u001b\n\u001b\u000bဈ\u0005", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", e4.class, "zzj", y3.class, "zzk", c3.class, "zzl", "zzm", "zzn", p5.class, "zzo", w3.class, "zzp"});
        }
        if (i2 == 3) {
            return new a4();
        }
        t3 t3Var = null;
        if (i2 == 4) {
            return new z3(t3Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final int y() {
        return this.zzn.size();
    }

    public final int z() {
        return this.zzj.size();
    }

    private a4() {
    }

    static /* synthetic */ void M(a4 a4Var, int i, y3 y3Var) {
        y3Var.getClass();
        l9 l9Var = a4Var.zzj;
        if (!l9Var.d()) {
            a4Var.zzj = f9.o(l9Var);
        }
        a4Var.zzj.set(i, y3Var);
    }
}
