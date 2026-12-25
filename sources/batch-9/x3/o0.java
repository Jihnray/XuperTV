package x3;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class o0 extends q0 {
    private final Callable f;

    /* synthetic */ o0(Callable callable, n0 n0Var) {
        super();
        this.f = callable;
    }

    @Override // x3.q0
    final String a() {
        try {
            return (String) this.f.call();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
