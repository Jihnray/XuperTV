package com.google.android.gms.measurement.internal;

import android.content.ComponentName;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class w7 implements Runnable {
    final /* synthetic */ ComponentName a;
    final /* synthetic */ a8 b;

    w7(a8 a8Var, ComponentName componentName) {
        this.b = a8Var;
        this.a = componentName;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b8.M(this.b.c, this.a);
    }
}
