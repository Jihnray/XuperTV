package k4;

import android.content.Context;
import com.google.android.gms.common.api.Status;
import v4.Task;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class p extends y3.e<y3.a.d.c> implements u3.a {
    private static final y3.a.g<d> m;
    private static final y3.a.a<d, y3.a.d.c> n;
    private static final y3.a<y3.a.d.c> o;
    private final Context k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final x3.j f190l;

    static {
        y3.a.g<d> gVar = new y3.a.g<>();
        m = gVar;
        n nVar = new n();
        n = nVar;
        o = new y3.a<>("AppSet.API", nVar, gVar);
    }

    p(Context context, x3.j jVar) {
        super(context, o, y3.a.d.a, y3.e.a.c);
        this.k = context;
        this.f190l = jVar;
    }

    @Override // u3.a
    public final Task<u3.b> a() {
        return this.f190l.h(this.k, 212800000) == 0 ? e(com.google.android.gms.common.api.internal.c.a().d(new x3.d[]{u3.g.a}).b(new z3.i() { // from class: k4.m
            public final void accept(Object obj, Object obj2) {
                ((g) ((d) obj).D()).i(new u3.c(null, null), new o(this.a, (v4.i) obj2));
            }
        }).c(false).e(27601).a()) : v4.k.d(new y3.b(new Status(17)));
    }
}
