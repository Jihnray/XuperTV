package kotlinx.coroutines.internal;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class v<T> extends ne.a<T> implements yd.d {
    public final wd.d<T> c;

    /* JADX WARN: Multi-variable type inference failed */
    public v(wd.g gVar, wd.d<? super T> dVar) {
        super(gVar, true, true);
        this.c = dVar;
    }

    @Override // ne.j1
    protected final boolean U() {
        return true;
    }

    public final yd.d e() {
        wd.d<T> dVar = this.c;
        if (dVar instanceof yd.d) {
            return (yd.d) dVar;
        }
        return null;
    }

    @Override // ne.j1
    protected void p(Object obj) {
        e.c(xd.b.b(this.c), ne.v.a(obj, this.c), null, 2, null);
    }

    @Override // ne.a
    protected void w0(Object obj) {
        wd.d<T> dVar = this.c;
        dVar.f(ne.v.a(obj, dVar));
    }
}
