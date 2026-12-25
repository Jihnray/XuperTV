package ne;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final /* synthetic */ class g {
    public static /* synthetic */ d1 b(c0 c0Var, wd.g gVar, e0 e0Var, ee.p pVar, int i, Object obj) {
        if ((i & 1) != 0) {
            gVar = wd.h.a;
        }
        if ((i & 2) != 0) {
            e0Var = e0.DEFAULT;
        }
        return f.a(c0Var, gVar, e0Var, pVar);
    }

    public static final d1 a(c0 c0Var, wd.g gVar, e0 e0Var, ee.p<? super c0, ? super wd.d<? super td.t>, ? extends Object> pVar) {
        r1 r1Var;
        wd.g gVarD = x.d(c0Var, gVar);
        if (e0Var.f()) {
            r1Var = new l1(gVarD, pVar);
        } else {
            r1Var = new r1(gVarD, true);
        }
        r1Var.z0(e0Var, r1Var, pVar);
        return r1Var;
    }
}
