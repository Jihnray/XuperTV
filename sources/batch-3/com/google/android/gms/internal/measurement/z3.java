package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class z3 extends c9 implements ma {
    private z3() {
        super(a4.zza);
    }

    /* synthetic */ z3(t3 t3Var) {
        super(a4.zza);
    }

    public final int q() {
        return ((a4) this.b).z();
    }

    public final y3 s(int i) {
        return ((a4) this.b).B(i);
    }

    public final z3 t() {
        if (this.c) {
            p();
            this.c = false;
        }
        ((a4) this.b).zzk = f9.n();
        return this;
    }

    public final z3 u(int i, x3 x3Var) {
        if (this.c) {
            p();
            this.c = false;
        }
        a4.M((a4) this.b, i, (y3) x3Var.n());
        return this;
    }

    public final String v() {
        return ((a4) this.b).H();
    }

    public final List y() {
        return Collections.unmodifiableList(((a4) this.b).I());
    }

    public final List z() {
        return Collections.unmodifiableList(((a4) this.b).J());
    }
}
