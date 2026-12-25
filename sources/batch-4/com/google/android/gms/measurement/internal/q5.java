package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class q5 implements Runnable {
    public final /* synthetic */ p6 a;
    public final /* synthetic */ Bundle b;

    public /* synthetic */ q5(p6 p6Var, Bundle bundle) {
        this.a = p6Var;
        this.b = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.q(this.b);
    }
}
