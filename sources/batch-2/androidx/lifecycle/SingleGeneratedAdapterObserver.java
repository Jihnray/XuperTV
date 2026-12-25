package androidx.lifecycle;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class SingleGeneratedAdapterObserver implements g {
    private final c a;

    public SingleGeneratedAdapterObserver(c cVar) {
        kotlin.jvm.internal.k.f(cVar, "generatedAdapter");
        this.a = cVar;
    }

    public void onStateChanged(i iVar, d.a aVar) {
        kotlin.jvm.internal.k.f(iVar, "source");
        kotlin.jvm.internal.k.f(aVar, "event");
        this.a.a(iVar, aVar, false, null);
        this.a.a(iVar, aVar, true, null);
    }
}
