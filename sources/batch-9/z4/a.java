package z4;

import java.util.Set;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
abstract class a implements e {
    a() {
    }

    @Override // z4.e
    public <T> T a(Class<T> cls) {
        x5.b<T> bVarB = b(cls);
        if (bVarB == null) {
            return null;
        }
        return bVarB.get();
    }

    @Override // z4.e
    public <T> Set<T> d(Class<T> cls) {
        return c(cls).get();
    }
}
