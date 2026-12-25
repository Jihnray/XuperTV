package ne;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class x {

    static final class a extends kotlin.jvm.internal.l implements ee.p<wd.g, wd.g.b, wd.g> {
        public static final a e = new a();

        a() {
            super(2);
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final wd.g invoke(wd.g gVar, wd.g.b bVar) {
            return bVar instanceof w ? gVar.w(((w) bVar).P()) : gVar.w(bVar);
        }
    }

    static final class b extends kotlin.jvm.internal.l implements ee.p<wd.g, wd.g.b, wd.g> {
        final /* synthetic */ kotlin.jvm.internal.w<wd.g> e;
        final /* synthetic */ boolean f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(kotlin.jvm.internal.w<wd.g> wVar, boolean z) {
            super(2);
            this.e = wVar;
            this.f = z;
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public final wd.g invoke(wd.g gVar, wd.g.b bVar) {
            if (!(bVar instanceof w)) {
                return gVar.w(bVar);
            }
            wd.g.b bVarA = ((wd.g) this.e.a).a(bVar.getKey());
            if (bVarA != null) {
                kotlin.jvm.internal.w<wd.g> wVar = this.e;
                wVar.a = ((wd.g) wVar.a).n(bVar.getKey());
                return gVar.w(((w) bVar).a0(bVarA));
            }
            w wVarP = (w) bVar;
            if (this.f) {
                wVarP = wVarP.P();
            }
            return gVar.w(wVarP);
        }
    }

    static final class c extends kotlin.jvm.internal.l implements ee.p<Boolean, wd.g.b, Boolean> {
        public static final c e = new c();

        c() {
            super(2);
        }

        public final Boolean b(boolean z, wd.g.b bVar) {
            return Boolean.valueOf(z || (bVar instanceof w));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return b(((Boolean) obj).booleanValue(), (wd.g.b) obj2);
        }
    }

    public static final String b(wd.g gVar) {
        return null;
    }

    private static final boolean c(wd.g gVar) {
        return ((Boolean) gVar.c(Boolean.FALSE, c.e)).booleanValue();
    }

    public static final v1<?> e(yd.d dVar) {
        while (!(dVar instanceof l0) && (dVar = dVar.e()) != null) {
            if (dVar instanceof v1) {
                return (v1) dVar;
            }
        }
        return null;
    }

    public static final v1<?> f(wd.d<?> dVar, wd.g gVar, Object obj) {
        if (!(dVar instanceof yd.d)) {
            return null;
        }
        if (!(gVar.a(w1.a) != null)) {
            return null;
        }
        v1<?> v1VarE = e((yd.d) dVar);
        if (v1VarE != null) {
            v1VarE.B0(gVar, obj);
        }
        return v1VarE;
    }

    private static final wd.g a(wd.g gVar, wd.g gVar2, boolean z) {
        boolean zC = c(gVar);
        boolean zC2 = c(gVar2);
        if (!zC && !zC2) {
            return gVar.w(gVar2);
        }
        kotlin.jvm.internal.w wVar = new kotlin.jvm.internal.w();
        wVar.a = gVar2;
        wd.h hVar = wd.h.a;
        wd.g gVar3 = (wd.g) gVar.c(hVar, new b(wVar, z));
        if (zC2) {
            wVar.a = ((wd.g) wVar.a).c(hVar, a.e);
        }
        return gVar3.w((wd.g) wVar.a);
    }

    public static final wd.g d(c0 c0Var, wd.g gVar) {
        wd.g gVarA = a(c0Var.h(), gVar, true);
        if (gVarA != o0.a() && gVarA.a(wd.e.c0) == null) {
            return gVarA.w(o0.a());
        }
        return gVarA;
    }
}
