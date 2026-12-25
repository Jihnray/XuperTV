package ne;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class y extends wd.a implements wd.e {
    public static final a b = new a(null);

    public static final class a extends wd.b<wd.e, y> {

        /* JADX INFO: renamed from: ne.y$a$a, reason: collision with other inner class name */
        static final class C0040a extends kotlin.jvm.internal.l implements ee.l<wd.g.b, y> {
            public static final C0040a e = new C0040a();

            C0040a() {
                super(1);
            }

            /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
            public final y invoke(wd.g.b bVar) {
                if (bVar instanceof y) {
                    return (y) bVar;
                }
                return null;
            }
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        private a() {
            super(wd.e.c0, C0040a.e);
        }
    }

    public abstract void h0(wd.g gVar, Runnable runnable);

    public boolean i0(wd.g gVar) {
        return true;
    }

    public y() {
        super(wd.e.c0);
    }

    public final void d(wd.d<?> dVar) {
        ((kotlinx.coroutines.internal.d) dVar).n();
    }

    public final <T> wd.d<T> q(wd.d<? super T> dVar) {
        return new kotlinx.coroutines.internal.d(this, dVar);
    }

    public String toString() {
        return g0.a(this) + '@' + g0.b(this);
    }

    public <E extends wd.g.b> E a(wd.g.c<E> cVar) {
        return (E) wd.e.a.a(this, cVar);
    }

    public y j0(int i8) {
        kotlinx.coroutines.internal.i.a(i8);
        return new kotlinx.coroutines.internal.h(this, i8);
    }

    public wd.g n(wd.g.c<?> cVar) {
        return wd.e.a.b(this, cVar);
    }
}
