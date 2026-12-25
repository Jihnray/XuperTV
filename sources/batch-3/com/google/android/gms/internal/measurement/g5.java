package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class g5 extends f9 implements ma {
    private static final g5 zza;
    private int zze;
    private int zzf;
    private k9 zzg = f9.l();

    static /* synthetic */ void F(g5 g5Var, int i) {
        g5Var.zze |= 1;
        g5Var.zzf = i;
    }

    public final List D() {
        return this.zzg;
    }

    public final boolean H() {
        return (this.zze & 1) != 0;
    }

    public final int z() {
        return this.zzf;
    }

    static {
        g5 g5Var = new g5();
        zza = g5Var;
        f9.s(g5.class, g5Var);
    }

    public static f5 B() {
        return (f5) zza.t();
    }

    static /* synthetic */ void G(g5 g5Var, Iterable iterable) {
        k9 k9Var = g5Var.zzg;
        if (!k9Var.d()) {
            g5Var.zzg = f9.m(k9Var);
        }
        n7.h(iterable, g5Var.zzg);
    }

    public final long A(int i) {
        return this.zzg.b(i);
    }

    @Override // com.google.android.gms.internal.measurement.f9
    protected final Object w(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return f9.q(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001င\u0000\u0002\u0014", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new g5();
        }
        f4 f4Var = null;
        if (i2 == 4) {
            return new f5(f4Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final int y() {
        return this.zzg.size();
    }

    private g5() {
    }
}
