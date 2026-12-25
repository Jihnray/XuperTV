package ne;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public interface d1 extends wd.g.b {
    public static final b b0 = b.a;

    public static final class a {
        public static /* synthetic */ void a(d1 d1Var, CancellationException cancellationException, int i8, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
            }
            if ((i8 & 1) != 0) {
                cancellationException = null;
            }
            d1Var.Z(cancellationException);
        }

        public static /* synthetic */ p0 d(d1 d1Var, boolean z, boolean z2, ee.l lVar, int i8, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: invokeOnCompletion");
            }
            if ((i8 & 1) != 0) {
                z = false;
            }
            if ((i8 & 2) != 0) {
                z2 = true;
            }
            return d1Var.O(z, z2, lVar);
        }

        public static <R> R b(d1 d1Var, R r, ee.p<? super R, ? super wd.g.b, ? extends R> pVar) {
            return (R) wd.g.b.a.a(d1Var, r, pVar);
        }

        public static <E extends wd.g.b> E c(d1 d1Var, wd.g.c<E> cVar) {
            return (E) wd.g.b.a.b(d1Var, cVar);
        }

        public static wd.g e(d1 d1Var, wd.g.c<?> cVar) {
            return wd.g.b.a.c(d1Var, cVar);
        }

        public static wd.g f(d1 d1Var, wd.g gVar) {
            return wd.g.b.a.d(d1Var, gVar);
        }
    }

    public static final class b implements wd.g.c<d1> {
        static final /* synthetic */ b a = new b();

        private b() {
        }
    }

    CancellationException C();

    n E(p pVar);

    p0 O(boolean z, boolean z2, ee.l<? super Throwable, td.t> lVar);

    void Z(CancellationException cancellationException);

    boolean b();

    boolean start();
}
