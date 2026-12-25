package b2;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import b2.a;
import java.util.Map;
import t1.m;
import t1.o;
import t1.u;
import t1.w;
import t1.y;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public abstract class a<T extends a<T>> implements Cloneable {
    private int a;
    private Drawable e;
    private int f;
    private Drawable g;
    private int h;
    private boolean m;
    private Drawable o;
    private int p;
    private boolean t;
    private Resources.Theme u;
    private boolean v;
    private boolean w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f297x;
    private boolean z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f294b = 1.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private m1.j f295c = m1.j.e;
    private com.bumptech.glide.h d = com.bumptech.glide.h.NORMAL;
    private boolean i = true;
    private int j = -1;
    private int k = -1;
    private k1.f l = e2.a.c();
    private boolean n = true;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private k1.h f296q = new k1.h();
    private Map<Class<?>, k1.l<?>> r = new f2.b();
    private Class<?> s = Object.class;
    private boolean y = true;

    private static boolean Q(int i, int i2) {
        return (i & i2) != 0;
    }

    private T Z(o oVar, k1.l<Bitmap> lVar) {
        return (T) g0(oVar, lVar, false);
    }

    private T f0(o oVar, k1.l<Bitmap> lVar) {
        return (T) g0(oVar, lVar, true);
    }

    private T h0() {
        return this;
    }

    public T V() {
        this.t = true;
        return (T) h0();
    }

    public T p0(k1.l<Bitmap> lVar) {
        return (T) q0(lVar, true);
    }

    private boolean O(int i) {
        return Q(this.a, i);
    }

    private T g0(o oVar, k1.l<Bitmap> lVar, boolean z) {
        T t = z ? (T) r0(oVar, lVar) : (T) a0(oVar, lVar);
        t.y = true;
        return t;
    }

    public final com.bumptech.glide.h A() {
        return this.d;
    }

    public final Class<?> B() {
        return this.s;
    }

    public final k1.f C() {
        return this.l;
    }

    public final float D() {
        return this.f294b;
    }

    public final Resources.Theme F() {
        return this.u;
    }

    public final Map<Class<?>, k1.l<?>> G() {
        return this.r;
    }

    public final boolean H() {
        return this.z;
    }

    public final boolean I() {
        return this.w;
    }

    protected final boolean J() {
        return this.v;
    }

    public final boolean K(a<?> aVar) {
        return Float.compare(aVar.f294b, this.f294b) == 0 && this.f == aVar.f && f2.l.e(this.e, aVar.e) && this.h == aVar.h && f2.l.e(this.g, aVar.g) && this.p == aVar.p && f2.l.e(this.o, aVar.o) && this.i == aVar.i && this.j == aVar.j && this.k == aVar.k && this.m == aVar.m && this.n == aVar.n && this.w == aVar.w && this.f297x == aVar.f297x && this.f295c.equals(aVar.f295c) && this.d == aVar.d && this.f296q.equals(aVar.f296q) && this.r.equals(aVar.r) && this.s.equals(aVar.s) && f2.l.e(this.l, aVar.l) && f2.l.e(this.u, aVar.u);
    }

    public final boolean L() {
        return this.i;
    }

    public final boolean M() {
        return O(8);
    }

    boolean N() {
        return this.y;
    }

    public final boolean R() {
        return this.n;
    }

    public final boolean S() {
        return this.m;
    }

    public final boolean T() {
        return O(2048);
    }

    public final boolean U() {
        return f2.l.v(this.k, this.j);
    }

    public T W() {
        return (T) a0(o.e, new t1.l());
    }

    public T X() {
        return (T) Z(o.d, new m());
    }

    public T Y() {
        return (T) Z(o.c, new y());
    }

    public T a(a<?> aVar) {
        if (this.v) {
            return (T) clone().a(aVar);
        }
        if (Q(aVar.a, 2)) {
            this.f294b = aVar.f294b;
        }
        if (Q(aVar.a, 262144)) {
            this.w = aVar.w;
        }
        if (Q(aVar.a, 1048576)) {
            this.z = aVar.z;
        }
        if (Q(aVar.a, 4)) {
            this.f295c = aVar.f295c;
        }
        if (Q(aVar.a, 8)) {
            this.d = aVar.d;
        }
        if (Q(aVar.a, 16)) {
            this.e = aVar.e;
            this.f = 0;
            this.a &= -33;
        }
        if (Q(aVar.a, 32)) {
            this.f = aVar.f;
            this.e = null;
            this.a &= -17;
        }
        if (Q(aVar.a, 64)) {
            this.g = aVar.g;
            this.h = 0;
            this.a &= -129;
        }
        if (Q(aVar.a, 128)) {
            this.h = aVar.h;
            this.g = null;
            this.a &= -65;
        }
        if (Q(aVar.a, 256)) {
            this.i = aVar.i;
        }
        if (Q(aVar.a, 512)) {
            this.k = aVar.k;
            this.j = aVar.j;
        }
        if (Q(aVar.a, 1024)) {
            this.l = aVar.l;
        }
        if (Q(aVar.a, 4096)) {
            this.s = aVar.s;
        }
        if (Q(aVar.a, 8192)) {
            this.o = aVar.o;
            this.p = 0;
            this.a &= -16385;
        }
        if (Q(aVar.a, 16384)) {
            this.p = aVar.p;
            this.o = null;
            this.a &= -8193;
        }
        if (Q(aVar.a, 32768)) {
            this.u = aVar.u;
        }
        if (Q(aVar.a, 65536)) {
            this.n = aVar.n;
        }
        if (Q(aVar.a, 131072)) {
            this.m = aVar.m;
        }
        if (Q(aVar.a, 2048)) {
            this.r.putAll(aVar.r);
            this.y = aVar.y;
        }
        if (Q(aVar.a, 524288)) {
            this.f297x = aVar.f297x;
        }
        if (!this.n) {
            this.r.clear();
            int i = this.a & (-2049);
            this.m = false;
            this.a = i & (-131073);
            this.y = true;
        }
        this.a |= aVar.a;
        this.f296q.d(aVar.f296q);
        return (T) i0();
    }

    final T a0(o oVar, k1.l<Bitmap> lVar) {
        if (this.v) {
            return (T) clone().a0(oVar, lVar);
        }
        h(oVar);
        return (T) q0(lVar, false);
    }

    public T b() {
        if (this.t && !this.v) {
            throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
        }
        this.v = true;
        return (T) V();
    }

    public T b0(int i, int i2) {
        if (this.v) {
            return (T) clone().b0(i, i2);
        }
        this.k = i;
        this.j = i2;
        this.a |= 512;
        return (T) i0();
    }

    public T c0(int i) {
        if (this.v) {
            return (T) clone().c0(i);
        }
        this.h = i;
        int i2 = this.a | 128;
        this.g = null;
        this.a = i2 & (-65);
        return (T) i0();
    }

    public T d(Class<?> cls) {
        if (this.v) {
            return (T) clone().d(cls);
        }
        this.s = (Class) f2.k.d(cls);
        this.a |= 4096;
        return (T) i0();
    }

    public T d0(Drawable drawable) {
        if (this.v) {
            return (T) clone().d0(drawable);
        }
        this.g = drawable;
        int i = this.a | 64;
        this.h = 0;
        this.a = i & (-129);
        return (T) i0();
    }

    public T e() {
        return (T) j0(u.j, Boolean.FALSE);
    }

    public T e0(com.bumptech.glide.h hVar) {
        if (this.v) {
            return (T) clone().e0(hVar);
        }
        this.d = (com.bumptech.glide.h) f2.k.d(hVar);
        this.a |= 8;
        return (T) i0();
    }

    public boolean equals(Object obj) {
        if (obj instanceof a) {
            return K((a) obj);
        }
        return false;
    }

    public T f(m1.j jVar) {
        if (this.v) {
            return (T) clone().f(jVar);
        }
        this.f295c = (m1.j) f2.k.d(jVar);
        this.a |= 4;
        return (T) i0();
    }

    public T g() {
        return (T) j0(x1.i.b, Boolean.TRUE);
    }

    public T h(o oVar) {
        return (T) j0(o.h, f2.k.d(oVar));
    }

    public int hashCode() {
        return f2.l.q(this.u, f2.l.q(this.l, f2.l.q(this.s, f2.l.q(this.r, f2.l.q(this.f296q, f2.l.q(this.d, f2.l.q(this.f295c, f2.l.r(this.f297x, f2.l.r(this.w, f2.l.r(this.n, f2.l.r(this.m, f2.l.p(this.k, f2.l.p(this.j, f2.l.r(this.i, f2.l.q(this.o, f2.l.p(this.p, f2.l.q(this.g, f2.l.p(this.h, f2.l.q(this.e, f2.l.p(this.f, f2.l.m(this.f294b)))))))))))))))))))));
    }

    public T i(int i) {
        if (this.v) {
            return (T) clone().i(i);
        }
        this.f = i;
        int i2 = this.a | 32;
        this.e = null;
        this.a = i2 & (-17);
        return (T) i0();
    }

    protected final T i0() {
        if (this.t) {
            throw new IllegalStateException("You cannot modify locked T, consider clone()");
        }
        return (T) h0();
    }

    public T j(Drawable drawable) {
        if (this.v) {
            return (T) clone().j(drawable);
        }
        this.e = drawable;
        int i = this.a | 16;
        this.f = 0;
        this.a = i & (-33);
        return (T) i0();
    }

    public <Y> T j0(k1.g<Y> gVar, Y y) {
        if (this.v) {
            return (T) clone().j0(gVar, y);
        }
        f2.k.d(gVar);
        f2.k.d(y);
        this.f296q.e(gVar, y);
        return (T) i0();
    }

    public T k() {
        return (T) f0(o.c, new y());
    }

    public T k0(k1.f fVar) {
        if (this.v) {
            return (T) clone().k0(fVar);
        }
        this.l = (k1.f) f2.k.d(fVar);
        this.a |= 1024;
        return (T) i0();
    }

    public T l0(float f) {
        if (this.v) {
            return (T) clone().l0(f);
        }
        if (f < 0.0f || f > 1.0f) {
            throw new IllegalArgumentException("sizeMultiplier must be between 0 and 1");
        }
        this.f294b = f;
        this.a |= 2;
        return (T) i0();
    }

    public final m1.j m() {
        return this.f295c;
    }

    public T m0(boolean z) {
        if (this.v) {
            return (T) clone().m0(true);
        }
        this.i = !z;
        this.a |= 256;
        return (T) i0();
    }

    public final int n() {
        return this.f;
    }

    public T n0(int i) {
        return (T) j0(r1.a.b, Integer.valueOf(i));
    }

    public final Drawable o() {
        return this.e;
    }

    <Y> T o0(Class<Y> cls, k1.l<Y> lVar, boolean z) {
        if (this.v) {
            return (T) clone().o0(cls, lVar, z);
        }
        f2.k.d(cls);
        f2.k.d(lVar);
        this.r.put(cls, lVar);
        int i = this.a | 2048;
        this.n = true;
        int i2 = i | 65536;
        this.a = i2;
        this.y = false;
        if (z) {
            this.a = i2 | 131072;
            this.m = true;
        }
        return (T) i0();
    }

    public final Drawable p() {
        return this.o;
    }

    public final int q() {
        return this.p;
    }

    /* JADX WARN: Multi-variable type inference failed */
    T q0(k1.l<Bitmap> lVar, boolean z) {
        if (this.v) {
            return (T) clone().q0(lVar, z);
        }
        w wVar = new w(lVar, z);
        o0(Bitmap.class, lVar, z);
        o0(Drawable.class, wVar, z);
        o0(BitmapDrawable.class, wVar.c(), z);
        o0(x1.c.class, new x1.f(lVar), z);
        return (T) i0();
    }

    final T r0(o oVar, k1.l<Bitmap> lVar) {
        if (this.v) {
            return (T) clone().r0(oVar, lVar);
        }
        h(oVar);
        return (T) p0(lVar);
    }

    public final boolean s() {
        return this.f297x;
    }

    public T s0(boolean z) {
        if (this.v) {
            return (T) clone().s0(z);
        }
        this.z = z;
        this.a |= 1048576;
        return (T) i0();
    }

    public final k1.h t() {
        return this.f296q;
    }

    public final int u() {
        return this.j;
    }

    public final int v() {
        return this.k;
    }

    public final Drawable y() {
        return this.g;
    }

    public final int z() {
        return this.h;
    }

    /* JADX INFO: renamed from: c, reason: from bridge method before code generation */
    public T clone() {
        try {
            T t = (T) super.clone();
            k1.h hVar = new k1.h();
            t.f296q = hVar;
            hVar.d(this.f296q);
            f2.b bVar = new f2.b();
            t.r = bVar;
            bVar.putAll(this.r);
            t.t = false;
            t.v = false;
            return t;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }

    public T l(k1.b bVar) {
        f2.k.d(bVar);
        return (T) j0(u.f, bVar).j0(x1.i.a, bVar);
    }
}
