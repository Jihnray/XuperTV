package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class n4 extends c9 implements ma {
    private n4() {
        super(o4.zza);
    }

    /* synthetic */ n4(f4 f4Var) {
        super(o4.zza);
    }

    public final n4 A(int i) {
        if (this.c) {
            p();
            this.c = false;
        }
        o4.M((o4) this.b, i);
        return this;
    }

    public final n4 B(String str) {
        if (this.c) {
            p();
            this.c = false;
        }
        o4.N((o4) this.b, str);
        return this;
    }

    public final n4 C(int i, r4 r4Var) {
        if (this.c) {
            p();
            this.c = false;
        }
        o4.I((o4) this.b, i, (s4) r4Var.n());
        return this;
    }

    public final n4 D(int i, s4 s4Var) {
        if (this.c) {
            p();
            this.c = false;
        }
        o4.I((o4) this.b, i, s4Var);
        return this;
    }

    public final n4 F(long j) {
        if (this.c) {
            p();
            this.c = false;
        }
        o4.Q((o4) this.b, j);
        return this;
    }

    public final n4 G(long j) {
        if (this.c) {
            p();
            this.c = false;
        }
        o4.O((o4) this.b, j);
        return this;
    }

    public final s4 H(int i) {
        return ((o4) this.b).F(i);
    }

    public final String I() {
        return ((o4) this.b).G();
    }

    public final List J() {
        return Collections.unmodifiableList(((o4) this.b).H());
    }

    public final boolean K() {
        return ((o4) this.b).T();
    }

    public final int q() {
        return ((o4) this.b).z();
    }

    public final long s() {
        return ((o4) this.b).A();
    }

    public final long t() {
        return ((o4) this.b).B();
    }

    public final n4 u(Iterable iterable) {
        if (this.c) {
            p();
            this.c = false;
        }
        o4.K((o4) this.b, iterable);
        return this;
    }

    public final n4 v(r4 r4Var) {
        if (this.c) {
            p();
            this.c = false;
        }
        o4.J((o4) this.b, (s4) r4Var.n());
        return this;
    }

    public final n4 y(s4 s4Var) {
        if (this.c) {
            p();
            this.c = false;
        }
        o4.J((o4) this.b, s4Var);
        return this;
    }

    public final n4 z() {
        if (this.c) {
            p();
            this.c = false;
        }
        ((o4) this.b).zzf = f9.n();
        return this;
    }
}
