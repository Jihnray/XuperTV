package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class m4 extends f9 implements ma {
    private static final m4 zza;
    private int zze;
    private int zzf;
    private long zzg;

    static /* synthetic */ void C(m4 m4Var, int i) {
        m4Var.zze |= 1;
        m4Var.zzf = i;
    }

    static /* synthetic */ void D(m4 m4Var, long j) {
        m4Var.zze |= 2;
        m4Var.zzg = j;
    }

    public final boolean F() {
        return (this.zze & 2) != 0;
    }

    public final boolean G() {
        return (this.zze & 1) != 0;
    }

    public final int y() {
        return this.zzf;
    }

    public final long z() {
        return this.zzg;
    }

    static {
        m4 m4Var = new m4();
        zza = m4Var;
        f9.s(m4.class, m4Var);
    }

    public static l4 A() {
        return (l4) zza.t();
    }

    @Override // com.google.android.gms.internal.measurement.f9
    protected final Object w(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return f9.q(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ဂ\u0001", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new m4();
        }
        f4 f4Var = null;
        if (i2 == 4) {
            return new l4(f4Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    private m4() {
    }
}
