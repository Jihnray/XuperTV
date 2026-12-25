package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class l5 extends f9 implements ma {
    private static final l5 zza;
    private l9 zze = f9.n();

    public static l5 A() {
        return zza;
    }

    public final List B() {
        return this.zze;
    }

    static {
        l5 l5Var = new l5();
        zza = l5Var;
        f9.s(l5.class, l5Var);
    }

    @Override // com.google.android.gms.internal.measurement.f9
    protected final Object w(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return f9.q(zza, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zze", n5.class});
        }
        if (i2 == 3) {
            return new l5();
        }
        j5 j5Var = null;
        if (i2 == 4) {
            return new k5(j5Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final int y() {
        return this.zze.size();
    }

    private l5() {
    }
}
