package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class g6 implements Runnable {
    final /* synthetic */ AtomicReference a;
    final /* synthetic */ p6 b;

    g6(p6 p6Var, AtomicReference atomicReference) {
        this.b = p6Var;
        this.a = atomicReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.a) {
            try {
                this.a.set(Integer.valueOf(((j5) this.b).a.z().o(((j5) this.b).a.B().s(), c3.O)));
                this.a.notify();
            } catch (Throwable th) {
                this.a.notify();
                throw th;
            }
        }
    }
}
