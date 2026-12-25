package com.google.android.gms.measurement.internal;

import java.util.Map;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class p3 implements Runnable {
    private final o3 a;
    private final int b;
    private final Throwable c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f133d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f134e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map f135f;

    @Override // java.lang.Runnable
    public final void run() {
        this.a.a(this.f134e, this.b, this.c, this.f133d, this.f135f);
    }

    /* synthetic */ p3(String str, o3 o3Var, int i, Throwable th, byte[] bArr, Map map, r4.h hVar) {
        a4.n.i(o3Var);
        this.a = o3Var;
        this.b = i;
        this.c = th;
        this.f133d = bArr;
        this.f134e = str;
        this.f135f = map;
    }
}
