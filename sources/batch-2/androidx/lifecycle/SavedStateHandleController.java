package androidx.lifecycle;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class SavedStateHandleController implements g {
    private boolean a;

    public final void d(androidx.savedstate.a aVar, d dVar) {
        kotlin.jvm.internal.k.f(aVar, "registry");
        kotlin.jvm.internal.k.f(dVar, "lifecycle");
        if (!(!this.a)) {
            throw new IllegalStateException("Already attached to lifecycleOwner".toString());
        }
        this.a = true;
        dVar.a(this);
        throw null;
    }

    public final boolean e() {
        return this.a;
    }

    public void onStateChanged(i iVar, d.a aVar) {
        kotlin.jvm.internal.k.f(iVar, "source");
        kotlin.jvm.internal.k.f(aVar, "event");
        if (aVar == d.a.ON_DESTROY) {
            this.a = false;
            iVar.q0().c(this);
        }
    }
}
