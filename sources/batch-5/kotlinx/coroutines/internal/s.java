package kotlinx.coroutines.internal;

import ne.g0;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class s {
    public abstract c<?> a();

    public abstract Object c(Object obj);

    public String toString() {
        return g0.a(this) + '@' + g0.b(this);
    }

    public final boolean b(s sVar) {
        c<?> cVarA;
        c<?> cVarA2 = a();
        if (cVarA2 == null || (cVarA = sVar.a()) == null || cVarA2.f() >= cVarA.f()) {
            return false;
        }
        return true;
    }
}
