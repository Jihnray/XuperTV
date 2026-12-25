package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
abstract class w8 extends v8 {
    private boolean c;

    final boolean k() {
        return this.c;
    }

    protected abstract boolean l();

    public final void j() {
        if (this.c) {
            throw new IllegalStateException("Can't initialize twice");
        }
        l();
        this.b.m();
        this.c = true;
    }

    w8(g9 g9Var) {
        super(g9Var);
        this.b.r();
    }

    protected final void i() {
        if (k()) {
        } else {
            throw new IllegalStateException("Not initialized");
        }
    }
}
