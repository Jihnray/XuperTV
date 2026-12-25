package ne;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class a<T> extends j1 implements wd.d<T>, c0 {
    private final wd.g b;

    public final void f(Object obj) {
        Object objX = X(v.d(obj, null, 1, null));
        if (objX == k1.b) {
            return;
        }
        w0(objX);
    }

    protected void x0(Throwable th, boolean z) {
    }

    protected void y0(T t) {
    }

    @Override // ne.j1
    public final void R(Throwable th) {
        b0.a(this.b, th);
    }

    @Override // ne.j1
    public String b0() {
        String strB = x.b(this.b);
        if (strB == null) {
            return super.b0();
        }
        return '\"' + strB + "\":" + super.b0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ne.j1
    protected final void g0(Object obj) {
        if (!(obj instanceof r)) {
            y0(obj);
        } else {
            r rVar = (r) obj;
            x0(rVar.a, rVar.a());
        }
    }

    public final wd.g getContext() {
        return this.b;
    }

    public wd.g h() {
        return this.b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ne.j1
    public String y() {
        return g0.a(this) + " was cancelled";
    }

    public a(wd.g gVar, boolean z, boolean z2) {
        super(z2);
        if (z) {
            S((d1) gVar.a(d1.b0));
        }
        this.b = gVar.w(this);
    }

    @Override // ne.j1, ne.d1
    public boolean b() {
        return super.b();
    }

    protected void w0(Object obj) {
        p(obj);
    }

    public final <R> void z0(e0 e0Var, R r, ee.p<? super R, ? super wd.d<? super T>, ? extends Object> pVar) {
        e0Var.e(pVar, r, this);
    }
}
