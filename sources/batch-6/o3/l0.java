package o3;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import javax.inject.Inject;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public class l0 {
    private final Context a;
    private final h3.e b;
    private final p3.d c;
    private final r0 d;
    private final Executor e;
    private final q3.b f;
    private final r3.a g;
    private final r3.a h;
    private final p3.c i;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean l(g3.o oVar) {
        return Boolean.valueOf(this.c.p(oVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Iterable m(g3.o oVar) {
        return this.c.F(oVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object n(Iterable iterable, g3.o oVar, long j) {
        this.c.b0(iterable);
        this.c.J(oVar, this.g.a() + j);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object o(Iterable iterable) {
        this.c.i(iterable);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object p() {
        this.i.a();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object r(g3.o oVar, long j) {
        this.c.J(oVar, this.g.a() + j);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object s(g3.o oVar, int i) {
        this.d.a(oVar, i + 1);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t(final g3.o oVar, final int i, Runnable runnable) {
        try {
            try {
                q3.b bVar = this.f;
                final p3.d dVar = this.c;
                Objects.requireNonNull(dVar);
                bVar.d(new q3.b.a() { // from class: o3.c0
                    @Override // q3.b.a
                    public final Object execute() {
                        return Integer.valueOf(dVar.h());
                    }
                });
                if (k()) {
                    u(oVar, i);
                } else {
                    this.f.d(new q3.b.a() { // from class: o3.d0
                        @Override // q3.b.a
                        public final Object execute() {
                            return this.a.s(oVar, i);
                        }
                    });
                }
            } catch (q3.a unused) {
                this.d.a(oVar, i + 1);
            }
        } finally {
            runnable.run();
        }
    }

    public g3.i j(h3.m mVar) {
        q3.b bVar = this.f;
        final p3.c cVar = this.i;
        Objects.requireNonNull(cVar);
        return mVar.b(g3.i.a().i(this.g.a()).k(this.h.a()).j("GDT_CLIENT_METRICS").h(new g3.h(e3.b.b("proto"), ((k3.a) bVar.d(new q3.b.a() { // from class: o3.b0
            @Override // q3.b.a
            public final Object execute() {
                return cVar.c();
            }
        })).f())).d());
    }

    boolean k() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.a.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    h3.g u(final g3.o oVar, int i) {
        h3.g gVarA;
        h3.m mVar = this.b.get(oVar.b());
        long jMax = 0;
        h3.g gVarE = h3.g.e(0L);
        while (true) {
            final long j = jMax;
            while (true) {
                if (!((Boolean) this.f.d(new q3.b.a() { // from class: o3.e0
                    @Override // q3.b.a
                    public final Object execute() {
                        return this.a.l(oVar);
                    }
                })).booleanValue()) {
                    this.f.d(new q3.b.a() { // from class: o3.k0
                        @Override // q3.b.a
                        public final Object execute() {
                            return this.a.r(oVar, j);
                        }
                    });
                    return gVarE;
                }
                final Iterable iterable = (Iterable) this.f.d(new q3.b.a() { // from class: o3.f0
                    @Override // q3.b.a
                    public final Object execute() {
                        return this.a.m(oVar);
                    }
                });
                if (!iterable.iterator().hasNext()) {
                    return gVarE;
                }
                if (mVar == null) {
                    l3.a.b("Uploader", "Unknown backend for %s, deleting event batch for it...", oVar);
                    gVarA = h3.g.a();
                } else {
                    ArrayList arrayList = new ArrayList();
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((p3.k) it.next()).b());
                    }
                    if (oVar.e()) {
                        arrayList.add(j(mVar));
                    }
                    gVarA = mVar.a(h3.f.a().b(arrayList).c(oVar.c()).a());
                }
                gVarE = gVarA;
                if (gVarE.c() == h3.g.a.b) {
                    this.f.d(new q3.b.a() { // from class: o3.g0
                        @Override // q3.b.a
                        public final Object execute() {
                            return this.a.n(iterable, oVar, j);
                        }
                    });
                    this.d.b(oVar, i + 1, true);
                    return gVarE;
                }
                this.f.d(new q3.b.a() { // from class: o3.h0
                    @Override // q3.b.a
                    public final Object execute() {
                        return this.a.o(iterable);
                    }
                });
                if (gVarE.c() == h3.g.a.a) {
                    break;
                }
                if (gVarE.c() == h3.g.a.d) {
                    final HashMap map = new HashMap();
                    Iterator it2 = iterable.iterator();
                    while (it2.hasNext()) {
                        String strJ = ((p3.k) it2.next()).b().j();
                        if (map.containsKey(strJ)) {
                            map.put(strJ, Integer.valueOf(((Integer) map.get(strJ)).intValue() + 1));
                        } else {
                            map.put(strJ, 1);
                        }
                    }
                    this.f.d(new q3.b.a() { // from class: o3.j0
                        @Override // q3.b.a
                        public final Object execute() {
                            return this.a.q(map);
                        }
                    });
                }
            }
            jMax = Math.max(j, gVarE.b());
            if (oVar.e()) {
                this.f.d(new q3.b.a() { // from class: o3.i0
                    @Override // q3.b.a
                    public final Object execute() {
                        return this.a.p();
                    }
                });
            }
        }
    }

    public void v(final g3.o oVar, final int i, final Runnable runnable) {
        this.e.execute(new Runnable() { // from class: o3.a0
            @Override // java.lang.Runnable
            public final void run() {
                this.a.t(oVar, i, runnable);
            }
        });
    }

    @Inject
    public l0(Context context, h3.e eVar, p3.d dVar, r0 r0Var, Executor executor, q3.b bVar, r3.a aVar, r3.a aVar2, p3.c cVar) {
        this.a = context;
        this.b = eVar;
        this.c = dVar;
        this.d = r0Var;
        this.e = executor;
        this.f = bVar;
        this.g = aVar;
        this.h = aVar2;
        this.i = cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object q(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            this.i.b(((Integer) entry.getValue()).intValue(), k3.c.b.g, (String) entry.getKey());
        }
        return null;
    }
}
