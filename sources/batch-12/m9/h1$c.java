package m9;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class h1$c extends kotlin.jvm.internal.l implements ee.p<Integer, Boolean, td.t> {
    final /* synthetic */ h1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    h1$c(h1 h1Var) {
        super(2);
        this.e = h1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(h1 h1Var) {
        kotlin.jvm.internal.k.f(h1Var, "this$0");
        h1.J9(h1Var).A3();
        h1.M9(h1Var, false);
    }

    public final void d(int i, boolean z) {
        int i2 = i + 1;
        h1.L9(this.e, i2);
        h1.K9(this.e);
        if (h1.I9(this.e)) {
            return;
        }
        c9.n nVarG9 = h1.G9(this.e);
        boolean z2 = false;
        if (nVarG9 != null && i2 == nVarG9.getItemCount()) {
            z2 = true;
        }
        if (z2) {
            h1.M9(this.e, true);
            h1.H9(this.e).post(new i1(this.e));
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        d(((Number) obj).intValue(), ((Boolean) obj2).booleanValue());
        return td.t.a;
    }
}
