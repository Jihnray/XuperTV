package ne;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final /* synthetic */ class h1 {
    public static final void a(wd.g gVar, CancellationException cancellationException) {
        d1 d1Var = (d1) gVar.a(d1.b0);
        if (d1Var != null) {
            d1Var.Z(cancellationException);
        }
    }

    public static /* synthetic */ void b(wd.g gVar, CancellationException cancellationException, int i, Object obj) {
        if ((i & 1) != 0) {
            cancellationException = null;
        }
        g1.a(gVar, cancellationException);
    }
}
