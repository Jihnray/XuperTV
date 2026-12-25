package m1;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class u<Z> implements v<Z>, g2.a.f {
    private static final w.d<u<?>> e = g2.a.d(20, new a());
    private final g2.c a = g2.c.a();
    private v<Z> b;
    private boolean c;
    private boolean d;

    class a implements g2.a.d<u<?>> {
        a() {
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public u<?> a() {
            return new u<>();
        }
    }

    private void a(v<Z> vVar) {
        this.d = false;
        this.c = true;
        this.b = vVar;
    }

    private void e() {
        this.b = null;
        e.a(this);
    }

    @Override // m1.v
    public synchronized void b() {
        this.a.c();
        this.d = true;
        if (!this.c) {
            this.b.b();
            e();
        }
    }

    synchronized void f() {
        this.a.c();
        if (!this.c) {
            throw new IllegalStateException("Already unlocked");
        }
        this.c = false;
        if (this.d) {
            b();
        }
    }

    static <Z> u<Z> d(v<Z> vVar) {
        u<Z> uVar = (u) f2.k.d((u) e.b());
        uVar.a(vVar);
        return uVar;
    }

    @Override // m1.v
    public Class<Z> c() {
        return this.b.c();
    }

    public g2.c g() {
        return this.a;
    }

    @Override // m1.v
    public Z get() {
        return this.b.get();
    }

    @Override // m1.v
    public int getSize() {
        return this.b.getSize();
    }

    u() {
    }
}
