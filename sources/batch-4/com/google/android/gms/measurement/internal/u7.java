package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import android.text.TextUtils;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class u7 implements Runnable {
    final /* synthetic */ AtomicReference a;
    final /* synthetic */ String b;
    final /* synthetic */ String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ t9 f184d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ boolean f185e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ b8 f186f;

    u7(b8 b8Var, AtomicReference atomicReference, String str, String str2, String str3, t9 t9Var, boolean z) {
        this.f186f = b8Var;
        this.a = atomicReference;
        this.b = str2;
        this.c = str3;
        this.f184d = t9Var;
        this.f185e = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        synchronized (this.a) {
            try {
                try {
                    b8 b8Var = this.f186f;
                    r4.f fVar = b8Var.f31d;
                    if (fVar == null) {
                        ((j5) b8Var).a.b().r().d("(legacy) Failed to get user properties; not connected to service", null, this.b, this.c);
                        this.a.set(Collections.emptyList());
                        this.a.notify();
                        return;
                    }
                    if (TextUtils.isEmpty(null)) {
                        a4.n.i(this.f184d);
                        this.a.set(fVar.V(this.b, this.c, this.f185e, this.f184d));
                    } else {
                        this.a.set(fVar.o(null, this.b, this.c, this.f185e));
                    }
                    this.f186f.E();
                    atomicReference = this.a;
                    atomicReference.notify();
                } catch (RemoteException e8) {
                    ((j5) this.f186f).a.b().r().d("(legacy) Failed to get user properties; remote exception", null, this.b, e8);
                    this.a.set(Collections.emptyList());
                    atomicReference = this.a;
                }
            } catch (Throwable th) {
                this.a.notify();
                throw th;
            }
        }
    }
}
