package androidx.fragment.app;

import android.os.Bundle;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class g0 implements i0.c, androidx.lifecycle.w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Fragment f1561a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.lifecycle.v f1562b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private androidx.lifecycle.j f1563c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private i0.b f1564d = null;

    void a(androidx.lifecycle.d.a aVar) {
        this.f1563c.h(aVar);
    }

    void b() {
        if (this.f1563c == null) {
            this.f1563c = new androidx.lifecycle.j(this);
            this.f1564d = i0.b.a(this);
        }
    }

    boolean c() {
        return this.f1563c != null;
    }

    void d(Bundle bundle) {
        this.f1564d.d(bundle);
    }

    void e(Bundle bundle) {
        this.f1564d.e(bundle);
    }

    void f(androidx.lifecycle.d.b bVar) {
        this.f1563c.n(bVar);
    }

    g0(Fragment fragment, androidx.lifecycle.v vVar) {
        this.f1561a = fragment;
        this.f1562b = vVar;
    }

    @Override // i0.c
    public androidx.savedstate.a G3() {
        b();
        return this.f1564d.b();
    }

    @Override // androidx.lifecycle.w
    public androidx.lifecycle.v c3() {
        b();
        return this.f1562b;
    }

    @Override // androidx.lifecycle.i
    public androidx.lifecycle.d q0() {
        b();
        return this.f1563c;
    }
}
