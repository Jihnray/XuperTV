package androidx.lifecycle;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class SavedStateHandleAttacher implements g {
    public void onStateChanged(i iVar, d.a aVar) {
        kotlin.jvm.internal.k.f(iVar, "source");
        kotlin.jvm.internal.k.f(aVar, "event");
        if (aVar == d.a.ON_CREATE) {
            iVar.q0().c(this);
            throw null;
        }
        throw new IllegalStateException(("Next event must be ON_CREATE, it was " + aVar).toString());
    }
}
