package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
abstract class k5 extends j5 {
    private boolean b;

    protected void i() {
    }

    protected abstract boolean j();

    final boolean n() {
        return this.b;
    }

    public final void l() {
        if (this.b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        if (j()) {
            return;
        }
        this.a.g();
        this.b = true;
    }

    public final void m() {
        if (this.b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        i();
        this.a.g();
        this.b = true;
    }

    k5(q4 q4Var) {
        super(q4Var);
        this.a.i();
    }

    protected final void k() {
        if (n()) {
        } else {
            throw new IllegalStateException("Not initialized");
        }
    }
}
