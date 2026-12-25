package com.google.android.gms.internal.measurement;

import com.bytedance.boost_multidex.BuildConfig;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class s4 extends f9 implements ma {
    private static final s4 zza;
    private int zze;
    private long zzh;
    private float zzi;
    private double zzj;
    private String zzf = BuildConfig.FLAVOR;
    private String zzg = BuildConfig.FLAVOR;
    private l9 zzk = f9.n();

    static /* synthetic */ void K(s4 s4Var) {
        s4Var.zze &= -3;
        s4Var.zzg = zza.zzg;
    }

    static /* synthetic */ void L(s4 s4Var, long j) {
        s4Var.zze |= 4;
        s4Var.zzh = j;
    }

    static /* synthetic */ void M(s4 s4Var) {
        s4Var.zze &= -5;
        s4Var.zzh = 0L;
    }

    static /* synthetic */ void N(s4 s4Var, double d) {
        s4Var.zze |= 16;
        s4Var.zzj = d;
    }

    static /* synthetic */ void O(s4 s4Var) {
        s4Var.zze &= -17;
        s4Var.zzj = 0.0d;
    }

    public final long B() {
        return this.zzh;
    }

    public final String F() {
        return this.zzf;
    }

    public final String G() {
        return this.zzg;
    }

    public final List H() {
        return this.zzk;
    }

    public final boolean T() {
        return (this.zze & 16) != 0;
    }

    public final boolean U() {
        return (this.zze & 8) != 0;
    }

    public final boolean V() {
        return (this.zze & 4) != 0;
    }

    public final boolean W() {
        return (this.zze & 1) != 0;
    }

    public final boolean X() {
        return (this.zze & 2) != 0;
    }

    public final double y() {
        return this.zzj;
    }

    public final float z() {
        return this.zzi;
    }

    static {
        s4 s4Var = new s4();
        zza = s4Var;
        f9.s(s4.class, s4Var);
    }

    public static r4 C() {
        return (r4) zza.t();
    }

    private final void Y() {
        l9 l9Var = this.zzk;
        if (l9Var.d()) {
            return;
        }
        this.zzk = f9.o(l9Var);
    }

    public final int A() {
        return this.zzk.size();
    }

    @Override // com.google.android.gms.internal.measurement.f9
    protected final Object w(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return f9.q(zza, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဂ\u0002\u0004ခ\u0003\u0005က\u0004\u0006\u001b", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", s4.class});
        }
        if (i2 == 3) {
            return new s4();
        }
        f4 f4Var = null;
        if (i2 == 4) {
            return new r4(f4Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    private s4() {
    }

    static /* synthetic */ void I(s4 s4Var, String str) {
        str.getClass();
        s4Var.zze |= 1;
        s4Var.zzf = str;
    }

    static /* synthetic */ void J(s4 s4Var, String str) {
        str.getClass();
        s4Var.zze |= 2;
        s4Var.zzg = str;
    }

    static /* synthetic */ void Q(s4 s4Var, s4 s4Var2) {
        s4Var2.getClass();
        s4Var.Y();
        s4Var.zzk.add(s4Var2);
    }

    static /* synthetic */ void R(s4 s4Var, Iterable iterable) {
        s4Var.Y();
        n7.h(iterable, s4Var.zzk);
    }
}
