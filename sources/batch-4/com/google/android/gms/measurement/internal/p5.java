package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final /* synthetic */ class p5 implements Runnable {
    public final /* synthetic */ p6 a;
    public final /* synthetic */ Bundle b;
    public final /* synthetic */ long c;

    public /* synthetic */ p5(p6 p6Var, Bundle bundle, long j) {
        this.a = p6Var;
        this.b = bundle;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p6 p6Var = this.a;
        Bundle bundle = this.b;
        long j = this.c;
        if (TextUtils.isEmpty(((j5) p6Var).a.B().t())) {
            p6Var.F(bundle, 0, j);
        } else {
            ((j5) p6Var).a.b().x().a("Using developer consent only; google app id found");
        }
    }
}
