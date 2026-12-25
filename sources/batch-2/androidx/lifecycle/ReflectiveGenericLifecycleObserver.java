package androidx.lifecycle;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
@Deprecated
class ReflectiveGenericLifecycleObserver implements g {
    private final Object a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a.C0001a f13b;

    public void onStateChanged(i iVar, d.a aVar) {
        this.f13b.a(iVar, aVar, this.a);
    }

    ReflectiveGenericLifecycleObserver(Object obj) {
        this.a = obj;
        this.f13b = a.f18c.c(obj.getClass());
    }
}
