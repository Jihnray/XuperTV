package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class k3 {
    private final int a;
    private final boolean b;
    private final boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ m3 f80d;

    k3(m3 m3Var, int i, boolean z, boolean z2) {
        this.f80d = m3Var;
        this.a = i;
        this.b = z;
        this.c = z2;
    }

    public final void a(String str) {
        this.f80d.F(this.a, this.b, this.c, str, null, null, null);
    }

    public final void b(String str, Object obj) {
        this.f80d.F(this.a, this.b, this.c, str, obj, null, null);
    }

    public final void c(String str, Object obj, Object obj2) {
        this.f80d.F(this.a, this.b, this.c, str, obj, obj2, null);
    }

    public final void d(String str, Object obj, Object obj2, Object obj3) {
        this.f80d.F(this.a, this.b, this.c, str, obj, obj2, obj3);
    }
}
