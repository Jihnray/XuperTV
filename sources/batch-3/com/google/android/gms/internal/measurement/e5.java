package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class e5 extends f9 implements ma {
    private static final e5 zza;
    private k9 zze = f9.l();
    private k9 zzf = f9.l();
    private l9 zzg = f9.n();
    private l9 zzh = f9.n();

    public static e5 G() {
        return zza;
    }

    public final List I() {
        return this.zzg;
    }

    public final List J() {
        return this.zzf;
    }

    public final List K() {
        return this.zzh;
    }

    public final List L() {
        return this.zze;
    }

    static {
        e5 e5Var = new e5();
        zza = e5Var;
        f9.s(e5.class, e5Var);
    }

    public static d5 D() {
        return (d5) zza.t();
    }

    static /* synthetic */ void M(e5 e5Var, Iterable iterable) {
        k9 k9Var = e5Var.zze;
        if (!k9Var.d()) {
            e5Var.zze = f9.m(k9Var);
        }
        n7.h(iterable, e5Var.zze);
    }

    static /* synthetic */ void O(e5 e5Var, Iterable iterable) {
        k9 k9Var = e5Var.zzf;
        if (!k9Var.d()) {
            e5Var.zzf = f9.m(k9Var);
        }
        n7.h(iterable, e5Var.zzf);
    }

    private final void X() {
        l9 l9Var = this.zzg;
        if (l9Var.d()) {
            return;
        }
        this.zzg = f9.o(l9Var);
    }

    private final void Y() {
        l9 l9Var = this.zzh;
        if (l9Var.d()) {
            return;
        }
        this.zzh = f9.o(l9Var);
    }

    public final int A() {
        return this.zzh.size();
    }

    public final int B() {
        return this.zze.size();
    }

    public final m4 C(int i) {
        return (m4) this.zzg.get(i);
    }

    public final g5 H(int i) {
        return (g5) this.zzh.get(i);
    }

    @Override // com.google.android.gms.internal.measurement.f9
    protected final Object w(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return f9.q(zza, "\u0001\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0004\u0000\u0001\u0015\u0002\u0015\u0003\u001b\u0004\u001b", new Object[]{"zze", "zzf", "zzg", m4.class, "zzh", g5.class});
        }
        if (i2 == 3) {
            return new e5();
        }
        f4 f4Var = null;
        if (i2 == 4) {
            return new d5(f4Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final int y() {
        return this.zzg.size();
    }

    public final int z() {
        return this.zzf.size();
    }

    private e5() {
    }

    static /* synthetic */ void R(e5 e5Var, Iterable iterable) {
        e5Var.X();
        n7.h(iterable, e5Var.zzg);
    }

    static /* synthetic */ void T(e5 e5Var, int i) {
        e5Var.X();
        e5Var.zzg.remove(i);
    }

    static /* synthetic */ void U(e5 e5Var, Iterable iterable) {
        e5Var.Y();
        n7.h(iterable, e5Var.zzh);
    }

    static /* synthetic */ void W(e5 e5Var, int i) {
        e5Var.Y();
        e5Var.zzh.remove(i);
    }
}
