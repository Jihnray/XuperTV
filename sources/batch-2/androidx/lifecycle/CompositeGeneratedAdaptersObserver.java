package androidx.lifecycle;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class CompositeGeneratedAdaptersObserver implements g {
    private final c[] a;

    public CompositeGeneratedAdaptersObserver(c[] cVarArr) {
        kotlin.jvm.internal.k.f(cVarArr, "generatedAdapters");
        this.a = cVarArr;
    }

    public void onStateChanged(i iVar, d.a aVar) {
        kotlin.jvm.internal.k.f(iVar, "source");
        kotlin.jvm.internal.k.f(aVar, "event");
        m mVar = new m();
        for (c cVar : this.a) {
            cVar.a(iVar, aVar, false, mVar);
        }
        for (c cVar2 : this.a) {
            cVar2.a(iVar, aVar, true, mVar);
        }
    }
}
