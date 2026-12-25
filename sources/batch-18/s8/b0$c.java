package s8;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
final class b0$c extends kotlin.jvm.internal.l implements ee.p<Integer, Boolean, td.t> {
    final /* synthetic */ b0 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    b0$c(b0 b0Var) {
        super(2);
        this.e = b0Var;
    }

    public final void b(int i, boolean z) {
        i8.v vVarT9 = b0.T9(this.e);
        if (vVarT9 != null) {
            vVarT9.x(z);
        }
        b0.V9(this.e, i);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        b(((Number) obj).intValue(), ((Boolean) obj2).booleanValue());
        return td.t.a;
    }
}
