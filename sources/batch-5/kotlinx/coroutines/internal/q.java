package kotlinx.coroutines.internal;

import java.util.List;
import ne.m1;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class q {
    private static final boolean a = false;

    private static final r a(Throwable th, String str) throws Throwable {
        if (a) {
            return new r(th, str);
        }
        if (th != null) {
            throw th;
        }
        d();
        throw new td.d();
    }

    static /* synthetic */ r b(Throwable th, String str, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            th = null;
        }
        if ((i8 & 2) != 0) {
            str = null;
        }
        return a(th, str);
    }

    public static final Void d() {
        throw new IllegalStateException("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
    }

    public static final boolean c(m1 m1Var) {
        return m1Var.k0() instanceof r;
    }

    public static final m1 e(o oVar, List<? extends o> list) {
        try {
            return oVar.b(list);
        } catch (Throwable th) {
            return a(th, oVar.a());
        }
    }
}
