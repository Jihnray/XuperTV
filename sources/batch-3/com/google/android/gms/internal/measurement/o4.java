package com.google.android.gms.internal.measurement;

import com.bytedance.boost_multidex.BuildConfig;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class o4 extends f9 implements ma {
    private static final o4 zza;
    private int zze;
    private l9 zzf = f9.n();
    private String zzg = BuildConfig.FLAVOR;
    private long zzh;
    private long zzi;
    private int zzj;

    static /* synthetic */ void O(o4 o4Var, long j) {
        o4Var.zze |= 2;
        o4Var.zzh = j;
    }

    static /* synthetic */ void Q(o4 o4Var, long j) {
        o4Var.zze |= 4;
        o4Var.zzi = j;
    }

    public final long A() {
        return this.zzi;
    }

    public final long B() {
        return this.zzh;
    }

    public final String G() {
        return this.zzg;
    }

    public final List H() {
        return this.zzf;
    }

    public final boolean R() {
        return (this.zze & 8) != 0;
    }

    public final boolean S() {
        return (this.zze & 4) != 0;
    }

    public final boolean T() {
        return (this.zze & 2) != 0;
    }

    public final int y() {
        return this.zzj;
    }

    static {
        o4 o4Var = new o4();
        zza = o4Var;
        f9.s(o4.class, o4Var);
    }

    public static n4 C() {
        return (n4) zza.t();
    }

    private final void U() {
        l9 l9Var = this.zzf;
        if (l9Var.d()) {
            return;
        }
        this.zzf = f9.o(l9Var);
    }

    public final s4 F(int i) {
        return (s4) this.zzf.get(i);
    }

    @Override // com.google.android.gms.internal.measurement.f9
    protected final Object w(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return f9.q(zza, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဂ\u0001\u0004ဂ\u0002\u0005င\u0003", new Object[]{"zze", "zzf", s4.class, "zzg", "zzh", "zzi", "zzj"});
        }
        if (i2 == 3) {
            return new o4();
        }
        f4 f4Var = null;
        if (i2 == 4) {
            return new n4(f4Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final int z() {
        return this.zzf.size();
    }

    private o4() {
    }

    static /* synthetic */ void I(o4 o4Var, int i, s4 s4Var) {
        s4Var.getClass();
        o4Var.U();
        o4Var.zzf.set(i, s4Var);
    }

    static /* synthetic */ void J(o4 o4Var, s4 s4Var) {
        s4Var.getClass();
        o4Var.U();
        o4Var.zzf.add(s4Var);
    }

    static /* synthetic */ void K(o4 o4Var, Iterable iterable) {
        o4Var.U();
        n7.h(iterable, o4Var.zzf);
    }

    static /* synthetic */ void M(o4 o4Var, int i) {
        o4Var.U();
        o4Var.zzf.remove(i);
    }

    static /* synthetic */ void N(o4 o4Var, String str) {
        str.getClass();
        o4Var.zze |= 1;
        o4Var.zzg = str;
    }
}
