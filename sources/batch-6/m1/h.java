package m1;

import android.os.Build;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import me.jessyan.autosize.BuildConfig;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class h<R> implements m1.f.a, Runnable, Comparable<h<?>>, g2.a.f {
    private k1.a A;
    private com.bumptech.glide.load.data.d<?> B;
    private volatile m1.f C;
    private volatile boolean D;
    private volatile boolean E;
    private boolean F;
    private final e d;
    private final w.d<h<?>> e;
    private com.bumptech.glide.e h;
    private k1.f i;
    private com.bumptech.glide.h j;
    private n k;
    private int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f18m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private j f19n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private k1.h f20o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private b<R> f21p;
    private int q;
    private EnumC0003h r;
    private g s;
    private long t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f22u;
    private Object v;
    private Thread w;
    private k1.f x;
    private k1.f y;
    private Object z;
    private final m1.g<R> a = new m1.g<>();
    private final List<Throwable> b = new ArrayList();
    private final g2.c c = g2.c.a();
    private final d<?> f = new d<>();
    private final f g = new f();

    interface b<R> {
        void a(h<?> hVar);

        void b(q qVar);

        void c(v<R> vVar, k1.a aVar, boolean z);
    }

    private final class c<Z> implements i.a<Z> {
        private final k1.a a;

        c(k1.a aVar) {
            this.a = aVar;
        }

        @Override // m1.i.a
        public v<Z> a(v<Z> vVar) {
            return h.this.y(this.a, vVar);
        }
    }

    private static class d<Z> {
        private k1.f a;
        private k1.k<Z> b;
        private u<Z> c;

        d() {
        }

        void a() {
            this.a = null;
            this.b = null;
            this.c = null;
        }

        void b(e eVar, k1.h hVar) {
            g2.b.a("DecodeJob.encode");
            try {
                eVar.a().a(this.a, new m1.e(this.b, this.c, hVar));
            } finally {
                this.c.f();
                g2.b.e();
            }
        }

        boolean c() {
            return this.c != null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        <X> void d(k1.f fVar, k1.k<X> kVar, u<X> uVar) {
            this.a = fVar;
            this.b = kVar;
            this.c = uVar;
        }
    }

    interface e {
        o1.a a();
    }

    private static class f {
        private boolean a;
        private boolean b;
        private boolean c;

        f() {
        }

        synchronized boolean b() {
            this.b = true;
            return a(false);
        }

        synchronized boolean c() {
            this.c = true;
            return a(false);
        }

        synchronized boolean d(boolean z) {
            this.a = true;
            return a(z);
        }

        synchronized void e() {
            this.b = false;
            this.a = false;
            this.c = false;
        }

        private boolean a(boolean z) {
            return (this.c || z || this.b) && this.a;
        }
    }

    private enum g {
        INITIALIZE,
        SWITCH_TO_SOURCE_SERVICE,
        DECODE_DATA
    }

    /* JADX INFO: renamed from: m1.h$h, reason: collision with other inner class name */
    private enum EnumC0003h {
        INITIALIZE,
        RESOURCE_CACHE,
        DATA_CACHE,
        SOURCE,
        ENCODE,
        FINISHED
    }

    private void r(String str, long j) {
        s(str, j, null);
    }

    public void a() {
        this.E = true;
        m1.f fVar = this.C;
        if (fVar != null) {
            fVar.cancel();
        }
    }

    h<R> q(com.bumptech.glide.e eVar, Object obj, n nVar, k1.f fVar, int i, int i2, Class<?> cls, Class<R> cls2, com.bumptech.glide.h hVar, j jVar, Map<Class<?>, k1.l<?>> map, boolean z, boolean z2, boolean z3, k1.h hVar2, b<R> bVar, int i3) {
        this.a.v(eVar, obj, fVar, i, i2, jVar, cls, cls2, hVar, hVar2, map, z, z2, this.d);
        this.h = eVar;
        this.i = fVar;
        this.j = hVar;
        this.k = nVar;
        this.l = i;
        this.f18m = i2;
        this.f19n = jVar;
        this.f22u = z3;
        this.f20o = hVar2;
        this.f21p = bVar;
        this.q = i3;
        this.s = g.INITIALIZE;
        this.v = obj;
        return this;
    }

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;
        static final /* synthetic */ int[] b;
        static final /* synthetic */ int[] c;

        static {
            int[] iArr = new int[k1.c.values().length];
            c = iArr;
            try {
                iArr[k1.c.a.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                c[k1.c.b.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[EnumC0003h.values().length];
            b = iArr2;
            try {
                iArr2[EnumC0003h.RESOURCE_CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[EnumC0003h.DATA_CACHE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                b[EnumC0003h.SOURCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                b[EnumC0003h.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                b[EnumC0003h.INITIALIZE.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr3 = new int[g.values().length];
            a = iArr3;
            try {
                iArr3[g.INITIALIZE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[g.SWITCH_TO_SOURCE_SERVICE.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[g.DECODE_DATA.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    private void A() {
        this.g.e();
        this.f.a();
        this.a.a();
        this.D = false;
        this.h = null;
        this.i = null;
        this.f20o = null;
        this.j = null;
        this.k = null;
        this.f21p = null;
        this.r = null;
        this.C = null;
        this.w = null;
        this.x = null;
        this.z = null;
        this.A = null;
        this.B = null;
        this.t = 0L;
        this.E = false;
        this.v = null;
        this.b.clear();
        this.e.a(this);
    }

    private void B(g gVar) {
        this.s = gVar;
        this.f21p.a(this);
    }

    private void E() {
        int i = a.a[this.s.ordinal()];
        if (i == 1) {
            this.r = n(EnumC0003h.INITIALIZE);
            this.C = m();
            C();
        } else if (i == 2) {
            C();
        } else {
            if (i == 3) {
                l();
                return;
            }
            throw new IllegalStateException("Unrecognized run reason: " + this.s);
        }
    }

    private void F() {
        Throwable th;
        this.c.c();
        if (!this.D) {
            this.D = true;
            return;
        }
        if (this.b.isEmpty()) {
            th = null;
        } else {
            List<Throwable> list = this.b;
            th = list.get(list.size() - 1);
        }
        throw new IllegalStateException("Already notified", th);
    }

    private <Data> v<R> j(com.bumptech.glide.load.data.d<?> dVar, Data data, k1.a aVar) {
        if (data == null) {
            dVar.b();
            return null;
        }
        try {
            long jB = f2.g.b();
            v<R> vVarK = k(data, aVar);
            if (Log.isLoggable("DecodeJob", 2)) {
                r("Decoded result " + vVarK, jB);
            }
            return vVarK;
        } finally {
            dVar.b();
        }
    }

    private <Data> v<R> k(Data data, k1.a aVar) {
        return D(data, aVar, this.a.h(data.getClass()));
    }

    private void l() {
        v<R> vVarJ;
        if (Log.isLoggable("DecodeJob", 2)) {
            s("Retrieved data", this.t, "data: " + this.z + ", cache key: " + this.x + ", fetcher: " + this.B);
        }
        try {
            vVarJ = j(this.B, this.z, this.A);
        } catch (q e2) {
            e2.i(this.y, this.A);
            this.b.add(e2);
            vVarJ = null;
        }
        if (vVarJ != null) {
            u(vVarJ, this.A, this.F);
        } else {
            C();
        }
    }

    private m1.f m() {
        int i = a.b[this.r.ordinal()];
        if (i == 1) {
            return new w(this.a, this);
        }
        if (i == 2) {
            return new m1.c(this.a, this);
        }
        if (i == 3) {
            return new z(this.a, this);
        }
        if (i == 4) {
            return null;
        }
        throw new IllegalStateException("Unrecognized stage: " + this.r);
    }

    private EnumC0003h n(EnumC0003h enumC0003h) {
        int i = a.b[enumC0003h.ordinal()];
        if (i == 1) {
            return this.f19n.a() ? EnumC0003h.DATA_CACHE : n(EnumC0003h.DATA_CACHE);
        }
        if (i == 2) {
            return this.f22u ? EnumC0003h.FINISHED : EnumC0003h.SOURCE;
        }
        if (i == 3 || i == 4) {
            return EnumC0003h.FINISHED;
        }
        if (i == 5) {
            return this.f19n.b() ? EnumC0003h.RESOURCE_CACHE : n(EnumC0003h.RESOURCE_CACHE);
        }
        throw new IllegalArgumentException("Unrecognized stage: " + enumC0003h);
    }

    private k1.h o(k1.a aVar) {
        k1.h hVar = this.f20o;
        if (Build.VERSION.SDK_INT < 26) {
            return hVar;
        }
        boolean z = aVar == k1.a.d || this.a.x();
        k1.g gVar = t1.u.j;
        Boolean bool = (Boolean) hVar.c(gVar);
        if (bool != null && (!bool.booleanValue() || z)) {
            return hVar;
        }
        k1.h hVar2 = new k1.h();
        hVar2.d(this.f20o);
        hVar2.e(gVar, Boolean.valueOf(z));
        return hVar2;
    }

    private int p() {
        return this.j.ordinal();
    }

    private void s(String str, long j, String str2) {
        String str3;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(" in ");
        sb.append(f2.g.a(j));
        sb.append(", load key: ");
        sb.append(this.k);
        if (str2 != null) {
            str3 = ", " + str2;
        } else {
            str3 = BuildConfig.FLAVOR;
        }
        sb.append(str3);
        sb.append(", thread: ");
        sb.append(Thread.currentThread().getName());
        Log.v("DecodeJob", sb.toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void u(v<R> vVar, k1.a aVar, boolean z) {
        u uVar;
        g2.b.a("DecodeJob.notifyEncodeAndRelease");
        try {
            if (vVar instanceof r) {
                ((r) vVar).a();
            }
            if (this.f.c()) {
                vVar = u.d(vVar);
                uVar = vVar;
            } else {
                uVar = 0;
            }
            t(vVar, aVar, z);
            this.r = EnumC0003h.ENCODE;
            try {
                if (this.f.c()) {
                    this.f.b(this.d, this.f20o);
                }
                if (uVar != 0) {
                    uVar.f();
                }
                w();
                g2.b.e();
            } catch (Throwable th) {
                if (uVar != 0) {
                    uVar.f();
                }
                throw th;
            }
        } catch (Throwable th2) {
            g2.b.e();
            throw th2;
        }
    }

    private void w() {
        if (this.g.b()) {
            A();
        }
    }

    private void x() {
        if (this.g.c()) {
            A();
        }
    }

    boolean G() {
        EnumC0003h enumC0003hN = n(EnumC0003h.INITIALIZE);
        return enumC0003hN == EnumC0003h.RESOURCE_CACHE || enumC0003hN == EnumC0003h.DATA_CACHE;
    }

    @Override // m1.f.a
    public void e() {
        B(g.SWITCH_TO_SOURCE_SERVICE);
    }

    public g2.c g() {
        return this.c;
    }

    @Override // m1.f.a
    public void h(k1.f fVar, Object obj, com.bumptech.glide.load.data.d<?> dVar, k1.a aVar, k1.f fVar2) {
        this.x = fVar;
        this.z = obj;
        this.B = dVar;
        this.A = aVar;
        this.y = fVar2;
        this.F = fVar != this.a.c().get(0);
        if (Thread.currentThread() != this.w) {
            B(g.DECODE_DATA);
            return;
        }
        g2.b.a("DecodeJob.decodeFromRetrievedData");
        try {
            l();
        } finally {
            g2.b.e();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        g2.b.c("DecodeJob#run(reason=%s, model=%s)", this.s, this.v);
        com.bumptech.glide.load.data.d<?> dVar = this.B;
        try {
            try {
                if (this.E) {
                    v();
                    if (dVar != null) {
                        dVar.b();
                    }
                    g2.b.e();
                    return;
                }
                E();
                if (dVar != null) {
                    dVar.b();
                }
                g2.b.e();
            } catch (Throwable th) {
                if (dVar != null) {
                    dVar.b();
                }
                g2.b.e();
                throw th;
            }
        } catch (m1.b e2) {
            throw e2;
        } catch (Throwable th2) {
            if (Log.isLoggable("DecodeJob", 3)) {
                Log.d("DecodeJob", "DecodeJob threw unexpectedly, isCancelled: " + this.E + ", stage: " + this.r, th2);
            }
            if (this.r != EnumC0003h.ENCODE) {
                this.b.add(th2);
                v();
            }
            if (!this.E) {
                throw th2;
            }
            throw th2;
        }
    }

    void z(boolean z) {
        if (this.g.d(z)) {
            A();
        }
    }

    h(e eVar, w.d<h<?>> dVar) {
        this.d = eVar;
        this.e = dVar;
    }

    private void C() {
        this.w = Thread.currentThread();
        this.t = f2.g.b();
        boolean zA = false;
        while (!this.E && this.C != null && !(zA = this.C.a())) {
            this.r = n(this.r);
            this.C = m();
            if (this.r == EnumC0003h.SOURCE) {
                B(g.SWITCH_TO_SOURCE_SERVICE);
                return;
            }
        }
        if ((this.r == EnumC0003h.FINISHED || this.E) && !zA) {
            v();
        }
    }

    private <Data, ResourceType> v<R> D(Data data, k1.a aVar, t<Data, ResourceType, R> tVar) {
        k1.h hVarO = o(aVar);
        com.bumptech.glide.load.data.e eVarL = this.h.i().l(data);
        try {
            return tVar.a(eVarL, hVarO, this.l, this.f18m, new c(aVar));
        } finally {
            eVarL.b();
        }
    }

    private void t(v<R> vVar, k1.a aVar, boolean z) {
        F();
        this.f21p.c(vVar, aVar, z);
    }

    private void v() {
        F();
        this.f21p.b(new q("Failed to load resource", new ArrayList(this.b)));
        x();
    }

    @Override // m1.f.a
    public void f(k1.f fVar, Exception exc, com.bumptech.glide.load.data.d<?> dVar, k1.a aVar) {
        dVar.b();
        q qVar = new q("Fetching data failed", exc);
        qVar.j(fVar, aVar, dVar.a());
        this.b.add(qVar);
        if (Thread.currentThread() != this.w) {
            B(g.SWITCH_TO_SOURCE_SERVICE);
        } else {
            C();
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: i, reason: from bridge method before code generation */
    public int compareTo(h<?> hVar) {
        int iP = p() - hVar.p();
        if (iP == 0) {
            return this.q - hVar.q;
        }
        return iP;
    }

    <Z> v<Z> y(k1.a aVar, v<Z> vVar) {
        v vVarB;
        x1.f fVar;
        k1.c cVarB;
        k1.f dVar;
        Class<?> cls = vVar.get().getClass();
        k1.k<Z> kVarN = null;
        if (aVar != k1.a.d) {
            k1.l<Z> lVarS = this.a.s(cls);
            fVar = lVarS;
            vVarB = lVarS.b(this.h, vVar, this.l, this.f18m);
        } else {
            vVarB = vVar;
            fVar = null;
        }
        if (!vVar.equals(vVarB)) {
            vVar.b();
        }
        if (this.a.w(vVarB)) {
            kVarN = this.a.n(vVarB);
            cVarB = kVarN.b(this.f20o);
        } else {
            cVarB = k1.c.c;
        }
        k1.k<Z> kVar = kVarN;
        if (this.f19n.d(!this.a.y(this.x), aVar, cVarB)) {
            if (kVar != null) {
                int i = a.c[cVarB.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        dVar = new x(this.a.b(), this.x, this.i, this.l, this.f18m, fVar, cls, this.f20o);
                    } else {
                        throw new IllegalArgumentException("Unknown strategy: " + cVarB);
                    }
                } else {
                    dVar = new m1.d(this.x, this.i);
                }
                u uVarD = u.d(vVarB);
                this.f.d(dVar, kVar, uVarD);
                return uVarD;
            }
            throw new com.bumptech.glide.i.d(vVarB.get().getClass());
        }
        return vVarB;
    }
}
