package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class c3 extends f9 implements ma {
    private static final c3 zza;
    private int zze;
    private int zzf;
    private l9 zzg = f9.n();
    private l9 zzh = f9.n();
    private boolean zzi;
    private boolean zzj;

    public final List F() {
        return this.zzh;
    }

    public final List G() {
        return this.zzg;
    }

    public final boolean J() {
        return (this.zze & 1) != 0;
    }

    public final int y() {
        return this.zzf;
    }

    static {
        c3 c3Var = new c3();
        zza = c3Var;
        f9.s(c3.class, c3Var);
    }

    public final int A() {
        return this.zzg.size();
    }

    public final e3 C(int i) {
        return (e3) this.zzh.get(i);
    }

    public final n3 D(int i) {
        return (n3) this.zzg.get(i);
    }

    @Override // com.google.android.gms.internal.measurement.f9
    protected final Object w(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return f9.q(zza, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0002\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဇ\u0001\u0005ဇ\u0002", new Object[]{"zze", "zzf", "zzg", n3.class, "zzh", e3.class, "zzi", "zzj"});
        }
        if (i2 == 3) {
            return new c3();
        }
        a3 a3Var = null;
        if (i2 == 4) {
            return new b3(a3Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final int z() {
        return this.zzh.size();
    }

    private c3() {
    }

    static /* synthetic */ void H(c3 c3Var, int i, n3 n3Var) {
        n3Var.getClass();
        l9 l9Var = c3Var.zzg;
        if (!l9Var.d()) {
            c3Var.zzg = f9.o(l9Var);
        }
        c3Var.zzg.set(i, n3Var);
    }

    static /* synthetic */ void I(c3 c3Var, int i, e3 e3Var) {
        e3Var.getClass();
        l9 l9Var = c3Var.zzh;
        if (!l9Var.d()) {
            c3Var.zzh = f9.o(l9Var);
        }
        c3Var.zzh.set(i, e3Var);
    }
}
