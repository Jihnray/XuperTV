package b2;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Log;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import m1.q;
import m1.v;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class k<R> implements e, c2.i, j {
    private static final boolean E = Log.isLoggable("GlideRequest", 2);
    private int A;
    private int B;
    private boolean C;
    private RuntimeException D;
    private int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f304b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g2.c f305c;
    private final Object d;
    private final h<R> e;
    private final f f;
    private final Context g;
    private final com.bumptech.glide.e h;
    private final Object i;
    private final Class<R> j;
    private final b2.a<?> k;
    private final int l;
    private final int m;
    private final com.bumptech.glide.h n;
    private final c2.j<R> o;
    private final List<h<R>> p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final d2.c<? super R> f306q;
    private final Executor r;
    private v<R> s;
    private m1.k.d t;
    private long u;
    private volatile m1.k v;
    private a w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private Drawable f307x;
    private Drawable y;
    private Drawable z;

    private enum a {
        PENDING,
        RUNNING,
        WAITING_FOR_SIZE,
        COMPLETE,
        FAILED,
        CLEARED
    }

    private k(Context context, com.bumptech.glide.e eVar, Object obj, Object obj2, Class<R> cls, b2.a<?> aVar, int i, int i2, com.bumptech.glide.h hVar, c2.j<R> jVar, h<R> hVar2, List<h<R>> list, f fVar, m1.k kVar, d2.c<? super R> cVar, Executor executor) {
        this.f304b = E ? String.valueOf(super.hashCode()) : null;
        this.f305c = g2.c.a();
        this.d = obj;
        this.g = context;
        this.h = eVar;
        this.i = obj2;
        this.j = cls;
        this.k = aVar;
        this.l = i;
        this.m = i2;
        this.n = hVar;
        this.o = jVar;
        this.e = hVar2;
        this.p = list;
        this.f = fVar;
        this.v = kVar;
        this.f306q = cVar;
        this.r = executor;
        this.w = a.PENDING;
        if (this.D == null && eVar.g().a(com.bumptech.glide.d.C0021d.class)) {
            this.D = new RuntimeException("Glide request origin trace");
        }
    }

    private void A(v<R> vVar, R r, k1.a aVar, boolean z) {
        boolean zD;
        boolean zS = s();
        this.w = a.COMPLETE;
        this.s = vVar;
        if (this.h.h() <= 3) {
            Log.d("Glide", "Finished loading " + r.getClass().getSimpleName() + " from " + aVar + " for " + this.i + " with size [" + this.A + "x" + this.B + "] in " + f2.g.a(this.u) + " ms");
        }
        x();
        boolean z2 = true;
        this.C = true;
        try {
            List<h<R>> list = this.p;
            if (list != null) {
                zD = false;
                for (h<R> hVar : list) {
                    boolean zA = zD | hVar.a(r, this.i, this.o, aVar, zS);
                    zD = hVar instanceof c ? ((c) hVar).d(r, this.i, this.o, aVar, zS, z) | zA : zA;
                }
            } else {
                zD = false;
            }
            h<R> hVar2 = this.e;
            if (hVar2 == null || !hVar2.a(r, this.i, this.o, aVar, zS)) {
                z2 = false;
            }
            if (!(zD | z2)) {
                this.o.onResourceReady(r, this.f306q.a(aVar, zS));
            }
            this.C = false;
            g2.b.f("GlideRequest", this.a);
        } catch (Throwable th) {
            this.C = false;
            throw th;
        }
    }

    public static <R> k<R> y(Context context, com.bumptech.glide.e eVar, Object obj, Object obj2, Class<R> cls, b2.a<?> aVar, int i, int i2, com.bumptech.glide.h hVar, c2.j<R> jVar, h<R> hVar2, List<h<R>> list, f fVar, m1.k kVar, d2.c<? super R> cVar, Executor executor) {
        return new k<>(context, eVar, obj, obj2, cls, aVar, i, i2, hVar, jVar, hVar2, list, fVar, kVar, cVar, executor);
    }

    @Override // b2.j
    public void b(q qVar) {
        z(qVar, 5);
    }

    private void h() {
        if (this.C) {
            throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
        }
    }

    private boolean k() {
        f fVar = this.f;
        return fVar == null || fVar.b(this);
    }

    private boolean l() {
        f fVar = this.f;
        return fVar == null || fVar.k(this);
    }

    private boolean m() {
        f fVar = this.f;
        return fVar == null || fVar.h(this);
    }

    private void o(Object obj) {
        List<h<R>> list = this.p;
        if (list == null) {
            return;
        }
        for (h<R> hVar : list) {
            if (hVar instanceof c) {
                ((c) hVar).c(obj);
            }
        }
    }

    private Drawable p() {
        if (this.f307x == null) {
            Drawable drawableO = this.k.o();
            this.f307x = drawableO;
            if (drawableO == null && this.k.n() > 0) {
                this.f307x = t(this.k.n());
            }
        }
        return this.f307x;
    }

    private Drawable q() {
        if (this.z == null) {
            Drawable drawableP = this.k.p();
            this.z = drawableP;
            if (drawableP == null && this.k.q() > 0) {
                this.z = t(this.k.q());
            }
        }
        return this.z;
    }

    private Drawable r() {
        if (this.y == null) {
            Drawable drawableY = this.k.y();
            this.y = drawableY;
            if (drawableY == null && this.k.z() > 0) {
                this.y = t(this.k.z());
            }
        }
        return this.y;
    }

    private boolean s() {
        f fVar = this.f;
        return fVar == null || !fVar.c().a();
    }

    private Drawable t(int i) {
        return v1.i.a(this.g, i, this.k.F() != null ? this.k.F() : this.g.getTheme());
    }

    private void u(String str) {
        Log.v("GlideRequest", str + " this: " + this.f304b);
    }

    private static int v(int i, float f) {
        return i == Integer.MIN_VALUE ? i : Math.round(f * i);
    }

    private void w() {
        f fVar = this.f;
        if (fVar != null) {
            fVar.f(this);
        }
    }

    private void x() {
        f fVar = this.f;
        if (fVar != null) {
            fVar.d(this);
        }
    }

    private void z(q qVar, int i) {
        boolean zB;
        this.f305c.c();
        synchronized (this.d) {
            qVar.k(this.D);
            int iH = this.h.h();
            if (iH <= i) {
                Log.w("Glide", "Load failed for [" + this.i + "] with dimensions [" + this.A + "x" + this.B + "]", qVar);
                if (iH <= 4) {
                    qVar.g("Glide");
                }
            }
            this.t = null;
            this.w = a.FAILED;
            w();
            boolean z = true;
            this.C = true;
            try {
                List<h<R>> list = this.p;
                if (list != null) {
                    Iterator<h<R>> it = list.iterator();
                    zB = false;
                    while (it.hasNext()) {
                        zB |= it.next().b(qVar, this.i, this.o, s());
                    }
                } else {
                    zB = false;
                }
                h<R> hVar = this.e;
                if (hVar == null || !hVar.b(qVar, this.i, this.o, s())) {
                    z = false;
                }
                if (!(zB | z)) {
                    B();
                }
                this.C = false;
                g2.b.f("GlideRequest", this.a);
            } catch (Throwable th) {
                this.C = false;
                throw th;
            }
        }
    }

    @Override // b2.e
    public boolean a() {
        boolean z;
        synchronized (this.d) {
            z = this.w == a.COMPLETE;
        }
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // b2.j
    public void c(v<?> vVar, k1.a aVar, boolean z) {
        Throwable th;
        this.f305c.c();
        v<?> vVar2 = null;
        try {
            synchronized (this.d) {
                try {
                    this.t = null;
                    if (vVar == null) {
                        b(new q("Expected to receive a Resource<R> with an object of " + this.j + " inside, but instead got null."));
                        return;
                    }
                    Object obj = vVar.get();
                    try {
                        if (obj != null && this.j.isAssignableFrom(obj.getClass())) {
                            if (m()) {
                                A(vVar, obj, aVar, z);
                                return;
                            }
                            this.s = null;
                            this.w = a.COMPLETE;
                            g2.b.f("GlideRequest", this.a);
                            this.v.l(vVar);
                            return;
                        }
                        this.s = null;
                        StringBuilder sb = new StringBuilder();
                        sb.append("Expected to receive an object of ");
                        sb.append(this.j);
                        sb.append(" but instead got ");
                        sb.append(obj != null ? obj.getClass() : "");
                        sb.append("{");
                        sb.append(obj);
                        sb.append("} inside Resource{");
                        sb.append(vVar);
                        sb.append("}.");
                        sb.append(obj != null ? "" : " To indicate failure return a null Resource object, rather than a Resource object containing null data.");
                        b(new q(sb.toString()));
                        this.v.l(vVar);
                    } catch (Throwable th2) {
                        vVar2 = vVar;
                        th = th2;
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        } catch (Throwable th4) {
            if (vVar2 != null) {
                this.v.l(vVar2);
            }
            throw th4;
        }
    }

    @Override // b2.e
    public void clear() {
        synchronized (this.d) {
            h();
            this.f305c.c();
            a aVar = this.w;
            a aVar2 = a.CLEARED;
            if (aVar == aVar2) {
                return;
            }
            n();
            v<R> vVar = this.s;
            if (vVar != null) {
                this.s = null;
            } else {
                vVar = null;
            }
            if (k()) {
                this.o.onLoadCleared(r());
            }
            g2.b.f("GlideRequest", this.a);
            this.w = aVar2;
            if (vVar != null) {
                this.v.l(vVar);
            }
        }
    }

    @Override // c2.i
    public void d(int i, int i2) throws Throwable {
        Throwable th;
        Object obj;
        this.f305c.c();
        Object obj2 = this.d;
        synchronized (obj2) {
            try {
                try {
                    boolean z = E;
                    if (z) {
                        u("Got onSizeReady in " + f2.g.a(this.u));
                    }
                    if (this.w == a.WAITING_FOR_SIZE) {
                        a aVar = a.RUNNING;
                        this.w = aVar;
                        float fD = this.k.D();
                        this.A = v(i, fD);
                        this.B = v(i2, fD);
                        if (z) {
                            u("finished setup for calling load in " + f2.g.a(this.u));
                        }
                        obj = obj2;
                        try {
                            this.t = this.v.g(this.h, this.i, this.k.C(), this.A, this.B, this.k.B(), this.j, this.n, this.k.m(), this.k.G(), this.k.S(), this.k.N(), this.k.t(), this.k.L(), this.k.I(), this.k.H(), this.k.s(), this, this.r);
                            if (this.w != aVar) {
                                this.t = null;
                            }
                            if (z) {
                                u("finished onSizeReady in " + f2.g.a(this.u));
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
                obj = obj2;
            }
        }
    }

    @Override // b2.e
    public boolean e(e eVar) {
        int i;
        int i2;
        Object obj;
        Class<R> cls;
        b2.a<?> aVar;
        com.bumptech.glide.h hVar;
        int size;
        int i3;
        int i4;
        Object obj2;
        Class<R> cls2;
        b2.a<?> aVar2;
        com.bumptech.glide.h hVar2;
        int size2;
        if (!(eVar instanceof k)) {
            return false;
        }
        synchronized (this.d) {
            i = this.l;
            i2 = this.m;
            obj = this.i;
            cls = this.j;
            aVar = this.k;
            hVar = this.n;
            List<h<R>> list = this.p;
            size = list != null ? list.size() : 0;
        }
        k kVar = (k) eVar;
        synchronized (kVar.d) {
            i3 = kVar.l;
            i4 = kVar.m;
            obj2 = kVar.i;
            cls2 = kVar.j;
            aVar2 = kVar.k;
            hVar2 = kVar.n;
            List<h<R>> list2 = kVar.p;
            size2 = list2 != null ? list2.size() : 0;
        }
        return i == i3 && i2 == i4 && f2.l.d(obj, obj2) && cls.equals(cls2) && f2.l.c(aVar, aVar2) && hVar == hVar2 && size == size2;
    }

    @Override // b2.j
    public Object f() {
        this.f305c.c();
        return this.d;
    }

    @Override // b2.e
    public boolean g() {
        boolean z;
        synchronized (this.d) {
            z = this.w == a.CLEARED;
        }
        return z;
    }

    @Override // b2.e
    public void i() {
        synchronized (this.d) {
            h();
            this.f305c.c();
            this.u = f2.g.b();
            Object obj = this.i;
            if (obj == null) {
                if (f2.l.v(this.l, this.m)) {
                    this.A = this.l;
                    this.B = this.m;
                }
                z(new q("Received null model"), q() == null ? 5 : 3);
                return;
            }
            a aVar = this.w;
            a aVar2 = a.RUNNING;
            if (aVar == aVar2) {
                throw new IllegalArgumentException("Cannot restart a running request");
            }
            if (aVar == a.COMPLETE) {
                c(this.s, k1.a.e, false);
                return;
            }
            o(obj);
            this.a = g2.b.b("GlideRequest");
            a aVar3 = a.WAITING_FOR_SIZE;
            this.w = aVar3;
            if (f2.l.v(this.l, this.m)) {
                d(this.l, this.m);
            } else {
                this.o.getSize(this);
            }
            a aVar4 = this.w;
            if ((aVar4 == aVar2 || aVar4 == aVar3) && l()) {
                this.o.onLoadStarted(r());
            }
            if (E) {
                u("finished run method in " + f2.g.a(this.u));
            }
        }
    }

    @Override // b2.e
    public boolean isRunning() {
        boolean z;
        synchronized (this.d) {
            a aVar = this.w;
            z = aVar == a.RUNNING || aVar == a.WAITING_FOR_SIZE;
        }
        return z;
    }

    @Override // b2.e
    public boolean j() {
        boolean z;
        synchronized (this.d) {
            z = this.w == a.COMPLETE;
        }
        return z;
    }

    @Override // b2.e
    public void pause() {
        synchronized (this.d) {
            if (isRunning()) {
                clear();
            }
        }
    }

    public String toString() {
        Object obj;
        Class<R> cls;
        synchronized (this.d) {
            obj = this.i;
            cls = this.j;
        }
        return super.toString() + "[model=" + obj + ", transcodeClass=" + cls + "]";
    }

    private void B() {
        Drawable drawableR;
        if (!l()) {
            return;
        }
        if (this.i == null) {
            drawableR = q();
        } else {
            drawableR = null;
        }
        if (drawableR == null) {
            drawableR = p();
        }
        if (drawableR == null) {
            drawableR = r();
        }
        this.o.onLoadFailed(drawableR);
    }

    private void n() {
        h();
        this.f305c.c();
        this.o.removeCallback(this);
        m1.k.d dVar = this.t;
        if (dVar != null) {
            dVar.a();
            this.t = null;
        }
    }
}
