package c4;

import a4.r;
import a4.t;
import a4.u;
import android.content.Context;
import l4.f;
import v4.Task;
import z3.i;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class d extends y3.e implements t {
    private static final y3.a.g k;
    private static final y3.a.a l;
    private static final y3.a m;
    public static final /* synthetic */ int n = 0;

    static {
        y3.a.g gVar = new y3.a.g();
        k = gVar;
        c cVar = new c();
        l = cVar;
        m = new y3.a("ClientTelemetry.API", cVar, gVar);
    }

    public d(Context context, u uVar) {
        super(context, m, uVar, y3.e.a.f423c);
    }

    public final Task<Void> b(final r rVar) {
        com.google.android.gms.common.api.internal.c.a aVarA = com.google.android.gms.common.api.internal.c.a();
        aVarA.d(new x3.d[]{f.a});
        aVarA.c(false);
        aVarA.b(new i() { // from class: c4.b
            @Override // z3.i
            public final void accept(Object obj, Object obj2) {
                r rVar2 = rVar;
                int i = d.n;
                ((a) ((e) obj).D()).g0(rVar2);
                ((v4.i) obj2).c(null);
            }
        });
        return d(aVarA.a());
    }
}
