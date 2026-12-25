package yd;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public abstract class c extends a {
    private final wd.g b;
    private transient wd.d<Object> c;

    public c(wd.d<Object> dVar, wd.g gVar) {
        super(dVar);
        this.b = gVar;
    }

    public wd.g getContext() {
        wd.g gVar = this.b;
        kotlin.jvm.internal.k.c(gVar);
        return gVar;
    }

    @Override // yd.a
    protected void j() {
        wd.d<Object> dVar = this.c;
        if (dVar != null && dVar != this) {
            wd.g.b bVarA = getContext().a(wd.e.c0);
            kotlin.jvm.internal.k.c(bVarA);
            ((wd.e) bVarA).d(dVar);
        }
        this.c = b.a;
    }

    public final wd.d<Object> k() {
        wd.d dVarQ = this.c;
        if (dVarQ == null) {
            wd.e eVar = (wd.e) getContext().a(wd.e.c0);
            if (eVar == null || (dVarQ = eVar.q(this)) == null) {
                dVarQ = this;
            }
            this.c = dVarQ;
        }
        return dVarQ;
    }

    public c(wd.d<Object> dVar) {
        this(dVar, dVar != null ? dVar.getContext() : null);
    }
}
