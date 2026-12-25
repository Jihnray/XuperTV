package z4;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
class d0<T> implements x5.b<T>, x5.a<T> {
    private static final x5.a.a<Object> c = new x5.a.a() { // from class: z4.a0
        public final void a(x5.b bVar) {
            d0.f(bVar);
        }
    };
    private static final x5.b<Object> d = new x5.b() { // from class: z4.b0
        @Override // x5.b
        public final Object get() {
            return d0.g();
        }
    };
    private x5.a.a<T> a;
    private volatile x5.b<T> b;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void f(x5.b bVar) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object g() {
        return null;
    }

    static <T> d0<T> e() {
        return new d0<>(c, d);
    }

    static <T> d0<T> i(x5.b<T> bVar) {
        return new d0<>(null, bVar);
    }

    public void a(final x5.a.a<T> aVar) {
        x5.b<T> bVar;
        x5.b<T> bVar2;
        x5.b<T> bVar3 = this.b;
        x5.b<Object> bVar4 = d;
        if (bVar3 != bVar4) {
            aVar.a(bVar3);
            return;
        }
        synchronized (this) {
            bVar = this.b;
            if (bVar != bVar4) {
                bVar2 = bVar;
            } else {
                final x5.a.a<T> aVar2 = this.a;
                this.a = new x5.a.a() { // from class: z4.c0
                    public final void a(x5.b bVar5) {
                        d0.h(aVar2, aVar, bVar5);
                    }
                };
                bVar2 = null;
            }
        }
        if (bVar2 != null) {
            aVar.a(bVar);
        }
    }

    @Override // x5.b
    public T get() {
        return this.b.get();
    }

    void j(x5.b<T> bVar) {
        x5.a.a<T> aVar;
        if (this.b != d) {
            throw new IllegalStateException("provide() can be called only once.");
        }
        synchronized (this) {
            aVar = this.a;
            this.a = null;
            this.b = bVar;
        }
        aVar.a(bVar);
    }

    private d0(x5.a.a<T> aVar, x5.b<T> bVar) {
        this.a = aVar;
        this.b = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void h(x5.a.a aVar, x5.a.a aVar2, x5.b bVar) {
        aVar.a(bVar);
        aVar2.a(bVar);
    }
}
