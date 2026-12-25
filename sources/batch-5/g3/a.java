package g3;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
public final class a implements r5.a {
    public static final r5.a a = new a();

    /* JADX INFO: renamed from: g3.a$a, reason: collision with other inner class name */
    private static final class C0005a implements q5.d<k3.a> {
        static final C0005a a = new C0005a();
        private static final q5.c b = q5.c.a("window").b(t5.a.b().c(1).a()).a();
        private static final q5.c c = q5.c.a("logSourceMetrics").b(t5.a.b().c(2).a()).a();
        private static final q5.c d = q5.c.a("globalMetrics").b(t5.a.b().c(3).a()).a();
        private static final q5.c e = q5.c.a("appNamespace").b(t5.a.b().c(4).a()).a();

        private C0005a() {
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public void a(k3.a aVar, q5.e eVar) {
            eVar.a(b, aVar.d());
            eVar.a(c, aVar.c());
            eVar.a(d, aVar.b());
            eVar.a(e, aVar.a());
        }
    }

    private static final class b implements q5.d<k3.b> {
        static final b a = new b();
        private static final q5.c b = q5.c.a("storageMetrics").b(t5.a.b().c(1).a()).a();

        private b() {
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public void a(k3.b bVar, q5.e eVar) {
            eVar.a(b, bVar.a());
        }
    }

    private static final class c implements q5.d<k3.c> {
        static final c a = new c();
        private static final q5.c b = q5.c.a("eventsDroppedCount").b(t5.a.b().c(1).a()).a();
        private static final q5.c c = q5.c.a("reason").b(t5.a.b().c(3).a()).a();

        private c() {
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public void a(k3.c cVar, q5.e eVar) {
            eVar.c(b, cVar.a());
            eVar.a(c, cVar.b());
        }
    }

    private static final class d implements q5.d<k3.d> {
        static final d a = new d();
        private static final q5.c b = q5.c.a("logSource").b(t5.a.b().c(1).a()).a();
        private static final q5.c c = q5.c.a("logEventDropped").b(t5.a.b().c(2).a()).a();

        private d() {
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public void a(k3.d dVar, q5.e eVar) {
            eVar.a(b, dVar.b());
            eVar.a(c, dVar.a());
        }
    }

    private static final class e implements q5.d<l> {
        static final e a = new e();
        private static final q5.c b = q5.c.d("clientMetrics");

        private e() {
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public void a(l lVar, q5.e eVar) {
            eVar.a(b, lVar.b());
        }
    }

    private static final class f implements q5.d<k3.e> {
        static final f a = new f();
        private static final q5.c b = q5.c.a("currentCacheSizeBytes").b(t5.a.b().c(1).a()).a();
        private static final q5.c c = q5.c.a("maxCacheSizeBytes").b(t5.a.b().c(2).a()).a();

        private f() {
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public void a(k3.e eVar, q5.e eVar2) {
            eVar2.c(b, eVar.a());
            eVar2.c(c, eVar.b());
        }
    }

    private static final class g implements q5.d<k3.f> {
        static final g a = new g();
        private static final q5.c b = q5.c.a("startMs").b(t5.a.b().c(1).a()).a();
        private static final q5.c c = q5.c.a("endMs").b(t5.a.b().c(2).a()).a();

        private g() {
        }

        /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
        public void a(k3.f fVar, q5.e eVar) {
            eVar.c(b, fVar.b());
            eVar.c(c, fVar.a());
        }
    }

    public void a(r5.b<?> bVar) {
        bVar.a(l.class, e.a);
        bVar.a(k3.a.class, C0005a.a);
        bVar.a(k3.f.class, g.a);
        bVar.a(k3.d.class, d.a);
        bVar.a(k3.c.class, c.a);
        bVar.a(k3.b.class, b.a);
        bVar.a(k3.e.class, f.a);
    }

    private a() {
    }
}
