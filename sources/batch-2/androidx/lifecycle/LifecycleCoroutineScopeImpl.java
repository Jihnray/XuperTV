package androidx.lifecycle;

import ne.g1;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class LifecycleCoroutineScopeImpl extends e implements g {
    private final d a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final wd.g f8b;

    public d d() {
        return this.a;
    }

    @Override // ne.c0
    public wd.g h() {
        return this.f8b;
    }

    public void onStateChanged(i iVar, d.a aVar) {
        kotlin.jvm.internal.k.f(iVar, "source");
        kotlin.jvm.internal.k.f(aVar, "event");
        if (d().b().compareTo(d.b.DESTROYED) <= 0) {
            d().c(this);
            g1.b(h(), null, 1, null);
        }
    }
}
