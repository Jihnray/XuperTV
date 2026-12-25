package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
abstract class x3 extends a3 {
    private boolean b;

    protected void l() {
    }

    final boolean m() {
        return this.b;
    }

    protected abstract boolean n();

    public final void j() {
        if (this.b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        if (n()) {
            return;
        }
        this.a.g();
        this.b = true;
    }

    public final void k() {
        if (this.b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        l();
        this.a.g();
        this.b = true;
    }

    x3(q4 q4Var) {
        super(q4Var);
        this.a.i();
    }

    protected final void i() {
        if (m()) {
        } else {
            throw new IllegalStateException("Not initialized");
        }
    }
}
