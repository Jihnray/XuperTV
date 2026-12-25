package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d3 extends c9 implements ma {
    private d3() {
        super(e3.zza);
    }

    /* synthetic */ d3(a3 a3Var) {
        super(e3.zza);
    }

    public final int q() {
        return ((e3) this.b).y();
    }

    public final d3 s(String str) {
        if (this.c) {
            p();
            this.c = false;
        }
        e3.H((e3) this.b, str);
        return this;
    }

    public final d3 t(int i, g3 g3Var) {
        if (this.c) {
            p();
            this.c = false;
        }
        e3.I((e3) this.b, i, g3Var);
        return this;
    }

    public final g3 u(int i) {
        return ((e3) this.b).C(i);
    }

    public final String v() {
        return ((e3) this.b).F();
    }
}
