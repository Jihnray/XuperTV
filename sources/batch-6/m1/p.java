package m1;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class p<Z> implements v<Z> {
    private final boolean a;
    private final boolean b;
    private final v<Z> c;
    private final a d;
    private final k1.f e;
    private int f;
    private boolean g;

    interface a {
        void c(k1.f fVar, p<?> pVar);
    }

    synchronized void a() {
        if (this.g) {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
        this.f++;
    }

    @Override // m1.v
    public synchronized void b() {
        if (this.f > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        }
        if (this.g) {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
        this.g = true;
        if (this.b) {
            this.c.b();
        }
    }

    void f() {
        boolean z;
        synchronized (this) {
            int i = this.f;
            if (i <= 0) {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
            z = true;
            int i2 = i - 1;
            this.f = i2;
            if (i2 != 0) {
                z = false;
            }
        }
        if (z) {
            this.d.c(this.e, this);
        }
    }

    public synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.a + ", listener=" + this.d + ", key=" + this.e + ", acquired=" + this.f + ", isRecycled=" + this.g + ", resource=" + this.c + '}';
    }

    @Override // m1.v
    public Class<Z> c() {
        return this.c.c();
    }

    v<Z> d() {
        return this.c;
    }

    boolean e() {
        return this.a;
    }

    @Override // m1.v
    public Z get() {
        return this.c.get();
    }

    @Override // m1.v
    public int getSize() {
        return this.c.getSize();
    }

    p(v<Z> vVar, boolean z, boolean z2, k1.f fVar, a aVar) {
        this.c = (v) f2.k.d(vVar);
        this.a = z;
        this.b = z2;
        this.e = fVar;
        this.d = (a) f2.k.d(aVar);
    }
}
