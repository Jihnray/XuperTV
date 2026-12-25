package yd;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class i extends a {
    public wd.g getContext() {
        return wd.h.a;
    }

    public i(wd.d<Object> dVar) {
        boolean z;
        super(dVar);
        if (dVar != null) {
            if (dVar.getContext() == wd.h.a) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                throw new IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext".toString());
            }
        }
    }
}
