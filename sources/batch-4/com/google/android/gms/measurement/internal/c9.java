package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class c9 implements Runnable {
    final /* synthetic */ String a;
    final /* synthetic */ String b = "_err";
    final /* synthetic */ Bundle c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ d9 f47d;

    c9(d9 d9Var, String str, String str2, Bundle bundle) {
        this.f47d = d9Var;
        this.a = str;
        this.c = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f47d.a.k((v) a4.n.i(this.f47d.a.h0().w0(this.a, this.b, this.c, "auto", this.f47d.a.c().currentTimeMillis(), false, true)), this.a);
    }
}
